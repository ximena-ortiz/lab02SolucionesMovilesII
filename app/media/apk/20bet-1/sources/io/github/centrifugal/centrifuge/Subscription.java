package io.github.centrifugal.centrifuge;

import io.github.centrifugal.centrifuge.internal.protocol.Protocol;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java8.util.concurrent.CompletableFuture;
import java8.util.function.Consumer;
import java8.util.function.Function;
/* loaded from: classes6.dex */
public class Subscription {
    private String channel;
    private Client client;
    private String lastEpoch;
    private long lastOffset;
    private SubscriptionEventListener listener;
    private boolean needRecover;
    private boolean recoverable;
    private SubscriptionState state = SubscriptionState.UNSUBSCRIBED;
    private Map<String, CompletableFuture<ReplyError>> futures = new ConcurrentHashMap();
    private Boolean needResubscribe = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Boolean getNeedResubscribe() {
        return this.needResubscribe;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubscriptionState getState() {
        return this.state;
    }

    public String getChannel() {
        return this.channel;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SubscriptionEventListener getListener() {
        return this.listener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Subscription(Client client, String str, SubscriptionEventListener subscriptionEventListener) {
        this.client = client;
        this.channel = str;
        this.listener = subscriptionEventListener;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getLastOffset() {
        return this.lastOffset;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setLastOffset(long j) {
        this.lastOffset = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String getLastEpoch() {
        return this.lastEpoch;
    }

    private void setLastEpoch(String str) {
        this.lastEpoch = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void moveToUnsubscribed() {
        this.state = SubscriptionState.UNSUBSCRIBED;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void moveToSubscribeSuccess(Protocol.SubscribeResult subscribeResult, boolean z) {
        this.state = SubscriptionState.SUBSCRIBED;
        setRecoverable(subscribeResult.getRecoverable());
        setLastEpoch(subscribeResult.getEpoch());
        this.listener.onSubscribeSuccess(this, new SubscribeSuccessEvent(Boolean.valueOf(z), Boolean.valueOf(subscribeResult.getRecovered())));
        if (subscribeResult.getPublicationsCount() > 0) {
            for (Protocol.Publication publication : subscribeResult.getPublicationsList()) {
                PublishEvent publishEvent = new PublishEvent();
                publishEvent.setData(publication.getData().toByteArray());
                publishEvent.setOffset(publication.getOffset());
                this.listener.onPublish(this, publishEvent);
                setLastOffset(publication.getOffset());
            }
        } else {
            setLastOffset(subscribeResult.getOffset());
        }
        for (Map.Entry<String, CompletableFuture<ReplyError>> entry : this.futures.entrySet()) {
            entry.getValue().complete(null);
        }
        this.futures.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void moveToSubscribeError(ReplyError replyError) {
        this.state = SubscriptionState.ERROR;
        SubscribeErrorEvent subscribeErrorEvent = new SubscribeErrorEvent();
        subscribeErrorEvent.setCode(Integer.valueOf(replyError.getCode()));
        subscribeErrorEvent.setMessage(replyError.getMessage());
        this.listener.onSubscribeError(this, subscribeErrorEvent);
        for (Map.Entry<String, CompletableFuture<ReplyError>> entry : this.futures.entrySet()) {
            entry.getValue().complete(replyError);
        }
        this.futures.clear();
    }

    public void subscribe() {
        this.client.getExecutor().submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                Subscription.this.m7300lambda$subscribe$0$iogithubcentrifugalcentrifugeSubscription();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$subscribe$0$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ void m7300lambda$subscribe$0$iogithubcentrifugalcentrifugeSubscription() {
        this.needResubscribe = true;
        if (this.state == SubscriptionState.SUBSCRIBED) {
            return;
        }
        this.client.subscribe(this);
        setNeedRecover(true);
    }

    public void unsubscribe() {
        _unsubscribe(true);
        setNeedRecover(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void unsubscribeNoResubscribe() {
        this.needResubscribe = false;
        _unsubscribe(false);
        setNeedRecover(false);
    }

    private void _unsubscribe(boolean z) {
        SubscriptionState subscriptionState = this.state;
        moveToUnsubscribed();
        if (subscriptionState == SubscriptionState.SUBSCRIBED) {
            this.listener.onUnsubscribe(this, new UnsubscribeEvent());
        }
        if (z) {
            this.client.unsubscribe(getChannel());
        }
    }

    public void publish(final byte[] bArr, final ReplyCallback<PublishResult> replyCallback) {
        this.client.getExecutor().submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                Subscription.this.m7297lambda$publish$1$iogithubcentrifugalcentrifugeSubscription(bArr, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: publishSynchronized */
    public void m7297lambda$publish$1$iogithubcentrifugalcentrifugeSubscription(final byte[] bArr, final ReplyCallback<PublishResult> replyCallback) {
        CompletableFuture<ReplyError> completableFuture = new CompletableFuture<>();
        final String uuid = UUID.randomUUID().toString();
        this.futures.put(uuid, completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda11
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Subscription.this.m7298xc2dc7f62(replyCallback, uuid, bArr, (ReplyError) obj);
            }
        }).orTimeout(this.client.getOpts().getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda12
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Subscription.this.m7299x3856a5a3(uuid, replyCallback, (Throwable) obj);
            }
        });
        if (this.state == SubscriptionState.SUBSCRIBED) {
            completableFuture.complete(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$publishSynchronized$2$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ void m7298xc2dc7f62(ReplyCallback replyCallback, String str, byte[] bArr, ReplyError replyError) {
        if (replyError != null) {
            replyCallback.onDone(replyError, null);
            return;
        }
        this.futures.remove(str);
        this.client.publish(getChannel(), bArr, replyCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$publishSynchronized$3$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ Void m7299x3856a5a3(String str, ReplyCallback replyCallback, Throwable th) {
        this.futures.remove(str);
        replyCallback.onFailure(th);
        return null;
    }

    public void history(final HistoryOptions historyOptions, final ReplyCallback<HistoryResult> replyCallback) {
        this.client.getExecutor().submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                Subscription.this.m7288lambda$history$4$iogithubcentrifugalcentrifugeSubscription(historyOptions, replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: historySynchronized */
    public void m7288lambda$history$4$iogithubcentrifugalcentrifugeSubscription(final HistoryOptions historyOptions, final ReplyCallback<HistoryResult> replyCallback) {
        CompletableFuture<ReplyError> completableFuture = new CompletableFuture<>();
        final String uuid = UUID.randomUUID().toString();
        this.futures.put(uuid, completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda0
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Subscription.this.m7289xeab21c2a(replyCallback, uuid, historyOptions, (ReplyError) obj);
            }
        }).orTimeout(this.client.getOpts().getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda4
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Subscription.this.m7290x602c426b(uuid, replyCallback, (Throwable) obj);
            }
        });
        if (this.state == SubscriptionState.SUBSCRIBED) {
            completableFuture.complete(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$historySynchronized$5$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ void m7289xeab21c2a(ReplyCallback replyCallback, String str, HistoryOptions historyOptions, ReplyError replyError) {
        if (replyError != null) {
            replyCallback.onDone(replyError, null);
            return;
        }
        this.futures.remove(str);
        this.client.history(getChannel(), historyOptions, replyCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$historySynchronized$6$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ Void m7290x602c426b(String str, ReplyCallback replyCallback, Throwable th) {
        this.futures.remove(str);
        replyCallback.onFailure(th);
        return null;
    }

    public void presence(final ReplyCallback<PresenceResult> replyCallback) {
        this.client.getExecutor().submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                Subscription.this.m7291lambda$presence$7$iogithubcentrifugalcentrifugeSubscription(replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: presenceSynchronized */
    public void m7291lambda$presence$7$iogithubcentrifugalcentrifugeSubscription(final ReplyCallback<PresenceResult> replyCallback) {
        CompletableFuture<ReplyError> completableFuture = new CompletableFuture<>();
        final String uuid = UUID.randomUUID().toString();
        this.futures.put(uuid, completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda5
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Subscription.this.m7295xdbfd3ee(replyCallback, uuid, (ReplyError) obj);
            }
        }).orTimeout(this.client.getOpts().getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda6
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Subscription.this.m7296x8339fa2f(uuid, replyCallback, (Throwable) obj);
            }
        });
        if (this.state == SubscriptionState.SUBSCRIBED) {
            completableFuture.complete(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceSynchronized$8$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ void m7295xdbfd3ee(ReplyCallback replyCallback, String str, ReplyError replyError) {
        if (replyError != null) {
            replyCallback.onDone(replyError, null);
            return;
        }
        this.futures.remove(str);
        this.client.presence(getChannel(), replyCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceSynchronized$9$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ Void m7296x8339fa2f(String str, ReplyCallback replyCallback, Throwable th) {
        this.futures.remove(str);
        replyCallback.onFailure(th);
        return null;
    }

    public void presenceStats(final ReplyCallback<PresenceStatsResult> replyCallback) {
        this.client.getExecutor().submit(new Runnable() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                Subscription.this.m7292x262bc08a(replyCallback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: presenceStatsSynchronized */
    public void m7292x262bc08a(final ReplyCallback<PresenceStatsResult> replyCallback) {
        CompletableFuture<ReplyError> completableFuture = new CompletableFuture<>();
        final String uuid = UUID.randomUUID().toString();
        this.futures.put(uuid, completableFuture);
        completableFuture.thenAccept(new Consumer() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda7
            @Override // java8.util.function.Consumer
            public final void accept(Object obj) {
                Subscription.this.m7293xca92ce97(replyCallback, uuid, (ReplyError) obj);
            }
        }).orTimeout(this.client.getOpts().getTimeout(), TimeUnit.MILLISECONDS).exceptionally(new Function() { // from class: io.github.centrifugal.centrifuge.Subscription$$ExternalSyntheticLambda8
            @Override // java8.util.function.Function
            public final Object apply(Object obj) {
                return Subscription.this.m7294x400cf4d8(uuid, replyCallback, (Throwable) obj);
            }
        });
        if (this.state == SubscriptionState.SUBSCRIBED) {
            completableFuture.complete(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceStatsSynchronized$11$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ void m7293xca92ce97(ReplyCallback replyCallback, String str, ReplyError replyError) {
        if (replyError != null) {
            replyCallback.onDone(replyError, null);
            return;
        }
        this.futures.remove(str);
        this.client.presenceStats(getChannel(), replyCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: lambda$presenceStatsSynchronized$12$io-github-centrifugal-centrifuge-Subscription  reason: not valid java name */
    public /* synthetic */ Void m7294x400cf4d8(String str, ReplyCallback replyCallback, Throwable th) {
        this.futures.remove(str);
        replyCallback.onFailure(th);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isRecoverable() {
        return this.recoverable;
    }

    public void setRecoverable(boolean z) {
        this.recoverable = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean getNeedRecover() {
        return this.needRecover;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNeedRecover(boolean z) {
        this.needRecover = z;
    }
}
