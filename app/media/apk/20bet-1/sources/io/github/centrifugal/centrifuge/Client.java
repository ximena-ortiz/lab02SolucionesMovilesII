package io.github.centrifugal.centrifuge;

import com.google.common.net.HttpHeaders;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import io.github.centrifugal.centrifuge.Client;
import io.github.centrifugal.centrifuge.internal.backoff.Backoff;
import io.github.centrifugal.centrifuge.internal.protocol.Protocol;
import io.sentry.SentryBaseEvent;
import io.sentry.clientreport.DiscardedEvent;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java8.util.concurrent.CompletableFuture;
import java8.util.function.Consumer;
import java8.util.function.Function;
import okhttp3.Authenticator;
import okhttp3.Credentials;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
/* loaded from: classes6.dex */
public class Client {
    private static final int NORMAL_CLOSURE_STATUS = 1000;
    private String client;
    private Boolean closing;
    private ByteString connectData;
    private final EventListener listener;
    private final Options opts;
    private ScheduledFuture pingTask;
    private ScheduledFuture refreshTask;
    private final String url;
    private WebSocket ws;
    private String token = "";
    private String name = SentryBaseEvent.DEFAULT_PLATFORM;
    private String version = "";
    private final Map<Integer, CompletableFuture<Protocol.Reply>> futures = new ConcurrentHashMap();
    private final Map<Integer, Protocol.Command> connectCommands = new ConcurrentHashMap();
    private final Map<Integer, Protocol.Command> connectAsyncCommands = new ConcurrentHashMap();
    private ConnectionState state = ConnectionState.NEW;
    private final Map<String, Subscription> subs = new ConcurrentHashMap();
    private final Map<String, ServerSubscription> serverSubs = new ConcurrentHashMap();
    private Boolean connecting = false;
    private Boolean disconnecting = false;
    private Boolean needReconnect = true;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final ExecutorService reconnectExecutor = Executors.newSingleThreadExecutor();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private String disconnectReason = "";
    private int _id = 0;
    private final Backoff backoff = new Backoff();

    private void handleUnsubscribeReply(String str, Protocol.Reply reply) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Options getOpts() {
        return this.opts;
    }

    ConnectionState getState() {
        return this.state;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExecutorService getExecutor() {
        return this.executor;
    }

    public void setToken(final String str) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7276lambda$setToken$0$iogithubcentrifugalcentrifugeClient(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setToken$0$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7276lambda$setToken$0$iogithubcentrifugalcentrifugeClient(String str) {
        this.token = str;
    }

    public void setName(final String str) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda41
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7275lambda$setName$1$iogithubcentrifugalcentrifugeClient(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setName$1$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7275lambda$setName$1$iogithubcentrifugalcentrifugeClient(String str) {
        this.name = str;
    }

    public void setVersion(final String str) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7277lambda$setVersion$2$iogithubcentrifugalcentrifugeClient(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setVersion$2$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7277lambda$setVersion$2$iogithubcentrifugalcentrifugeClient(String str) {
        this.version = str;
    }

    public void setConnectData(final byte[] bArr) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7274lambda$setConnectData$3$iogithubcentrifugalcentrifugeClient(bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$setConnectData$3$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7274lambda$setConnectData$3$iogithubcentrifugalcentrifugeClient(byte[] bArr) {
        this.connectData = ByteString.copyFrom(bArr);
    }

    public Client(String str, Options options, EventListener eventListener) {
        this.url = str;
        this.opts = options;
        this.listener = eventListener;
    }

    private int getNextId() {
        int i = this._id + 1;
        this._id = i;
        return i;
    }

    public void connect() {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7235lambda$connect$4$iogithubcentrifugalcentrifugeClient();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$connect$4$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7235lambda$connect$4$iogithubcentrifugalcentrifugeClient() {
        if (this.state == ConnectionState.CONNECTED || this.connecting.booleanValue()) {
            return;
        }
        _connect();
    }

    private void _connect() {
        this.connecting = true;
        Headers.Builder builder = new Headers.Builder();
        if (this.opts.getHeaders() != null) {
            for (Map.Entry<String, String> entry : this.opts.getHeaders().entrySet()) {
                builder.add(entry.getKey(), entry.getValue());
            }
        }
        Request build = new Request.Builder().url(this.url).headers(builder.build()).addHeader(HttpHeaders.SEC_WEBSOCKET_PROTOCOL, "centrifuge-protobuf").build();
        WebSocket webSocket = this.ws;
        if (webSocket != null) {
            webSocket.cancel();
        }
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        if (this.opts.getProxy() != null) {
            builder2.proxy(this.opts.getProxy());
            if (this.opts.getProxyLogin() != null && this.opts.getProxyPassword() != null) {
                builder2.proxyAuthenticator(new Authenticator() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda51
                    @Override // okhttp3.Authenticator
                    public final Request authenticate(Route route, Response response) {
                        return Client.this.m7230lambda$_connect$5$iogithubcentrifugalcentrifugeClient(route, response);
                    }
                });
            }
        }
        this.ws = builder2.build().newWebSocket(build, new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$_connect$5$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Request m7230lambda$_connect$5$iogithubcentrifugalcentrifugeClient(Route route, Response response) throws IOException {
        return response.request().newBuilder().header(HttpHeaders.PROXY_AUTHORIZATION, Credentials.basic(this.opts.getProxyLogin(), this.opts.getProxyPassword())).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.github.centrifugal.centrifuge.Client$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends WebSocketListener {
        AnonymousClass1() {
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            super.onOpen(webSocket, response);
            ExecutorService executorService = Client.this.executor;
            final Client client = Client.this;
            executorService.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Client.this.handleConnectionOpen();
                }
            });
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, final okio.ByteString byteString) {
            super.onMessage(webSocket, byteString);
            Client.this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    Client.AnonymousClass1.this.m7282lambda$onMessage$1$iogithubcentrifugalcentrifugeClient$1(byteString);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onMessage$1$io-github-centrifugal-centrifuge-Client$1  reason: not valid java name */
        public /* synthetic */ void m7282lambda$onMessage$1$iogithubcentrifugalcentrifugeClient$1(okio.ByteString byteString) {
            Client.this.handleConnectionMessage(byteString.toByteArray());
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int i, String str) {
            super.onClosing(webSocket, i, str);
            webSocket.close(1000, null);
            PrintStream printStream = System.out;
            printStream.println("Closing : " + i + " / " + str);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int i, final String str) {
            super.onClosed(webSocket, i, str);
            Client.this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$1$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    Client.AnonymousClass1.this.m7280lambda$onClosed$2$iogithubcentrifugalcentrifugeClient$1(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onClosed$2$io-github-centrifugal-centrifuge-Client$1  reason: not valid java name */
        public /* synthetic */ void m7280lambda$onClosed$2$iogithubcentrifugalcentrifugeClient$1(String str) {
            if (!str.equals("")) {
                try {
                    JsonObject asJsonObject = new JsonParser().parse(str).getAsJsonObject();
                    Client.this.handleConnectionClose(asJsonObject.get(DiscardedEvent.JsonKeys.REASON).getAsString(), Boolean.valueOf(asJsonObject.get("reconnect").getAsBoolean()));
                    return;
                } catch (JsonParseException unused) {
                    Client.this.handleConnectionClose("connection closed", true);
                }
            }
            if (!Client.this.disconnectReason.equals("")) {
                JsonObject asJsonObject2 = new JsonParser().parse(Client.this.disconnectReason).getAsJsonObject();
                String asString = asJsonObject2.get(DiscardedEvent.JsonKeys.REASON).getAsString();
                Boolean valueOf = Boolean.valueOf(asJsonObject2.get("reconnect").getAsBoolean());
                Client.this.disconnectReason = "";
                Client.this.handleConnectionClose(asString, valueOf);
                return;
            }
            Client.this.handleConnectionClose("connection closed", true);
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, final Throwable th, Response response) {
            super.onFailure(webSocket, th, response);
            Client.this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    Client.AnonymousClass1.this.m7281lambda$onFailure$3$iogithubcentrifugalcentrifugeClient$1(th);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$onFailure$3$io-github-centrifugal-centrifuge-Client$1  reason: not valid java name */
        public /* synthetic */ void m7281lambda$onFailure$3$iogithubcentrifugalcentrifugeClient$1(Throwable th) {
            Client.this.handleConnectionError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionOpen() {
        try {
            sendConnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionMessage(byte[] bArr) {
        if (this.disconnecting.booleanValue()) {
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        while (byteArrayInputStream.available() > 0) {
            try {
                processReply(Protocol.Reply.parseDelimitedFrom(byteArrayInputStream));
            } catch (IOException e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void disconnect() {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.cleanDisconnect();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanDisconnect() {
        _disconnect("{\"reason\": \"clean disconnect\", \"reconnect\": false}", false);
    }

    public boolean close(long j) throws InterruptedException {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7234lambda$close$6$iogithubcentrifugalcentrifugeClient();
            }
        });
        this.scheduler.shutdownNow();
        this.reconnectExecutor.shutdownNow();
        if (j > 0) {
            return this.executor.awaitTermination(j, TimeUnit.MILLISECONDS);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$close$6$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7234lambda$close$6$iogithubcentrifugalcentrifugeClient() {
        this.closing = true;
        cleanDisconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _disconnect(String str, Boolean bool) {
        this.disconnecting = true;
        this.needReconnect = bool;
        this.disconnectReason = str;
        this.ws.close(1000, "cya");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionClose(String str, Boolean bool) {
        this.needReconnect = bool;
        ConnectionState connectionState = this.state;
        ScheduledFuture scheduledFuture = this.pingTask;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture scheduledFuture2 = this.refreshTask;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
        this.state = ConnectionState.DISCONNECTED;
        this.disconnecting = false;
        synchronized (this.subs) {
            for (Map.Entry<String, Subscription> entry : this.subs.entrySet()) {
                Subscription value = entry.getValue();
                SubscriptionState state = value.getState();
                value.moveToUnsubscribed();
                if (!bool.booleanValue()) {
                    value.setNeedRecover(false);
                }
                if (state == SubscriptionState.SUBSCRIBED) {
                    value.getListener().onUnsubscribe(value, new UnsubscribeEvent());
                }
            }
        }
        if (connectionState != ConnectionState.DISCONNECTED) {
            DisconnectEvent disconnectEvent = new DisconnectEvent();
            disconnectEvent.setReason(str);
            disconnectEvent.setReconnect(bool);
            for (Map.Entry<Integer, CompletableFuture<Protocol.Reply>> entry2 : this.futures.entrySet()) {
                entry2.getValue().completeExceptionally(new IOException());
            }
            for (Map.Entry<String, ServerSubscription> entry3 : this.serverSubs.entrySet()) {
                this.listener.onUnsubscribe(this, new ServerUnsubscribeEvent(entry3.getKey()));
            }
            this.listener.onDisconnect(this, disconnectEvent);
        }
        if (this.needReconnect.booleanValue()) {
            scheduleReconnect();
        }
        if (this.closing.booleanValue()) {
            this.executor.shutdown();
            this.closing = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleConnectionError(Throwable th) {
        this.listener.onError(this, new ErrorEvent(th));
        handleConnectionClose("connection error", true);
    }

    private void scheduleReconnect() {
        this.reconnectExecutor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7261x8e501f13();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$scheduleReconnect$8$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7261x8e501f13() {
        try {
            Thread.sleep(this.backoff.duration());
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7260x1aff412();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$scheduleReconnect$7$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7260x1aff412() {
        if (this.needReconnect.booleanValue()) {
            _connect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSubscribeSynchronized(final String str, final boolean z, StreamPosition streamPosition, String str2) {
        Protocol.SubscribeRequest build;
        if (z) {
            build = Protocol.SubscribeRequest.newBuilder().setEpoch(streamPosition.getEpoch()).setOffset(streamPosition.getOffset()).setChannel(str).setRecover(true).setToken(str2).build();
        } else {
            build = Protocol.SubscribeRequest.newBuilder().setChannel(str).setToken(str2).build();
        }
        final Protocol.Command build2 = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.SUBSCRIBE).setParams(build.toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        this.futures.put(Integer.valueOf(build2.getId()), completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda13
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7268x9e9aa5ea(str, z, build2, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda14
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7267x425954c7(build2, (Throwable) obj);
            }
        });
        this.ws.send(okio.ByteString.of(serializeCommand(build2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSubscribeSynchronized$9$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7268x9e9aa5ea(String str, boolean z, Protocol.Command command, Protocol.Reply reply) {
        handleSubscribeReply(str, reply, z);
        this.futures.remove(Integer.valueOf(command.getId()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSubscribeSynchronized$11$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7267x425954c7(final Protocol.Command command, Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7266xb5b929c6(command);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSubscribeSynchronized$10$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7266xb5b929c6(Protocol.Command command) {
        this.futures.remove(Integer.valueOf(command.getId()));
        _disconnect("{\"reason\": \"timeout\", \"reconnect\": true}", true);
    }

    private void sendSubscribe(Subscription subscription) {
        boolean z;
        String channel = subscription.getChannel();
        StreamPosition streamPosition = new StreamPosition();
        if (subscription.getNeedRecover() && subscription.isRecoverable()) {
            if (subscription.getLastOffset() > 0) {
                streamPosition.setOffset(subscription.getLastOffset());
            }
            streamPosition.setEpoch(subscription.getLastEpoch());
            z = true;
        } else {
            z = false;
        }
        boolean z2 = z;
        if (subscription.getChannel().startsWith(this.opts.getPrivateChannelPrefix())) {
            PrivateSubEvent privateSubEvent = new PrivateSubEvent();
            privateSubEvent.setChannel(subscription.getChannel());
            privateSubEvent.setClient(this.client);
            this.listener.onPrivateSub(this, privateSubEvent, new AnonymousClass2(privateSubEvent, channel, z2, streamPosition));
            return;
        }
        sendSubscribeSynchronized(channel, z2, streamPosition, "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.github.centrifugal.centrifuge.Client$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements TokenCallback {
        final /* synthetic */ String val$channel;
        final /* synthetic */ boolean val$finalIsRecover;
        final /* synthetic */ PrivateSubEvent val$privateSubEvent;
        final /* synthetic */ StreamPosition val$streamPosition;

        AnonymousClass2(PrivateSubEvent privateSubEvent, String str, boolean z, StreamPosition streamPosition) {
            this.val$privateSubEvent = privateSubEvent;
            this.val$channel = str;
            this.val$finalIsRecover = z;
            this.val$streamPosition = streamPosition;
        }

        @Override // io.github.centrifugal.centrifuge.TokenCallback
        public void Fail(Throwable th) {
            ExecutorService executorService = Client.this.executor;
            final PrivateSubEvent privateSubEvent = this.val$privateSubEvent;
            executorService.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Client.AnonymousClass2.this.m7283lambda$Fail$0$iogithubcentrifugalcentrifugeClient$2(privateSubEvent);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$Fail$0$io-github-centrifugal-centrifuge-Client$2  reason: not valid java name */
        public /* synthetic */ void m7283lambda$Fail$0$iogithubcentrifugalcentrifugeClient$2(PrivateSubEvent privateSubEvent) {
            if (Client.this.client.equals(privateSubEvent.getClient())) {
                Client.this._disconnect("{\"reason\": \"private subscribe error\", \"reconnect\": true}", true);
            }
        }

        @Override // io.github.centrifugal.centrifuge.TokenCallback
        public void Done(String str) {
            if (Client.this.state != ConnectionState.CONNECTED) {
                return;
            }
            Client.this.sendSubscribeSynchronized(this.val$channel, this.val$finalIsRecover, this.val$streamPosition, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void unsubscribe(final String str) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7279lambda$unsubscribe$12$iogithubcentrifugalcentrifugeClient(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendUnsubscribeSynchronized */
    public void m7279lambda$unsubscribe$12$iogithubcentrifugalcentrifugeClient(final String str) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.UNSUBSCRIBE).setParams(Protocol.UnsubscribeRequest.newBuilder().setChannel(str).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        this.futures.put(Integer.valueOf(build.getId()), completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda16
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7272x91876c22(str, build, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda17
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7273x1e279723(build, (Throwable) obj);
            }
        });
        this.ws.send(okio.ByteString.of(serializeCommand(build)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendUnsubscribeSynchronized$13$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7272x91876c22(String str, Protocol.Command command, Protocol.Reply reply) {
        handleUnsubscribeReply(str, reply);
        this.futures.remove(Integer.valueOf(command.getId()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendUnsubscribeSynchronized$14$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7273x1e279723(Protocol.Command command, Throwable th) {
        this.futures.remove(Integer.valueOf(command.getId()));
        th.printStackTrace();
        return null;
    }

    private byte[] serializeCommand(Protocol.Command command) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            command.writeDelimitedTo(byteArrayOutputStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private Subscription getSub(String str) {
        return this.subs.get(str);
    }

    private ServerSubscription getServerSub(String str) {
        return this.serverSubs.get(str);
    }

    public Subscription newSubscription(String str, SubscriptionEventListener subscriptionEventListener) throws DuplicateSubscriptionException {
        Subscription subscription;
        synchronized (this.subs) {
            if (this.subs.get(str) != null) {
                throw new DuplicateSubscriptionException();
            }
            subscription = new Subscription(this, str, subscriptionEventListener);
            this.subs.put(str, subscription);
        }
        return subscription;
    }

    public Subscription getSubscription(String str) {
        Subscription sub;
        synchronized (this.subs) {
            sub = getSub(str);
        }
        return sub;
    }

    public void removeSubscription(Subscription subscription) {
        synchronized (this.subs) {
            subscription.unsubscribe();
            if (this.subs.get(subscription.getChannel()) != null) {
                this.subs.remove(subscription.getChannel());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void subscribe(final Subscription subscription) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda52
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7278lambda$subscribe$15$iogithubcentrifugalcentrifugeClient(subscription);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$subscribe$15$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7278lambda$subscribe$15$iogithubcentrifugalcentrifugeClient(Subscription subscription) {
        if (this.state != ConnectionState.CONNECTED) {
            return;
        }
        sendSubscribe(subscription);
    }

    private void handleSubscribeReply(String str, Protocol.Reply reply, boolean z) {
        Subscription sub = getSub(str);
        if (reply.getError().getCode() != 0) {
            if (sub != null) {
                ReplyError replyError = new ReplyError();
                replyError.setCode(reply.getError().getCode());
                replyError.setMessage(reply.getError().getMessage());
                sub.moveToSubscribeError(replyError);
            }
        } else if (sub != null) {
            try {
                sub.moveToSubscribeSuccess(Protocol.SubscribeResult.parseFrom(reply.getResult().toByteArray()), z);
            } catch (InvalidProtocolBufferException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void _sendPing() {
        if (this.state != ConnectionState.CONNECTED) {
            return;
        }
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.PING).setParams(Protocol.PingRequest.newBuilder().build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        this.futures.put(Integer.valueOf(build.getId()), completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda37
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7231lambda$_sendPing$16$iogithubcentrifugalcentrifugeClient(build, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda38
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7233lambda$_sendPing$18$iogithubcentrifugalcentrifugeClient(build, (Throwable) obj);
            }
        });
        if (this.ws.send(okio.ByteString.of(serializeCommand(build)))) {
            return;
        }
        completableFuture.completeExceptionally(new IOException());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$_sendPing$16$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7231lambda$_sendPing$16$iogithubcentrifugalcentrifugeClient(Protocol.Command command, Protocol.Reply reply) {
        this.futures.remove(Integer.valueOf(command.getId()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$_sendPing$18$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7233lambda$_sendPing$18$iogithubcentrifugalcentrifugeClient(final Protocol.Command command, Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7232lambda$_sendPing$17$iogithubcentrifugalcentrifugeClient(command);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$_sendPing$17$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7232lambda$_sendPing$17$iogithubcentrifugalcentrifugeClient(Protocol.Command command) {
        this.futures.remove(Integer.valueOf(command.getId()));
        _disconnect("{\"reason\": \"no ping\", \"reconnect\": true}", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPing() {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                Client.this._sendPing();
            }
        });
    }

    private void handleConnectReply(Protocol.Reply reply) {
        CompletableFuture<Protocol.Reply> completableFuture;
        boolean z;
        ServerSubscription serverSubscription;
        if (reply.getError().getCode() != 0) {
            return;
        }
        try {
            Protocol.ConnectResult parseFrom = Protocol.ConnectResult.parseFrom(reply.getResult().toByteArray());
            ConnectEvent connectEvent = new ConnectEvent();
            connectEvent.setClient(parseFrom.getClient());
            connectEvent.setData(parseFrom.getData().toByteArray());
            this.state = ConnectionState.CONNECTED;
            this.connecting = false;
            this.client = parseFrom.getClient();
            this.listener.onConnect(this, connectEvent);
            synchronized (this.subs) {
                for (Map.Entry<String, Subscription> entry : this.subs.entrySet()) {
                    Subscription value = entry.getValue();
                    if (value.getNeedResubscribe().booleanValue()) {
                        sendSubscribe(value);
                    }
                }
            }
            for (Map.Entry<String, Protocol.SubscribeResult> entry2 : parseFrom.getSubsMap().entrySet()) {
                Protocol.SubscribeResult value2 = entry2.getValue();
                String key = entry2.getKey();
                if (this.serverSubs.containsKey(key)) {
                    serverSubscription = this.serverSubs.get(key);
                    z = true;
                } else {
                    ServerSubscription serverSubscription2 = new ServerSubscription(Boolean.valueOf(value2.getRecoverable()), value2.getOffset(), value2.getEpoch());
                    this.serverSubs.put(key, serverSubscription2);
                    z = false;
                    serverSubscription = serverSubscription2;
                }
                serverSubscription.setRecoverable(Boolean.valueOf(value2.getRecoverable()));
                serverSubscription.setLastEpoch(value2.getEpoch());
                this.listener.onSubscribe(this, new ServerSubscribeEvent(key, z, Boolean.valueOf(value2.getRecovered())));
                if (value2.getPublicationsCount() > 0) {
                    for (Protocol.Publication publication : value2.getPublicationsList()) {
                        ServerPublishEvent serverPublishEvent = new ServerPublishEvent();
                        serverPublishEvent.setChannel(key);
                        serverPublishEvent.setData(publication.getData().toByteArray());
                        serverPublishEvent.setInfo(ClientInfo.fromProtocolClientInfo(publication.getInfo()));
                        serverPublishEvent.setOffset(publication.getOffset());
                        this.listener.onPublish(this, serverPublishEvent);
                        if (publication.getOffset() > 0) {
                            serverSubscription.setLastOffset(publication.getOffset());
                        }
                    }
                } else {
                    serverSubscription.setLastOffset(value2.getOffset());
                }
            }
            this.backoff.reset();
            for (Map.Entry<Integer, Protocol.Command> entry3 : this.connectCommands.entrySet()) {
                Protocol.Command value3 = entry3.getValue();
                if (!this.ws.send(okio.ByteString.of(serializeCommand(value3))) && (completableFuture = this.futures.get(Integer.valueOf(value3.getId()))) != null) {
                    completableFuture.completeExceptionally(new IOException());
                }
            }
            this.connectCommands.clear();
            for (Map.Entry<Integer, Protocol.Command> entry4 : this.connectAsyncCommands.entrySet()) {
                Protocol.Command value4 = entry4.getValue();
                CompletableFuture<Protocol.Reply> completableFuture2 = this.futures.get(Integer.valueOf(value4.getId()));
                if (this.ws.send(okio.ByteString.of(serializeCommand(value4)))) {
                    if (completableFuture2 != null) {
                        completableFuture2.complete(null);
                    }
                } else if (completableFuture2 != null) {
                    completableFuture2.completeExceptionally(new IOException());
                }
            }
            this.connectAsyncCommands.clear();
            this.pingTask = this.scheduler.scheduleAtFixedRate(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda42
                @Override // java.lang.Runnable
                public final void run() {
                    Client.this.sendPing();
                }
            }, this.opts.getPingInterval(), this.opts.getPingInterval(), TimeUnit.MILLISECONDS);
            if (parseFrom.getExpires()) {
                this.refreshTask = this.scheduler.schedule(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda43
                    @Override // java.lang.Runnable
                    public final void run() {
                        Client.this.sendRefresh();
                    }
                }, parseFrom.getTtl(), TimeUnit.SECONDS);
            }
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.github.centrifugal.centrifuge.Client$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 implements TokenCallback {
        @Override // io.github.centrifugal.centrifuge.TokenCallback
        public void Fail(Throwable th) {
        }

        AnonymousClass3() {
        }

        @Override // io.github.centrifugal.centrifuge.TokenCallback
        public void Done(final String str) {
            Client.this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Client.AnonymousClass3.this.m7284lambda$Done$0$iogithubcentrifugalcentrifugeClient$3(str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: lambda$Done$0$io-github-centrifugal-centrifuge-Client$3  reason: not valid java name */
        public /* synthetic */ void m7284lambda$Done$0$iogithubcentrifugalcentrifugeClient$3(String str) {
            if (!str.equals("") && Client.this.state == ConnectionState.CONNECTED) {
                Client.this.refreshSynchronized(str, new AnonymousClass1());
            }
        }

        /* renamed from: io.github.centrifugal.centrifuge.Client$3$1  reason: invalid class name */
        /* loaded from: classes6.dex */
        class AnonymousClass1 implements ReplyCallback<Protocol.RefreshResult> {
            @Override // io.github.centrifugal.centrifuge.ReplyCallback
            public void onFailure(Throwable th) {
            }

            AnonymousClass1() {
            }

            @Override // io.github.centrifugal.centrifuge.ReplyCallback
            public void onDone(ReplyError replyError, Protocol.RefreshResult refreshResult) {
                if (replyError == null && refreshResult.getExpires()) {
                    int ttl = refreshResult.getTtl();
                    Client client = Client.this;
                    ScheduledExecutorService scheduledExecutorService = Client.this.scheduler;
                    final Client client2 = Client.this;
                    client.refreshTask = scheduledExecutorService.schedule(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$3$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Client.this.sendRefresh();
                        }
                    }, ttl, TimeUnit.SECONDS);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRefresh() {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda49
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7265lambda$sendRefresh$19$iogithubcentrifugalcentrifugeClient();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendRefresh$19$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7265lambda$sendRefresh$19$iogithubcentrifugalcentrifugeClient() {
        this.listener.onRefresh(this, new RefreshEvent(), new AnonymousClass3());
    }

    private void sendConnect() {
        Protocol.ConnectRequest.Builder newBuilder = Protocol.ConnectRequest.newBuilder();
        if (this.token.length() > 0) {
            newBuilder.setToken(this.token);
        }
        if (this.name.length() > 0) {
            newBuilder.setName(this.name);
        }
        if (this.version.length() > 0) {
            newBuilder.setVersion(this.version);
        }
        ByteString byteString = this.connectData;
        if (byteString != null) {
            newBuilder.setData(byteString);
        }
        if (this.serverSubs.size() > 0) {
            for (Map.Entry<String, ServerSubscription> entry : this.serverSubs.entrySet()) {
                Protocol.SubscribeRequest.Builder newBuilder2 = Protocol.SubscribeRequest.newBuilder();
                if (entry.getValue().getRecoverable()) {
                    newBuilder2.setEpoch(entry.getValue().getEpoch());
                    newBuilder2.setOffset(entry.getValue().getOffset());
                    newBuilder2.setRecover(true);
                }
                newBuilder.putSubs(entry.getKey(), newBuilder2.build());
            }
        }
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.CONNECT).setParams(newBuilder.build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        this.futures.put(Integer.valueOf(build.getId()), completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda2
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7263lambda$sendConnect$20$iogithubcentrifugalcentrifugeClient(build, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda3
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7264lambda$sendConnect$21$iogithubcentrifugalcentrifugeClient(build, (Throwable) obj);
            }
        });
        this.ws.send(okio.ByteString.of(serializeCommand(build)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendConnect$20$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7263lambda$sendConnect$20$iogithubcentrifugalcentrifugeClient(Protocol.Command command, Protocol.Reply reply) {
        handleConnectReply(reply);
        this.futures.remove(Integer.valueOf(command.getId()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendConnect$21$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7264lambda$sendConnect$21$iogithubcentrifugalcentrifugeClient(Protocol.Command command, Throwable th) {
        this.futures.remove(Integer.valueOf(command.getId()));
        _disconnect("{\"reason\": \"connect error\", \"reconnect\": true}", true);
        return null;
    }

    private void processReply(Protocol.Reply reply) {
        if (reply.getId() > 0) {
            CompletableFuture<Protocol.Reply> completableFuture = this.futures.get(Integer.valueOf(reply.getId()));
            if (completableFuture != null) {
                completableFuture.complete(reply);
                return;
            }
            return;
        }
        handleAsyncReply(reply);
    }

    private void handleAsyncReply(Protocol.Reply reply) {
        try {
            Protocol.Push parseFrom = Protocol.Push.parseFrom(reply.getResult());
            String channel = parseFrom.getChannel();
            if (parseFrom.getType() == Protocol.Push.PushType.PUBLICATION) {
                Protocol.Publication parseFrom2 = Protocol.Publication.parseFrom(parseFrom.getData());
                ClientInfo fromProtocolClientInfo = ClientInfo.fromProtocolClientInfo(parseFrom2.getInfo());
                Subscription sub = getSub(channel);
                if (sub != null) {
                    PublishEvent publishEvent = new PublishEvent();
                    publishEvent.setData(parseFrom2.getData().toByteArray());
                    publishEvent.setInfo(fromProtocolClientInfo);
                    publishEvent.setOffset(parseFrom2.getOffset());
                    sub.getListener().onPublish(sub, publishEvent);
                    if (parseFrom2.getOffset() > 0) {
                        sub.setLastOffset(parseFrom2.getOffset());
                    }
                } else {
                    ServerSubscription serverSub = getServerSub(channel);
                    if (serverSub != null) {
                        ServerPublishEvent serverPublishEvent = new ServerPublishEvent();
                        serverPublishEvent.setChannel(channel);
                        serverPublishEvent.setData(parseFrom2.getData().toByteArray());
                        serverPublishEvent.setInfo(fromProtocolClientInfo);
                        serverPublishEvent.setOffset(parseFrom2.getOffset());
                        this.listener.onPublish(this, serverPublishEvent);
                        if (parseFrom2.getOffset() > 0) {
                            serverSub.setLastOffset(parseFrom2.getOffset());
                        }
                    }
                }
            } else if (parseFrom.getType() == Protocol.Push.PushType.SUBSCRIBE) {
                Protocol.Subscribe parseFrom3 = Protocol.Subscribe.parseFrom(parseFrom.getData());
                ServerSubscription serverSubscription = new ServerSubscription(Boolean.valueOf(parseFrom3.getRecoverable()), parseFrom3.getOffset(), parseFrom3.getEpoch());
                this.serverSubs.put(channel, serverSubscription);
                serverSubscription.setRecoverable(Boolean.valueOf(parseFrom3.getRecoverable()));
                serverSubscription.setLastEpoch(parseFrom3.getEpoch());
                this.listener.onSubscribe(this, new ServerSubscribeEvent(channel, false, false));
                serverSubscription.setLastOffset(parseFrom3.getOffset());
            } else if (parseFrom.getType() == Protocol.Push.PushType.JOIN) {
                ClientInfo fromProtocolClientInfo2 = ClientInfo.fromProtocolClientInfo(Protocol.Join.parseFrom(parseFrom.getData()).getInfo());
                Subscription sub2 = getSub(channel);
                if (sub2 != null) {
                    JoinEvent joinEvent = new JoinEvent();
                    joinEvent.setInfo(fromProtocolClientInfo2);
                    sub2.getListener().onJoin(sub2, joinEvent);
                } else if (getServerSub(channel) != null) {
                    this.listener.onJoin(this, new ServerJoinEvent(channel, fromProtocolClientInfo2));
                }
            } else if (parseFrom.getType() == Protocol.Push.PushType.LEAVE) {
                Protocol.Leave parseFrom4 = Protocol.Leave.parseFrom(parseFrom.getData());
                LeaveEvent leaveEvent = new LeaveEvent();
                ClientInfo fromProtocolClientInfo3 = ClientInfo.fromProtocolClientInfo(parseFrom4.getInfo());
                Subscription sub3 = getSub(channel);
                if (sub3 != null) {
                    leaveEvent.setInfo(fromProtocolClientInfo3);
                    sub3.getListener().onLeave(sub3, leaveEvent);
                } else if (getServerSub(channel) != null) {
                    this.listener.onLeave(this, new ServerLeaveEvent(channel, fromProtocolClientInfo3));
                }
            } else if (parseFrom.getType() == Protocol.Push.PushType.UNSUBSCRIBE) {
                Protocol.Unsubscribe.parseFrom(parseFrom.getData());
                Subscription sub4 = getSub(channel);
                if (sub4 != null) {
                    sub4.unsubscribeNoResubscribe();
                } else if (getServerSub(channel) != null) {
                    this.listener.onUnsubscribe(this, new ServerUnsubscribeEvent(channel));
                    this.serverSubs.remove(channel);
                }
            } else if (parseFrom.getType() == Protocol.Push.PushType.MESSAGE) {
                Protocol.Message parseFrom5 = Protocol.Message.parseFrom(parseFrom.getData());
                MessageEvent messageEvent = new MessageEvent();
                messageEvent.setData(parseFrom5.getData().toByteArray());
                this.listener.onMessage(this, messageEvent);
            }
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    public void send(final byte[] bArr, final CompletionCallback completionCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7262lambda$send$22$iogithubcentrifugalcentrifugeClient(bArr, completionCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendSynchronized */
    public void m7262lambda$send$22$iogithubcentrifugalcentrifugeClient(byte[] bArr, final CompletionCallback completionCallback) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.SEND).setParams(Protocol.SendRequest.newBuilder().setData(ByteString.copyFrom(bArr)).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        this.futures.put(Integer.valueOf(build.getId()), completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda32
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7269xf2590628(build, completionCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda34
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7271xb995c2a(build, completionCallback, (Throwable) obj);
            }
        });
        if (this.state != ConnectionState.CONNECTED) {
            this.connectAsyncCommands.put(Integer.valueOf(build.getId()), build);
        } else if (!this.ws.send(okio.ByteString.of(serializeCommand(build)))) {
            completableFuture.completeExceptionally(new IOException());
        } else {
            completableFuture.complete(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSynchronized$23$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7269xf2590628(Protocol.Command command, CompletionCallback completionCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        completionCallback.onDone();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSynchronized$25$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7271xb995c2a(final Protocol.Command command, final CompletionCallback completionCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda22
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7270x7ef93129(command, completionCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$sendSynchronized$24$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7270x7ef93129(Protocol.Command command, CompletionCallback completionCallback, Throwable th) {
        cleanCommandFuture(command);
        completionCallback.onFailure(th);
    }

    private void enqueueCommandFuture(Protocol.Command command, CompletableFuture<Protocol.Reply> completableFuture) {
        this.futures.put(Integer.valueOf(command.getId()), completableFuture);
        if (this.state != ConnectionState.CONNECTED) {
            this.connectCommands.put(Integer.valueOf(command.getId()), command);
        } else if (this.ws.send(okio.ByteString.of(serializeCommand(command)))) {
        } else {
            completableFuture.completeExceptionally(new IOException());
        }
    }

    private ReplyError getReplyError(Protocol.Reply reply) {
        ReplyError replyError = new ReplyError();
        replyError.setCode(reply.getError().getCode());
        replyError.setMessage(reply.getError().getMessage());
        return replyError;
    }

    private void cleanCommandFuture(Protocol.Command command) {
        this.futures.remove(Integer.valueOf(command.getId()));
        if (this.connectCommands.get(Integer.valueOf(command.getId())) != null) {
            this.connectCommands.remove(Integer.valueOf(command.getId()));
        }
        if (this.connectAsyncCommands.get(Integer.valueOf(command.getId())) != null) {
            this.connectAsyncCommands.remove(Integer.valueOf(command.getId()));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$rpc$26$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7255lambda$rpc$26$iogithubcentrifugalcentrifugeClient(byte[] bArr, ReplyCallback replyCallback) {
        m7256lambda$rpc$27$iogithubcentrifugalcentrifugeClient(null, bArr, replyCallback);
    }

    public void rpc(final byte[] bArr, final ReplyCallback<RPCResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda47
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7255lambda$rpc$26$iogithubcentrifugalcentrifugeClient(bArr, replyCallback);
            }
        });
    }

    public void rpc(final String str, final byte[] bArr, final ReplyCallback<RPCResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7256lambda$rpc$27$iogithubcentrifugalcentrifugeClient(str, bArr, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: rpcSynchronized */
    public void m7256lambda$rpc$27$iogithubcentrifugalcentrifugeClient(String str, byte[] bArr, final ReplyCallback<RPCResult> replyCallback) {
        Protocol.RPCRequest.Builder data = Protocol.RPCRequest.newBuilder().setData(ByteString.copyFrom(bArr));
        if (str != null) {
            data.setMethod(str);
        }
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.RPC).setParams(data.build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda53
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7257x86f24c8a(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda1
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7259x295629a1(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$rpcSynchronized$28$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7257x86f24c8a(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
            return;
        }
        try {
            Protocol.RPCResult parseFrom = Protocol.RPCResult.parseFrom(reply.getResult().toByteArray());
            RPCResult rPCResult = new RPCResult();
            rPCResult.setData(parseFrom.getData().toByteArray());
            replyCallback.onDone(null, rPCResult);
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$rpcSynchronized$30$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7259x295629a1(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7258x1392778b(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$rpcSynchronized$29$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7258x1392778b(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }

    public void publish(final String str, final byte[] bArr, final ReplyCallback<PublishResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7248lambda$publish$31$iogithubcentrifugalcentrifugeClient(str, bArr, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: publishSynchronized */
    public void m7248lambda$publish$31$iogithubcentrifugalcentrifugeClient(String str, byte[] bArr, final ReplyCallback<PublishResult> replyCallback) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.PUBLISH).setParams(Protocol.PublishRequest.newBuilder().setChannel(str).setData(ByteString.copyFrom(bArr)).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda35
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7249x652c0eb9(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda36
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7251x7e6c64bb(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$publishSynchronized$32$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7249x652c0eb9(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
        } else {
            replyCallback.onDone(null, new PublishResult());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$publishSynchronized$34$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7251x7e6c64bb(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7250xf1cc39ba(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$publishSynchronized$33$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7250xf1cc39ba(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }

    public void history(final String str, final HistoryOptions historyOptions, final ReplyCallback<HistoryResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7236lambda$history$35$iogithubcentrifugalcentrifugeClient(str, historyOptions, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: historySynchronized */
    public void m7236lambda$history$35$iogithubcentrifugalcentrifugeClient(String str, HistoryOptions historyOptions, final ReplyCallback<HistoryResult> replyCallback) {
        Protocol.HistoryRequest.Builder limit = Protocol.HistoryRequest.newBuilder().setChannel(str).setReverse(historyOptions.getReverse()).setLimit(historyOptions.getLimit());
        if (historyOptions.getSince() != null) {
            limit.setSince(historyOptions.getSince().toProto());
        }
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.HISTORY).setParams(limit.build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda39
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7237x60baa198(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda40
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7239x79faf79a(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$historySynchronized$36$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7237x60baa198(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
            return;
        }
        try {
            Protocol.HistoryResult parseFrom = Protocol.HistoryResult.parseFrom(reply.getResult().toByteArray());
            HistoryResult historyResult = new HistoryResult();
            List<Protocol.Publication> publicationsList = parseFrom.getPublicationsList();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < publicationsList.size(); i++) {
                Protocol.Publication publication = publicationsList.get(i);
                Publication publication2 = new Publication();
                publication2.setData(publication.getData().toByteArray());
                publication2.setOffset(publication.getOffset());
                arrayList.add(publication2);
            }
            historyResult.setPublications(arrayList);
            historyResult.setOffset(parseFrom.getOffset());
            historyResult.setEpoch(parseFrom.getEpoch());
            replyCallback.onDone(null, historyResult);
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$historySynchronized$38$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7239x79faf79a(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7238xed5acc99(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$historySynchronized$37$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7238xed5acc99(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }

    public void presence(final String str, final ReplyCallback<PresenceResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7240lambda$presence$39$iogithubcentrifugalcentrifugeClient(str, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: presenceSynchronized */
    public void m7240lambda$presence$39$iogithubcentrifugalcentrifugeClient(String str, final ReplyCallback<PresenceResult> replyCallback) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.PRESENCE).setParams(Protocol.PresenceRequest.newBuilder().setChannel(str).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda26
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7245xca16b310(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda27
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7247xe3570912(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceSynchronized$40$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7245xca16b310(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
            return;
        }
        try {
            Protocol.PresenceResult parseFrom = Protocol.PresenceResult.parseFrom(reply.getResult().toByteArray());
            PresenceResult presenceResult = new PresenceResult();
            Map<String, Protocol.ClientInfo> presenceMap = parseFrom.getPresenceMap();
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, Protocol.ClientInfo> entry : presenceMap.entrySet()) {
                hashMap.put(entry.getKey(), ClientInfo.fromProtocolClientInfo(entry.getValue()));
            }
            presenceResult.setPresence(hashMap);
            replyCallback.onDone(null, presenceResult);
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceSynchronized$42$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7247xe3570912(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7246x56b6de11(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceSynchronized$41$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7246x56b6de11(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }

    public void presenceStats(final String str, final ReplyCallback<PresenceStatsResult> replyCallback) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7241lambda$presenceStats$43$iogithubcentrifugalcentrifugeClient(str, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: presenceStatsSynchronized */
    public void m7241lambda$presenceStats$43$iogithubcentrifugalcentrifugeClient(String str, final ReplyCallback<PresenceStatsResult> replyCallback) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.PRESENCE_STATS).setParams(Protocol.PresenceStatsRequest.newBuilder().setChannel(str).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda5
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7242xcf5bad25(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda6
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7244xe89c0327(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceStatsSynchronized$44$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7242xcf5bad25(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
            return;
        }
        try {
            Protocol.PresenceStatsResult parseFrom = Protocol.PresenceStatsResult.parseFrom(reply.getResult().toByteArray());
            PresenceStatsResult presenceStatsResult = new PresenceStatsResult();
            presenceStatsResult.setNumClients(Integer.valueOf(parseFrom.getNumClients()));
            presenceStatsResult.setNumUsers(Integer.valueOf(parseFrom.getNumUsers()));
            replyCallback.onDone(null, presenceStatsResult);
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceStatsSynchronized$46$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7244xe89c0327(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda50
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7243x5bfbd826(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceStatsSynchronized$45$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7243x5bfbd826(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshSynchronized(String str, final ReplyCallback<Protocol.RefreshResult> replyCallback) {
        final Protocol.Command build = Protocol.Command.newBuilder().setId(getNextId()).setMethod(Protocol.Command.MethodType.REFRESH).setParams(Protocol.RefreshRequest.newBuilder().setToken(str).build().toByteString()).build();
        CompletableFuture<Protocol.Reply> completableFuture = new CompletableFuture<>();
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda0
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Client.this.m7252xf5728f91(build, replyCallback, (Protocol.Reply) obj);
            }
        }).orTimeout(this.opts.getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda11
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Client.this.m7254xeb2e593(build, replyCallback, (Throwable) obj);
            }
        });
        enqueueCommandFuture(build, completableFuture);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$refreshSynchronized$47$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7252xf5728f91(Protocol.Command command, ReplyCallback replyCallback, Protocol.Reply reply) {
        cleanCommandFuture(command);
        if (reply.getError().getCode() != 0) {
            replyCallback.onDone(getReplyError(reply), null);
            return;
        }
        try {
            replyCallback.onDone(null, Protocol.RefreshResult.parseFrom(reply.getResult().toByteArray()));
        } catch (InvalidProtocolBufferException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$refreshSynchronized$49$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ Void m7254xeb2e593(final Protocol.Command command, final ReplyCallback replyCallback, final Throwable th) {
        this.executor.submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Client$$ExternalSyntheticLambda46
            @Override // java.lang.Runnable
            public final void run() {
                Client.this.m7253x8212ba92(command, replyCallback, th);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$refreshSynchronized$48$io-github-centrifugal-centrifuge-Client  reason: not valid java name */
    public /* synthetic */ void m7253x8212ba92(Protocol.Command command, ReplyCallback replyCallback, Throwable th) {
        cleanCommandFuture(command);
        replyCallback.onFailure(th);
    }
}
