package io.github.centrifugal.centrifuge.internal.protocol;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes6.dex */
public final class Protocol {

    /* loaded from: classes6.dex */
    public interface ClientInfoOrBuilder extends MessageLiteOrBuilder {
        ByteString getChanInfo();

        String getClient();

        ByteString getClientBytes();

        ByteString getConnInfo();

        String getUser();

        ByteString getUserBytes();
    }

    /* loaded from: classes6.dex */
    public interface CommandOrBuilder extends MessageLiteOrBuilder {
        int getId();

        Command.MethodType getMethod();

        int getMethodValue();

        ByteString getParams();
    }

    /* loaded from: classes6.dex */
    public interface ConnectOrBuilder extends MessageLiteOrBuilder {
        boolean containsSubs(String str);

        String getClient();

        ByteString getClientBytes();

        ByteString getData();

        boolean getExpires();

        @Deprecated
        Map<String, SubscribeResult> getSubs();

        int getSubsCount();

        Map<String, SubscribeResult> getSubsMap();

        SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult);

        SubscribeResult getSubsOrThrow(String str);

        int getTtl();

        String getVersion();

        ByteString getVersionBytes();
    }

    /* loaded from: classes6.dex */
    public interface ConnectRequestOrBuilder extends MessageLiteOrBuilder {
        boolean containsSubs(String str);

        ByteString getData();

        String getName();

        ByteString getNameBytes();

        @Deprecated
        Map<String, SubscribeRequest> getSubs();

        int getSubsCount();

        Map<String, SubscribeRequest> getSubsMap();

        SubscribeRequest getSubsOrDefault(String str, SubscribeRequest subscribeRequest);

        SubscribeRequest getSubsOrThrow(String str);

        String getToken();

        ByteString getTokenBytes();

        String getVersion();

        ByteString getVersionBytes();
    }

    /* loaded from: classes6.dex */
    public interface ConnectResultOrBuilder extends MessageLiteOrBuilder {
        boolean containsSubs(String str);

        String getClient();

        ByteString getClientBytes();

        ByteString getData();

        boolean getExpires();

        @Deprecated
        Map<String, SubscribeResult> getSubs();

        int getSubsCount();

        Map<String, SubscribeResult> getSubsMap();

        SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult);

        SubscribeResult getSubsOrThrow(String str);

        int getTtl();

        String getVersion();

        ByteString getVersionBytes();
    }

    /* loaded from: classes6.dex */
    public interface DisconnectOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        String getReason();

        ByteString getReasonBytes();

        boolean getReconnect();
    }

    /* loaded from: classes6.dex */
    public interface ErrorOrBuilder extends MessageLiteOrBuilder {
        int getCode();

        String getMessage();

        ByteString getMessageBytes();
    }

    /* loaded from: classes6.dex */
    public interface HistoryRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();

        int getLimit();

        boolean getReverse();

        StreamPosition getSince();

        boolean hasSince();
    }

    /* loaded from: classes6.dex */
    public interface HistoryResultOrBuilder extends MessageLiteOrBuilder {
        String getEpoch();

        ByteString getEpochBytes();

        long getOffset();

        Publication getPublications(int i);

        int getPublicationsCount();

        List<Publication> getPublicationsList();
    }

    /* loaded from: classes6.dex */
    public interface JoinOrBuilder extends MessageLiteOrBuilder {
        ClientInfo getInfo();

        boolean hasInfo();
    }

    /* loaded from: classes6.dex */
    public interface LeaveOrBuilder extends MessageLiteOrBuilder {
        ClientInfo getInfo();

        boolean hasInfo();
    }

    /* loaded from: classes6.dex */
    public interface MessageOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();
    }

    /* loaded from: classes6.dex */
    public interface PingRequestOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes6.dex */
    public interface PingResultOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes6.dex */
    public interface PresenceRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();
    }

    /* loaded from: classes6.dex */
    public interface PresenceResultOrBuilder extends MessageLiteOrBuilder {
        boolean containsPresence(String str);

        @Deprecated
        Map<String, ClientInfo> getPresence();

        int getPresenceCount();

        Map<String, ClientInfo> getPresenceMap();

        ClientInfo getPresenceOrDefault(String str, ClientInfo clientInfo);

        ClientInfo getPresenceOrThrow(String str);
    }

    /* loaded from: classes6.dex */
    public interface PresenceStatsRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();
    }

    /* loaded from: classes6.dex */
    public interface PresenceStatsResultOrBuilder extends MessageLiteOrBuilder {
        int getNumClients();

        int getNumUsers();
    }

    /* loaded from: classes6.dex */
    public interface PublicationOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        ClientInfo getInfo();

        long getOffset();

        boolean hasInfo();
    }

    /* loaded from: classes6.dex */
    public interface PublishRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();

        ByteString getData();
    }

    /* loaded from: classes6.dex */
    public interface PublishResultOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes6.dex */
    public interface PushOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();

        ByteString getData();

        Push.PushType getType();

        int getTypeValue();
    }

    /* loaded from: classes6.dex */
    public interface RPCRequestOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        String getMethod();

        ByteString getMethodBytes();
    }

    /* loaded from: classes6.dex */
    public interface RPCResultOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();
    }

    /* loaded from: classes6.dex */
    public interface RefreshOrBuilder extends MessageLiteOrBuilder {
        boolean getExpires();

        int getTtl();
    }

    /* loaded from: classes6.dex */
    public interface RefreshRequestOrBuilder extends MessageLiteOrBuilder {
        String getToken();

        ByteString getTokenBytes();
    }

    /* loaded from: classes6.dex */
    public interface RefreshResultOrBuilder extends MessageLiteOrBuilder {
        String getClient();

        ByteString getClientBytes();

        boolean getExpires();

        int getTtl();

        String getVersion();

        ByteString getVersionBytes();
    }

    /* loaded from: classes6.dex */
    public interface ReplyOrBuilder extends MessageLiteOrBuilder {
        Error getError();

        int getId();

        ByteString getResult();

        boolean hasError();
    }

    /* loaded from: classes6.dex */
    public interface SendRequestOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();
    }

    /* loaded from: classes6.dex */
    public interface StreamPositionOrBuilder extends MessageLiteOrBuilder {
        String getEpoch();

        ByteString getEpochBytes();

        long getOffset();
    }

    /* loaded from: classes6.dex */
    public interface SubRefreshRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();

        String getToken();

        ByteString getTokenBytes();
    }

    /* loaded from: classes6.dex */
    public interface SubRefreshResultOrBuilder extends MessageLiteOrBuilder {
        boolean getExpires();

        int getTtl();
    }

    /* loaded from: classes6.dex */
    public interface SubscribeOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        String getEpoch();

        ByteString getEpochBytes();

        long getOffset();

        boolean getPositioned();

        boolean getRecoverable();
    }

    /* loaded from: classes6.dex */
    public interface SubscribeRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();

        String getEpoch();

        ByteString getEpochBytes();

        long getOffset();

        boolean getRecover();

        String getToken();

        ByteString getTokenBytes();
    }

    /* loaded from: classes6.dex */
    public interface SubscribeResultOrBuilder extends MessageLiteOrBuilder {
        ByteString getData();

        String getEpoch();

        ByteString getEpochBytes();

        boolean getExpires();

        long getOffset();

        boolean getPositioned();

        Publication getPublications(int i);

        int getPublicationsCount();

        List<Publication> getPublicationsList();

        boolean getRecoverable();

        boolean getRecovered();

        int getTtl();
    }

    /* loaded from: classes6.dex */
    public interface UnsubscribeOrBuilder extends MessageLiteOrBuilder {
    }

    /* loaded from: classes6.dex */
    public interface UnsubscribeRequestOrBuilder extends MessageLiteOrBuilder {
        String getChannel();

        ByteString getChannelBytes();
    }

    /* loaded from: classes6.dex */
    public interface UnsubscribeResultOrBuilder extends MessageLiteOrBuilder {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Protocol() {
    }

    /* loaded from: classes6.dex */
    public static final class Error extends GeneratedMessageLite<Error, Builder> implements ErrorOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final Error DEFAULT_INSTANCE;
        public static final int MESSAGE_FIELD_NUMBER = 2;
        private static volatile Parser<Error> PARSER;
        private int code_;
        private String message_ = "";

        private Error() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
        public int getCode() {
            return this.code_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
        public String getMessage() {
            return this.message_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8(this.message_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessage(String str) {
            str.getClass();
            this.message_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMessage() {
            this.message_ = getDefaultInstance().getMessage();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMessageBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.message_ = byteString.toStringUtf8();
        }

        public static Error parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Error parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Error parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Error parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Error parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Error parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Error parseFrom(InputStream inputStream) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Error parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Error parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Error) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Error parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Error) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Error parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Error parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Error) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Error error) {
            return DEFAULT_INSTANCE.createBuilder(error);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Error, Builder> implements ErrorOrBuilder {
            private Builder() {
                super(Error.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
            public int getCode() {
                return ((Error) this.instance).getCode();
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((Error) this.instance).setCode(i);
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((Error) this.instance).clearCode();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
            public String getMessage() {
                return ((Error) this.instance).getMessage();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ErrorOrBuilder
            public ByteString getMessageBytes() {
                return ((Error) this.instance).getMessageBytes();
            }

            public Builder setMessage(String str) {
                copyOnWrite();
                ((Error) this.instance).setMessage(str);
                return this;
            }

            public Builder clearMessage() {
                copyOnWrite();
                ((Error) this.instance).clearMessage();
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) {
                copyOnWrite();
                ((Error) this.instance).setMessageBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Error();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{"code_", "message_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Error> parser = PARSER;
                    if (parser == null) {
                        synchronized (Error.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Error error = new Error();
            DEFAULT_INSTANCE = error;
            GeneratedMessageLite.registerDefaultInstance(Error.class, error);
        }

        public static Error getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Error> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* renamed from: io.github.centrifugal.centrifuge.internal.protocol.Protocol$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public static final class Command extends GeneratedMessageLite<Command, Builder> implements CommandOrBuilder {
        private static final Command DEFAULT_INSTANCE;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int METHOD_FIELD_NUMBER = 2;
        public static final int PARAMS_FIELD_NUMBER = 3;
        private static volatile Parser<Command> PARSER;
        private int id_;
        private int method_;
        private ByteString params_ = ByteString.EMPTY;

        private Command() {
        }

        /* loaded from: classes6.dex */
        public enum MethodType implements Internal.EnumLite {
            CONNECT(0),
            SUBSCRIBE(1),
            UNSUBSCRIBE(2),
            PUBLISH(3),
            PRESENCE(4),
            PRESENCE_STATS(5),
            HISTORY(6),
            PING(7),
            SEND(8),
            RPC(9),
            REFRESH(10),
            SUB_REFRESH(11),
            UNRECOGNIZED(-1);
            
            public static final int CONNECT_VALUE = 0;
            public static final int HISTORY_VALUE = 6;
            public static final int PING_VALUE = 7;
            public static final int PRESENCE_STATS_VALUE = 5;
            public static final int PRESENCE_VALUE = 4;
            public static final int PUBLISH_VALUE = 3;
            public static final int REFRESH_VALUE = 10;
            public static final int RPC_VALUE = 9;
            public static final int SEND_VALUE = 8;
            public static final int SUBSCRIBE_VALUE = 1;
            public static final int SUB_REFRESH_VALUE = 11;
            public static final int UNSUBSCRIBE_VALUE = 2;
            private static final Internal.EnumLiteMap<MethodType> internalValueMap = new Internal.EnumLiteMap<MethodType>() { // from class: io.github.centrifugal.centrifuge.internal.protocol.Protocol.Command.MethodType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public MethodType findValueByNumber(int i) {
                    return MethodType.forNumber(i);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static MethodType valueOf(int i) {
                return forNumber(i);
            }

            public static MethodType forNumber(int i) {
                switch (i) {
                    case 0:
                        return CONNECT;
                    case 1:
                        return SUBSCRIBE;
                    case 2:
                        return UNSUBSCRIBE;
                    case 3:
                        return PUBLISH;
                    case 4:
                        return PRESENCE;
                    case 5:
                        return PRESENCE_STATS;
                    case 6:
                        return HISTORY;
                    case 7:
                        return PING;
                    case 8:
                        return SEND;
                    case 9:
                        return RPC;
                    case 10:
                        return REFRESH;
                    case 11:
                        return SUB_REFRESH;
                    default:
                        return null;
                }
            }

            public static Internal.EnumLiteMap<MethodType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return MethodTypeVerifier.INSTANCE;
            }

            /* loaded from: classes6.dex */
            private static final class MethodTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new MethodTypeVerifier();

                private MethodTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return MethodType.forNumber(i) != null;
                }
            }

            MethodType(int i) {
                this.value = i;
            }
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
        public int getId() {
            return this.id_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(int i) {
            this.id_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
        public int getMethodValue() {
            return this.method_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
        public MethodType getMethod() {
            MethodType forNumber = MethodType.forNumber(this.method_);
            return forNumber == null ? MethodType.UNRECOGNIZED : forNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethodValue(int i) {
            this.method_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethod(MethodType methodType) {
            this.method_ = methodType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMethod() {
            this.method_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
        public ByteString getParams() {
            return this.params_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setParams(ByteString byteString) {
            byteString.getClass();
            this.params_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearParams() {
            this.params_ = getDefaultInstance().getParams();
        }

        public static Command parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Command parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Command parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Command parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Command parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Command parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Command parseFrom(InputStream inputStream) throws IOException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Command parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Command parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Command) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Command parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Command parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Command parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Command) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Command command) {
            return DEFAULT_INSTANCE.createBuilder(command);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Command, Builder> implements CommandOrBuilder {
            private Builder() {
                super(Command.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
            public int getId() {
                return ((Command) this.instance).getId();
            }

            public Builder setId(int i) {
                copyOnWrite();
                ((Command) this.instance).setId(i);
                return this;
            }

            public Builder clearId() {
                copyOnWrite();
                ((Command) this.instance).clearId();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
            public int getMethodValue() {
                return ((Command) this.instance).getMethodValue();
            }

            public Builder setMethodValue(int i) {
                copyOnWrite();
                ((Command) this.instance).setMethodValue(i);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
            public MethodType getMethod() {
                return ((Command) this.instance).getMethod();
            }

            public Builder setMethod(MethodType methodType) {
                copyOnWrite();
                ((Command) this.instance).setMethod(methodType);
                return this;
            }

            public Builder clearMethod() {
                copyOnWrite();
                ((Command) this.instance).clearMethod();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.CommandOrBuilder
            public ByteString getParams() {
                return ((Command) this.instance).getParams();
            }

            public Builder setParams(ByteString byteString) {
                copyOnWrite();
                ((Command) this.instance).setParams(byteString);
                return this;
            }

            public Builder clearParams() {
                copyOnWrite();
                ((Command) this.instance).clearParams();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Command();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\f\u0003\n", new Object[]{"id_", "method_", "params_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Command> parser = PARSER;
                    if (parser == null) {
                        synchronized (Command.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Command command = new Command();
            DEFAULT_INSTANCE = command;
            GeneratedMessageLite.registerDefaultInstance(Command.class, command);
        }

        public static Command getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Command> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Reply extends GeneratedMessageLite<Reply, Builder> implements ReplyOrBuilder {
        private static final Reply DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 2;
        public static final int ID_FIELD_NUMBER = 1;
        private static volatile Parser<Reply> PARSER = null;
        public static final int RESULT_FIELD_NUMBER = 3;
        private Error error_;
        private int id_;
        private ByteString result_ = ByteString.EMPTY;

        private Reply() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
        public int getId() {
            return this.id_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setId(int i) {
            this.id_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearId() {
            this.id_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
        public boolean hasError() {
            return this.error_ != null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
        public Error getError() {
            Error error = this.error_;
            return error == null ? Error.getDefaultInstance() : error;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setError(Error error) {
            error.getClass();
            this.error_ = error;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeError(Error error) {
            error.getClass();
            Error error2 = this.error_;
            if (error2 != null && error2 != Error.getDefaultInstance()) {
                this.error_ = Error.newBuilder(this.error_).mergeFrom((Error.Builder) error).buildPartial();
            } else {
                this.error_ = error;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearError() {
            this.error_ = null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
        public ByteString getResult() {
            return this.result_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setResult(ByteString byteString) {
            byteString.getClass();
            this.result_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearResult() {
            this.result_ = getDefaultInstance().getResult();
        }

        public static Reply parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Reply parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Reply parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Reply parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Reply parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Reply parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Reply parseFrom(InputStream inputStream) throws IOException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Reply parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Reply parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Reply) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Reply parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Reply) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Reply parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Reply parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Reply) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Reply reply) {
            return DEFAULT_INSTANCE.createBuilder(reply);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Reply, Builder> implements ReplyOrBuilder {
            private Builder() {
                super(Reply.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
            public int getId() {
                return ((Reply) this.instance).getId();
            }

            public Builder setId(int i) {
                copyOnWrite();
                ((Reply) this.instance).setId(i);
                return this;
            }

            public Builder clearId() {
                copyOnWrite();
                ((Reply) this.instance).clearId();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
            public boolean hasError() {
                return ((Reply) this.instance).hasError();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
            public Error getError() {
                return ((Reply) this.instance).getError();
            }

            public Builder setError(Error error) {
                copyOnWrite();
                ((Reply) this.instance).setError(error);
                return this;
            }

            public Builder setError(Error.Builder builder) {
                copyOnWrite();
                ((Reply) this.instance).setError(builder.build());
                return this;
            }

            public Builder mergeError(Error error) {
                copyOnWrite();
                ((Reply) this.instance).mergeError(error);
                return this;
            }

            public Builder clearError() {
                copyOnWrite();
                ((Reply) this.instance).clearError();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ReplyOrBuilder
            public ByteString getResult() {
                return ((Reply) this.instance).getResult();
            }

            public Builder setResult(ByteString byteString) {
                copyOnWrite();
                ((Reply) this.instance).setResult(byteString);
                return this;
            }

            public Builder clearResult() {
                copyOnWrite();
                ((Reply) this.instance).clearResult();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Reply();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"id_", "error_", "result_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Reply> parser = PARSER;
                    if (parser == null) {
                        synchronized (Reply.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Reply reply = new Reply();
            DEFAULT_INSTANCE = reply;
            GeneratedMessageLite.registerDefaultInstance(Reply.class, reply);
        }

        public static Reply getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Reply> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Push extends GeneratedMessageLite<Push, Builder> implements PushOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 2;
        public static final int DATA_FIELD_NUMBER = 3;
        private static final Push DEFAULT_INSTANCE;
        private static volatile Parser<Push> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        private String channel_ = "";
        private ByteString data_ = ByteString.EMPTY;
        private int type_;

        private Push() {
        }

        /* loaded from: classes6.dex */
        public enum PushType implements Internal.EnumLite {
            PUBLICATION(0),
            JOIN(1),
            LEAVE(2),
            UNSUBSCRIBE(3),
            MESSAGE(4),
            SUBSCRIBE(5),
            CONNECT(6),
            DISCONNECT(7),
            REFRESH(8),
            UNRECOGNIZED(-1);
            
            public static final int CONNECT_VALUE = 6;
            public static final int DISCONNECT_VALUE = 7;
            public static final int JOIN_VALUE = 1;
            public static final int LEAVE_VALUE = 2;
            public static final int MESSAGE_VALUE = 4;
            public static final int PUBLICATION_VALUE = 0;
            public static final int REFRESH_VALUE = 8;
            public static final int SUBSCRIBE_VALUE = 5;
            public static final int UNSUBSCRIBE_VALUE = 3;
            private static final Internal.EnumLiteMap<PushType> internalValueMap = new Internal.EnumLiteMap<PushType>() { // from class: io.github.centrifugal.centrifuge.internal.protocol.Protocol.Push.PushType.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public PushType findValueByNumber(int i) {
                    return PushType.forNumber(i);
                }
            };
            private final int value;

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static PushType valueOf(int i) {
                return forNumber(i);
            }

            public static PushType forNumber(int i) {
                switch (i) {
                    case 0:
                        return PUBLICATION;
                    case 1:
                        return JOIN;
                    case 2:
                        return LEAVE;
                    case 3:
                        return UNSUBSCRIBE;
                    case 4:
                        return MESSAGE;
                    case 5:
                        return SUBSCRIBE;
                    case 6:
                        return CONNECT;
                    case 7:
                        return DISCONNECT;
                    case 8:
                        return REFRESH;
                    default:
                        return null;
                }
            }

            public static Internal.EnumLiteMap<PushType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return PushTypeVerifier.INSTANCE;
            }

            /* loaded from: classes6.dex */
            private static final class PushTypeVerifier implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new PushTypeVerifier();

                private PushTypeVerifier() {
                }

                @Override // com.google.protobuf.Internal.EnumVerifier
                public boolean isInRange(int i) {
                    return PushType.forNumber(i) != null;
                }
            }

            PushType(int i) {
                this.value = i;
            }
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
        public PushType getType() {
            PushType forNumber = PushType.forNumber(this.type_);
            return forNumber == null ? PushType.UNRECOGNIZED : forNumber;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeValue(int i) {
            this.type_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(PushType pushType) {
            this.type_ = pushType.getNumber();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static Push parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Push parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Push parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Push parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Push parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Push parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Push parseFrom(InputStream inputStream) throws IOException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Push parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Push parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Push) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Push parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Push) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Push parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Push parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Push) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Push push) {
            return DEFAULT_INSTANCE.createBuilder(push);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Push, Builder> implements PushOrBuilder {
            private Builder() {
                super(Push.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
            public int getTypeValue() {
                return ((Push) this.instance).getTypeValue();
            }

            public Builder setTypeValue(int i) {
                copyOnWrite();
                ((Push) this.instance).setTypeValue(i);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
            public PushType getType() {
                return ((Push) this.instance).getType();
            }

            public Builder setType(PushType pushType) {
                copyOnWrite();
                ((Push) this.instance).setType(pushType);
                return this;
            }

            public Builder clearType() {
                copyOnWrite();
                ((Push) this.instance).clearType();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
            public String getChannel() {
                return ((Push) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
            public ByteString getChannelBytes() {
                return ((Push) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((Push) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((Push) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((Push) this.instance).setChannelBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PushOrBuilder
            public ByteString getData() {
                return ((Push) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((Push) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((Push) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Push();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003\n", new Object[]{"type_", "channel_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Push> parser = PARSER;
                    if (parser == null) {
                        synchronized (Push.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Push push = new Push();
            DEFAULT_INSTANCE = push;
            GeneratedMessageLite.registerDefaultInstance(Push.class, push);
        }

        public static Push getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Push> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class ClientInfo extends GeneratedMessageLite<ClientInfo, Builder> implements ClientInfoOrBuilder {
        public static final int CHAN_INFO_FIELD_NUMBER = 4;
        public static final int CLIENT_FIELD_NUMBER = 2;
        public static final int CONN_INFO_FIELD_NUMBER = 3;
        private static final ClientInfo DEFAULT_INSTANCE;
        private static volatile Parser<ClientInfo> PARSER = null;
        public static final int USER_FIELD_NUMBER = 1;
        private String user_ = "";
        private String client_ = "";
        private ByteString connInfo_ = ByteString.EMPTY;
        private ByteString chanInfo_ = ByteString.EMPTY;

        private ClientInfo() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public String getUser() {
            return this.user_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public ByteString getUserBytes() {
            return ByteString.copyFromUtf8(this.user_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUser(String str) {
            str.getClass();
            this.user_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUser() {
            this.user_ = getDefaultInstance().getUser();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUserBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.user_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public String getClient() {
            return this.client_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public ByteString getClientBytes() {
            return ByteString.copyFromUtf8(this.client_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClient(String str) {
            str.getClass();
            this.client_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClient() {
            this.client_ = getDefaultInstance().getClient();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.client_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public ByteString getConnInfo() {
            return this.connInfo_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setConnInfo(ByteString byteString) {
            byteString.getClass();
            this.connInfo_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConnInfo() {
            this.connInfo_ = getDefaultInstance().getConnInfo();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
        public ByteString getChanInfo() {
            return this.chanInfo_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChanInfo(ByteString byteString) {
            byteString.getClass();
            this.chanInfo_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChanInfo() {
            this.chanInfo_ = getDefaultInstance().getChanInfo();
        }

        public static ClientInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ClientInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ClientInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ClientInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ClientInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ClientInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ClientInfo parseFrom(InputStream inputStream) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ClientInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ClientInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientInfo) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ClientInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ClientInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ClientInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ClientInfo clientInfo) {
            return DEFAULT_INSTANCE.createBuilder(clientInfo);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ClientInfo, Builder> implements ClientInfoOrBuilder {
            private Builder() {
                super(ClientInfo.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public String getUser() {
                return ((ClientInfo) this.instance).getUser();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public ByteString getUserBytes() {
                return ((ClientInfo) this.instance).getUserBytes();
            }

            public Builder setUser(String str) {
                copyOnWrite();
                ((ClientInfo) this.instance).setUser(str);
                return this;
            }

            public Builder clearUser() {
                copyOnWrite();
                ((ClientInfo) this.instance).clearUser();
                return this;
            }

            public Builder setUserBytes(ByteString byteString) {
                copyOnWrite();
                ((ClientInfo) this.instance).setUserBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public String getClient() {
                return ((ClientInfo) this.instance).getClient();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public ByteString getClientBytes() {
                return ((ClientInfo) this.instance).getClientBytes();
            }

            public Builder setClient(String str) {
                copyOnWrite();
                ((ClientInfo) this.instance).setClient(str);
                return this;
            }

            public Builder clearClient() {
                copyOnWrite();
                ((ClientInfo) this.instance).clearClient();
                return this;
            }

            public Builder setClientBytes(ByteString byteString) {
                copyOnWrite();
                ((ClientInfo) this.instance).setClientBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public ByteString getConnInfo() {
                return ((ClientInfo) this.instance).getConnInfo();
            }

            public Builder setConnInfo(ByteString byteString) {
                copyOnWrite();
                ((ClientInfo) this.instance).setConnInfo(byteString);
                return this;
            }

            public Builder clearConnInfo() {
                copyOnWrite();
                ((ClientInfo) this.instance).clearConnInfo();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ClientInfoOrBuilder
            public ByteString getChanInfo() {
                return ((ClientInfo) this.instance).getChanInfo();
            }

            public Builder setChanInfo(ByteString byteString) {
                copyOnWrite();
                ((ClientInfo) this.instance).setChanInfo(byteString);
                return this;
            }

            public Builder clearChanInfo() {
                copyOnWrite();
                ((ClientInfo) this.instance).clearChanInfo();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ClientInfo();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\n\u0004\n", new Object[]{"user_", "client_", "connInfo_", "chanInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ClientInfo> parser = PARSER;
                    if (parser == null) {
                        synchronized (ClientInfo.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ClientInfo clientInfo = new ClientInfo();
            DEFAULT_INSTANCE = clientInfo;
            GeneratedMessageLite.registerDefaultInstance(ClientInfo.class, clientInfo);
        }

        public static ClientInfo getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ClientInfo> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Publication extends GeneratedMessageLite<Publication, Builder> implements PublicationOrBuilder {
        public static final int DATA_FIELD_NUMBER = 4;
        private static final Publication DEFAULT_INSTANCE;
        public static final int INFO_FIELD_NUMBER = 5;
        public static final int OFFSET_FIELD_NUMBER = 6;
        private static volatile Parser<Publication> PARSER;
        private ByteString data_ = ByteString.EMPTY;
        private ClientInfo info_;
        private long offset_;

        private Publication() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
        public boolean hasInfo() {
            return this.info_ != null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
        public ClientInfo getInfo() {
            ClientInfo clientInfo = this.info_;
            return clientInfo == null ? ClientInfo.getDefaultInstance() : clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            this.info_ = clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            ClientInfo clientInfo2 = this.info_;
            if (clientInfo2 != null && clientInfo2 != ClientInfo.getDefaultInstance()) {
                this.info_ = ClientInfo.newBuilder(this.info_).mergeFrom((ClientInfo.Builder) clientInfo).buildPartial();
            } else {
                this.info_ = clientInfo;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfo() {
            this.info_ = null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        public static Publication parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Publication parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Publication parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Publication parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Publication parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Publication parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Publication parseFrom(InputStream inputStream) throws IOException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Publication parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Publication parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Publication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Publication parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Publication) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Publication parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Publication parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Publication) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Publication publication) {
            return DEFAULT_INSTANCE.createBuilder(publication);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Publication, Builder> implements PublicationOrBuilder {
            private Builder() {
                super(Publication.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
            public ByteString getData() {
                return ((Publication) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((Publication) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((Publication) this.instance).clearData();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
            public boolean hasInfo() {
                return ((Publication) this.instance).hasInfo();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
            public ClientInfo getInfo() {
                return ((Publication) this.instance).getInfo();
            }

            public Builder setInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Publication) this.instance).setInfo(clientInfo);
                return this;
            }

            public Builder setInfo(ClientInfo.Builder builder) {
                copyOnWrite();
                ((Publication) this.instance).setInfo(builder.build());
                return this;
            }

            public Builder mergeInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Publication) this.instance).mergeInfo(clientInfo);
                return this;
            }

            public Builder clearInfo() {
                copyOnWrite();
                ((Publication) this.instance).clearInfo();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublicationOrBuilder
            public long getOffset() {
                return ((Publication) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((Publication) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((Publication) this.instance).clearOffset();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Publication();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0004\u0006\u0003\u0000\u0000\u0000\u0004\n\u0005\t\u0006\u0003", new Object[]{"data_", "info_", "offset_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Publication> parser = PARSER;
                    if (parser == null) {
                        synchronized (Publication.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Publication publication = new Publication();
            DEFAULT_INSTANCE = publication;
            GeneratedMessageLite.registerDefaultInstance(Publication.class, publication);
        }

        public static Publication getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Publication> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Join extends GeneratedMessageLite<Join, Builder> implements JoinOrBuilder {
        private static final Join DEFAULT_INSTANCE;
        public static final int INFO_FIELD_NUMBER = 1;
        private static volatile Parser<Join> PARSER;
        private ClientInfo info_;

        private Join() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.JoinOrBuilder
        public boolean hasInfo() {
            return this.info_ != null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.JoinOrBuilder
        public ClientInfo getInfo() {
            ClientInfo clientInfo = this.info_;
            return clientInfo == null ? ClientInfo.getDefaultInstance() : clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            this.info_ = clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            ClientInfo clientInfo2 = this.info_;
            if (clientInfo2 != null && clientInfo2 != ClientInfo.getDefaultInstance()) {
                this.info_ = ClientInfo.newBuilder(this.info_).mergeFrom((ClientInfo.Builder) clientInfo).buildPartial();
            } else {
                this.info_ = clientInfo;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfo() {
            this.info_ = null;
        }

        public static Join parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Join parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Join parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Join parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Join parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Join parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Join parseFrom(InputStream inputStream) throws IOException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Join parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Join parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Join) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Join parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Join) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Join parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Join parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Join) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Join join) {
            return DEFAULT_INSTANCE.createBuilder(join);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Join, Builder> implements JoinOrBuilder {
            private Builder() {
                super(Join.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.JoinOrBuilder
            public boolean hasInfo() {
                return ((Join) this.instance).hasInfo();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.JoinOrBuilder
            public ClientInfo getInfo() {
                return ((Join) this.instance).getInfo();
            }

            public Builder setInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Join) this.instance).setInfo(clientInfo);
                return this;
            }

            public Builder setInfo(ClientInfo.Builder builder) {
                copyOnWrite();
                ((Join) this.instance).setInfo(builder.build());
                return this;
            }

            public Builder mergeInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Join) this.instance).mergeInfo(clientInfo);
                return this;
            }

            public Builder clearInfo() {
                copyOnWrite();
                ((Join) this.instance).clearInfo();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Join();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"info_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Join> parser = PARSER;
                    if (parser == null) {
                        synchronized (Join.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Join join = new Join();
            DEFAULT_INSTANCE = join;
            GeneratedMessageLite.registerDefaultInstance(Join.class, join);
        }

        public static Join getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Join> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Leave extends GeneratedMessageLite<Leave, Builder> implements LeaveOrBuilder {
        private static final Leave DEFAULT_INSTANCE;
        public static final int INFO_FIELD_NUMBER = 1;
        private static volatile Parser<Leave> PARSER;
        private ClientInfo info_;

        private Leave() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.LeaveOrBuilder
        public boolean hasInfo() {
            return this.info_ != null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.LeaveOrBuilder
        public ClientInfo getInfo() {
            ClientInfo clientInfo = this.info_;
            return clientInfo == null ? ClientInfo.getDefaultInstance() : clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            this.info_ = clientInfo;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeInfo(ClientInfo clientInfo) {
            clientInfo.getClass();
            ClientInfo clientInfo2 = this.info_;
            if (clientInfo2 != null && clientInfo2 != ClientInfo.getDefaultInstance()) {
                this.info_ = ClientInfo.newBuilder(this.info_).mergeFrom((ClientInfo.Builder) clientInfo).buildPartial();
            } else {
                this.info_ = clientInfo;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearInfo() {
            this.info_ = null;
        }

        public static Leave parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Leave parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Leave parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Leave parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Leave parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Leave parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Leave parseFrom(InputStream inputStream) throws IOException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Leave parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Leave parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Leave) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Leave parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Leave) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Leave parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Leave parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Leave) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Leave leave) {
            return DEFAULT_INSTANCE.createBuilder(leave);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Leave, Builder> implements LeaveOrBuilder {
            private Builder() {
                super(Leave.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.LeaveOrBuilder
            public boolean hasInfo() {
                return ((Leave) this.instance).hasInfo();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.LeaveOrBuilder
            public ClientInfo getInfo() {
                return ((Leave) this.instance).getInfo();
            }

            public Builder setInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Leave) this.instance).setInfo(clientInfo);
                return this;
            }

            public Builder setInfo(ClientInfo.Builder builder) {
                copyOnWrite();
                ((Leave) this.instance).setInfo(builder.build());
                return this;
            }

            public Builder mergeInfo(ClientInfo clientInfo) {
                copyOnWrite();
                ((Leave) this.instance).mergeInfo(clientInfo);
                return this;
            }

            public Builder clearInfo() {
                copyOnWrite();
                ((Leave) this.instance).clearInfo();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Leave();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"info_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Leave> parser = PARSER;
                    if (parser == null) {
                        synchronized (Leave.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Leave leave = new Leave();
            DEFAULT_INSTANCE = leave;
            GeneratedMessageLite.registerDefaultInstance(Leave.class, leave);
        }

        public static Leave getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Leave> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Unsubscribe extends GeneratedMessageLite<Unsubscribe, Builder> implements UnsubscribeOrBuilder {
        private static final Unsubscribe DEFAULT_INSTANCE;
        private static volatile Parser<Unsubscribe> PARSER;

        private Unsubscribe() {
        }

        public static Unsubscribe parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Unsubscribe parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Unsubscribe parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Unsubscribe parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Unsubscribe parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Unsubscribe parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Unsubscribe parseFrom(InputStream inputStream) throws IOException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Unsubscribe parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Unsubscribe parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Unsubscribe) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Unsubscribe parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Unsubscribe) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Unsubscribe parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Unsubscribe parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Unsubscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Unsubscribe unsubscribe) {
            return DEFAULT_INSTANCE.createBuilder(unsubscribe);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Unsubscribe, Builder> implements UnsubscribeOrBuilder {
            private Builder() {
                super(Unsubscribe.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Unsubscribe();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Unsubscribe> parser = PARSER;
                    if (parser == null) {
                        synchronized (Unsubscribe.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Unsubscribe unsubscribe = new Unsubscribe();
            DEFAULT_INSTANCE = unsubscribe;
            GeneratedMessageLite.registerDefaultInstance(Unsubscribe.class, unsubscribe);
        }

        public static Unsubscribe getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Unsubscribe> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Subscribe extends GeneratedMessageLite<Subscribe, Builder> implements SubscribeOrBuilder {
        public static final int DATA_FIELD_NUMBER = 7;
        private static final Subscribe DEFAULT_INSTANCE;
        public static final int EPOCH_FIELD_NUMBER = 4;
        public static final int OFFSET_FIELD_NUMBER = 5;
        private static volatile Parser<Subscribe> PARSER = null;
        public static final int POSITIONED_FIELD_NUMBER = 6;
        public static final int RECOVERABLE_FIELD_NUMBER = 1;
        private long offset_;
        private boolean positioned_;
        private boolean recoverable_;
        private String epoch_ = "";
        private ByteString data_ = ByteString.EMPTY;

        private Subscribe() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public boolean getRecoverable() {
            return this.recoverable_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecoverable(boolean z) {
            this.recoverable_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRecoverable() {
            this.recoverable_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public String getEpoch() {
            return this.epoch_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public ByteString getEpochBytes() {
            return ByteString.copyFromUtf8(this.epoch_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpoch(String str) {
            str.getClass();
            this.epoch_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEpoch() {
            this.epoch_ = getDefaultInstance().getEpoch();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpochBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.epoch_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public boolean getPositioned() {
            return this.positioned_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositioned(boolean z) {
            this.positioned_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositioned() {
            this.positioned_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static Subscribe parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Subscribe parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Subscribe parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Subscribe parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Subscribe parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Subscribe parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Subscribe parseFrom(InputStream inputStream) throws IOException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Subscribe parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Subscribe parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Subscribe) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Subscribe parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Subscribe) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Subscribe parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Subscribe parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Subscribe) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Subscribe subscribe) {
            return DEFAULT_INSTANCE.createBuilder(subscribe);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Subscribe, Builder> implements SubscribeOrBuilder {
            private Builder() {
                super(Subscribe.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public boolean getRecoverable() {
                return ((Subscribe) this.instance).getRecoverable();
            }

            public Builder setRecoverable(boolean z) {
                copyOnWrite();
                ((Subscribe) this.instance).setRecoverable(z);
                return this;
            }

            public Builder clearRecoverable() {
                copyOnWrite();
                ((Subscribe) this.instance).clearRecoverable();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public String getEpoch() {
                return ((Subscribe) this.instance).getEpoch();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public ByteString getEpochBytes() {
                return ((Subscribe) this.instance).getEpochBytes();
            }

            public Builder setEpoch(String str) {
                copyOnWrite();
                ((Subscribe) this.instance).setEpoch(str);
                return this;
            }

            public Builder clearEpoch() {
                copyOnWrite();
                ((Subscribe) this.instance).clearEpoch();
                return this;
            }

            public Builder setEpochBytes(ByteString byteString) {
                copyOnWrite();
                ((Subscribe) this.instance).setEpochBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public long getOffset() {
                return ((Subscribe) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((Subscribe) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((Subscribe) this.instance).clearOffset();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public boolean getPositioned() {
                return ((Subscribe) this.instance).getPositioned();
            }

            public Builder setPositioned(boolean z) {
                copyOnWrite();
                ((Subscribe) this.instance).setPositioned(z);
                return this;
            }

            public Builder clearPositioned() {
                copyOnWrite();
                ((Subscribe) this.instance).clearPositioned();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeOrBuilder
            public ByteString getData() {
                return ((Subscribe) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((Subscribe) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((Subscribe) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Subscribe();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0007\u0005\u0000\u0000\u0000\u0001\u0007\u0004Ȉ\u0005\u0003\u0006\u0007\u0007\n", new Object[]{"recoverable_", "epoch_", "offset_", "positioned_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Subscribe> parser = PARSER;
                    if (parser == null) {
                        synchronized (Subscribe.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Subscribe subscribe = new Subscribe();
            DEFAULT_INSTANCE = subscribe;
            GeneratedMessageLite.registerDefaultInstance(Subscribe.class, subscribe);
        }

        public static Subscribe getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Subscribe> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Message extends GeneratedMessageLite<Message, Builder> implements MessageOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final Message DEFAULT_INSTANCE;
        private static volatile Parser<Message> PARSER;
        private ByteString data_ = ByteString.EMPTY;

        private Message() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.MessageOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static Message parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Message parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Message parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Message parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Message parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Message parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Message parseFrom(InputStream inputStream) throws IOException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Message parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Message parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Message) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Message parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Message) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Message parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Message parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Message) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Message message) {
            return DEFAULT_INSTANCE.createBuilder(message);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Message, Builder> implements MessageOrBuilder {
            private Builder() {
                super(Message.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.MessageOrBuilder
            public ByteString getData() {
                return ((Message) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((Message) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((Message) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Message();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Message> parser = PARSER;
                    if (parser == null) {
                        synchronized (Message.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Message message = new Message();
            DEFAULT_INSTANCE = message;
            GeneratedMessageLite.registerDefaultInstance(Message.class, message);
        }

        public static Message getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Message> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Connect extends GeneratedMessageLite<Connect, Builder> implements ConnectOrBuilder {
        public static final int CLIENT_FIELD_NUMBER = 1;
        public static final int DATA_FIELD_NUMBER = 3;
        private static final Connect DEFAULT_INSTANCE;
        public static final int EXPIRES_FIELD_NUMBER = 5;
        private static volatile Parser<Connect> PARSER = null;
        public static final int SUBS_FIELD_NUMBER = 4;
        public static final int TTL_FIELD_NUMBER = 6;
        public static final int VERSION_FIELD_NUMBER = 2;
        private boolean expires_;
        private int ttl_;
        private MapFieldLite<String, SubscribeResult> subs_ = MapFieldLite.emptyMapField();
        private String client_ = "";
        private String version_ = "";
        private ByteString data_ = ByteString.EMPTY;

        private Connect() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public String getClient() {
            return this.client_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public ByteString getClientBytes() {
            return ByteString.copyFromUtf8(this.client_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClient(String str) {
            str.getClass();
            this.client_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClient() {
            this.client_ = getDefaultInstance().getClient();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.client_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public String getVersion() {
            return this.version_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public ByteString getVersionBytes() {
            return ByteString.copyFromUtf8(this.version_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(String str) {
            str.getClass();
            this.version_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = getDefaultInstance().getVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.version_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        /* loaded from: classes6.dex */
        private static final class SubsDefaultEntryHolder {
            static final MapEntryLite<String, SubscribeResult> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, SubscribeResult.getDefaultInstance());

            private SubsDefaultEntryHolder() {
            }
        }

        private MapFieldLite<String, SubscribeResult> internalGetSubs() {
            return this.subs_;
        }

        private MapFieldLite<String, SubscribeResult> internalGetMutableSubs() {
            if (!this.subs_.isMutable()) {
                this.subs_ = this.subs_.mutableCopy();
            }
            return this.subs_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public int getSubsCount() {
            return internalGetSubs().size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public boolean containsSubs(String str) {
            str.getClass();
            return internalGetSubs().containsKey(str);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        @Deprecated
        public Map<String, SubscribeResult> getSubs() {
            return getSubsMap();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public Map<String, SubscribeResult> getSubsMap() {
            return Collections.unmodifiableMap(internalGetSubs());
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult) {
            str.getClass();
            MapFieldLite<String, SubscribeResult> internalGetSubs = internalGetSubs();
            return internalGetSubs.containsKey(str) ? internalGetSubs.get(str) : subscribeResult;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public SubscribeResult getSubsOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, SubscribeResult> internalGetSubs = internalGetSubs();
            if (!internalGetSubs.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return internalGetSubs.get(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, SubscribeResult> getMutableSubsMap() {
            return internalGetMutableSubs();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        public static Connect parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Connect parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Connect parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Connect parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Connect parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Connect parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Connect parseFrom(InputStream inputStream) throws IOException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Connect parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Connect parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Connect) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Connect parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connect) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Connect parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Connect parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Connect connect) {
            return DEFAULT_INSTANCE.createBuilder(connect);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Connect, Builder> implements ConnectOrBuilder {
            private Builder() {
                super(Connect.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public String getClient() {
                return ((Connect) this.instance).getClient();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public ByteString getClientBytes() {
                return ((Connect) this.instance).getClientBytes();
            }

            public Builder setClient(String str) {
                copyOnWrite();
                ((Connect) this.instance).setClient(str);
                return this;
            }

            public Builder clearClient() {
                copyOnWrite();
                ((Connect) this.instance).clearClient();
                return this;
            }

            public Builder setClientBytes(ByteString byteString) {
                copyOnWrite();
                ((Connect) this.instance).setClientBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public String getVersion() {
                return ((Connect) this.instance).getVersion();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public ByteString getVersionBytes() {
                return ((Connect) this.instance).getVersionBytes();
            }

            public Builder setVersion(String str) {
                copyOnWrite();
                ((Connect) this.instance).setVersion(str);
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((Connect) this.instance).clearVersion();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((Connect) this.instance).setVersionBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public ByteString getData() {
                return ((Connect) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((Connect) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((Connect) this.instance).clearData();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public int getSubsCount() {
                return ((Connect) this.instance).getSubsMap().size();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public boolean containsSubs(String str) {
                str.getClass();
                return ((Connect) this.instance).getSubsMap().containsKey(str);
            }

            public Builder clearSubs() {
                copyOnWrite();
                ((Connect) this.instance).getMutableSubsMap().clear();
                return this;
            }

            public Builder removeSubs(String str) {
                str.getClass();
                copyOnWrite();
                ((Connect) this.instance).getMutableSubsMap().remove(str);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            @Deprecated
            public Map<String, SubscribeResult> getSubs() {
                return getSubsMap();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public Map<String, SubscribeResult> getSubsMap() {
                return Collections.unmodifiableMap(((Connect) this.instance).getSubsMap());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult) {
                str.getClass();
                Map<String, SubscribeResult> subsMap = ((Connect) this.instance).getSubsMap();
                return subsMap.containsKey(str) ? subsMap.get(str) : subscribeResult;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public SubscribeResult getSubsOrThrow(String str) {
                str.getClass();
                Map<String, SubscribeResult> subsMap = ((Connect) this.instance).getSubsMap();
                if (!subsMap.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return subsMap.get(str);
            }

            public Builder putSubs(String str, SubscribeResult subscribeResult) {
                str.getClass();
                subscribeResult.getClass();
                copyOnWrite();
                ((Connect) this.instance).getMutableSubsMap().put(str, subscribeResult);
                return this;
            }

            public Builder putAllSubs(Map<String, SubscribeResult> map) {
                copyOnWrite();
                ((Connect) this.instance).getMutableSubsMap().putAll(map);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public boolean getExpires() {
                return ((Connect) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((Connect) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((Connect) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectOrBuilder
            public int getTtl() {
                return ((Connect) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((Connect) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((Connect) this.instance).clearTtl();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Connect();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\n\u00042\u0005\u0007\u0006\u000b", new Object[]{"client_", "version_", "data_", "subs_", SubsDefaultEntryHolder.defaultEntry, "expires_", "ttl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Connect> parser = PARSER;
                    if (parser == null) {
                        synchronized (Connect.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Connect connect = new Connect();
            DEFAULT_INSTANCE = connect;
            GeneratedMessageLite.registerDefaultInstance(Connect.class, connect);
        }

        public static Connect getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Connect> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Disconnect extends GeneratedMessageLite<Disconnect, Builder> implements DisconnectOrBuilder {
        public static final int CODE_FIELD_NUMBER = 1;
        private static final Disconnect DEFAULT_INSTANCE;
        private static volatile Parser<Disconnect> PARSER = null;
        public static final int REASON_FIELD_NUMBER = 2;
        public static final int RECONNECT_FIELD_NUMBER = 3;
        private int code_;
        private String reason_ = "";
        private boolean reconnect_;

        private Disconnect() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
        public int getCode() {
            return this.code_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCode(int i) {
            this.code_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCode() {
            this.code_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
        public String getReason() {
            return this.reason_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
        public ByteString getReasonBytes() {
            return ByteString.copyFromUtf8(this.reason_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReason(String str) {
            str.getClass();
            this.reason_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReason() {
            this.reason_ = getDefaultInstance().getReason();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReasonBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.reason_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
        public boolean getReconnect() {
            return this.reconnect_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReconnect(boolean z) {
            this.reconnect_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReconnect() {
            this.reconnect_ = false;
        }

        public static Disconnect parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Disconnect parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Disconnect parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Disconnect parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Disconnect parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Disconnect parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Disconnect parseFrom(InputStream inputStream) throws IOException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Disconnect parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Disconnect parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Disconnect) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Disconnect parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Disconnect) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Disconnect parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Disconnect parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Disconnect) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Disconnect disconnect) {
            return DEFAULT_INSTANCE.createBuilder(disconnect);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Disconnect, Builder> implements DisconnectOrBuilder {
            private Builder() {
                super(Disconnect.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
            public int getCode() {
                return ((Disconnect) this.instance).getCode();
            }

            public Builder setCode(int i) {
                copyOnWrite();
                ((Disconnect) this.instance).setCode(i);
                return this;
            }

            public Builder clearCode() {
                copyOnWrite();
                ((Disconnect) this.instance).clearCode();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
            public String getReason() {
                return ((Disconnect) this.instance).getReason();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
            public ByteString getReasonBytes() {
                return ((Disconnect) this.instance).getReasonBytes();
            }

            public Builder setReason(String str) {
                copyOnWrite();
                ((Disconnect) this.instance).setReason(str);
                return this;
            }

            public Builder clearReason() {
                copyOnWrite();
                ((Disconnect) this.instance).clearReason();
                return this;
            }

            public Builder setReasonBytes(ByteString byteString) {
                copyOnWrite();
                ((Disconnect) this.instance).setReasonBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.DisconnectOrBuilder
            public boolean getReconnect() {
                return ((Disconnect) this.instance).getReconnect();
            }

            public Builder setReconnect(boolean z) {
                copyOnWrite();
                ((Disconnect) this.instance).setReconnect(z);
                return this;
            }

            public Builder clearReconnect() {
                copyOnWrite();
                ((Disconnect) this.instance).clearReconnect();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Disconnect();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002Ȉ\u0003\u0007", new Object[]{"code_", "reason_", "reconnect_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Disconnect> parser = PARSER;
                    if (parser == null) {
                        synchronized (Disconnect.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Disconnect disconnect = new Disconnect();
            DEFAULT_INSTANCE = disconnect;
            GeneratedMessageLite.registerDefaultInstance(Disconnect.class, disconnect);
        }

        public static Disconnect getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Disconnect> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class Refresh extends GeneratedMessageLite<Refresh, Builder> implements RefreshOrBuilder {
        private static final Refresh DEFAULT_INSTANCE;
        public static final int EXPIRES_FIELD_NUMBER = 1;
        private static volatile Parser<Refresh> PARSER = null;
        public static final int TTL_FIELD_NUMBER = 2;
        private boolean expires_;
        private int ttl_;

        private Refresh() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        public static Refresh parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Refresh parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static Refresh parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static Refresh parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static Refresh parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static Refresh parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static Refresh parseFrom(InputStream inputStream) throws IOException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Refresh parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Refresh parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Refresh) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static Refresh parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Refresh) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static Refresh parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static Refresh parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Refresh) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Refresh refresh) {
            return DEFAULT_INSTANCE.createBuilder(refresh);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<Refresh, Builder> implements RefreshOrBuilder {
            private Builder() {
                super(Refresh.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshOrBuilder
            public boolean getExpires() {
                return ((Refresh) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((Refresh) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((Refresh) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshOrBuilder
            public int getTtl() {
                return ((Refresh) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((Refresh) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((Refresh) this.instance).clearTtl();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new Refresh();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u000b", new Object[]{"expires_", "ttl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<Refresh> parser = PARSER;
                    if (parser == null) {
                        synchronized (Refresh.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            Refresh refresh = new Refresh();
            DEFAULT_INSTANCE = refresh;
            GeneratedMessageLite.registerDefaultInstance(Refresh.class, refresh);
        }

        public static Refresh getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Refresh> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class ConnectRequest extends GeneratedMessageLite<ConnectRequest, Builder> implements ConnectRequestOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        private static final ConnectRequest DEFAULT_INSTANCE;
        public static final int NAME_FIELD_NUMBER = 4;
        private static volatile Parser<ConnectRequest> PARSER = null;
        public static final int SUBS_FIELD_NUMBER = 3;
        public static final int TOKEN_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 5;
        private MapFieldLite<String, SubscribeRequest> subs_ = MapFieldLite.emptyMapField();
        private String token_ = "";
        private ByteString data_ = ByteString.EMPTY;
        private String name_ = "";
        private String version_ = "";

        private ConnectRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public String getToken() {
            return this.token_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public ByteString getTokenBytes() {
            return ByteString.copyFromUtf8(this.token_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToken(String str) {
            str.getClass();
            this.token_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearToken() {
            this.token_ = getDefaultInstance().getToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.token_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        /* loaded from: classes6.dex */
        private static final class SubsDefaultEntryHolder {
            static final MapEntryLite<String, SubscribeRequest> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, SubscribeRequest.getDefaultInstance());

            private SubsDefaultEntryHolder() {
            }
        }

        private MapFieldLite<String, SubscribeRequest> internalGetSubs() {
            return this.subs_;
        }

        private MapFieldLite<String, SubscribeRequest> internalGetMutableSubs() {
            if (!this.subs_.isMutable()) {
                this.subs_ = this.subs_.mutableCopy();
            }
            return this.subs_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public int getSubsCount() {
            return internalGetSubs().size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public boolean containsSubs(String str) {
            str.getClass();
            return internalGetSubs().containsKey(str);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        @Deprecated
        public Map<String, SubscribeRequest> getSubs() {
            return getSubsMap();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public Map<String, SubscribeRequest> getSubsMap() {
            return Collections.unmodifiableMap(internalGetSubs());
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public SubscribeRequest getSubsOrDefault(String str, SubscribeRequest subscribeRequest) {
            str.getClass();
            MapFieldLite<String, SubscribeRequest> internalGetSubs = internalGetSubs();
            return internalGetSubs.containsKey(str) ? internalGetSubs.get(str) : subscribeRequest;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public SubscribeRequest getSubsOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, SubscribeRequest> internalGetSubs = internalGetSubs();
            if (!internalGetSubs.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return internalGetSubs.get(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, SubscribeRequest> getMutableSubsMap() {
            return internalGetMutableSubs();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public String getName() {
            return this.name_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public ByteString getNameBytes() {
            return ByteString.copyFromUtf8(this.name_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setName(String str) {
            str.getClass();
            this.name_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearName() {
            this.name_ = getDefaultInstance().getName();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNameBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.name_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public String getVersion() {
            return this.version_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
        public ByteString getVersionBytes() {
            return ByteString.copyFromUtf8(this.version_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(String str) {
            str.getClass();
            this.version_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = getDefaultInstance().getVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.version_ = byteString.toStringUtf8();
        }

        public static ConnectRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ConnectRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ConnectRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ConnectRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ConnectRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ConnectRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ConnectRequest parseFrom(InputStream inputStream) throws IOException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConnectRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ConnectRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ConnectRequest connectRequest) {
            return DEFAULT_INSTANCE.createBuilder(connectRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ConnectRequest, Builder> implements ConnectRequestOrBuilder {
            private Builder() {
                super(ConnectRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public String getToken() {
                return ((ConnectRequest) this.instance).getToken();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public ByteString getTokenBytes() {
                return ((ConnectRequest) this.instance).getTokenBytes();
            }

            public Builder setToken(String str) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setToken(str);
                return this;
            }

            public Builder clearToken() {
                copyOnWrite();
                ((ConnectRequest) this.instance).clearToken();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setTokenBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public ByteString getData() {
                return ((ConnectRequest) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((ConnectRequest) this.instance).clearData();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public int getSubsCount() {
                return ((ConnectRequest) this.instance).getSubsMap().size();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public boolean containsSubs(String str) {
                str.getClass();
                return ((ConnectRequest) this.instance).getSubsMap().containsKey(str);
            }

            public Builder clearSubs() {
                copyOnWrite();
                ((ConnectRequest) this.instance).getMutableSubsMap().clear();
                return this;
            }

            public Builder removeSubs(String str) {
                str.getClass();
                copyOnWrite();
                ((ConnectRequest) this.instance).getMutableSubsMap().remove(str);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            @Deprecated
            public Map<String, SubscribeRequest> getSubs() {
                return getSubsMap();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public Map<String, SubscribeRequest> getSubsMap() {
                return Collections.unmodifiableMap(((ConnectRequest) this.instance).getSubsMap());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public SubscribeRequest getSubsOrDefault(String str, SubscribeRequest subscribeRequest) {
                str.getClass();
                Map<String, SubscribeRequest> subsMap = ((ConnectRequest) this.instance).getSubsMap();
                return subsMap.containsKey(str) ? subsMap.get(str) : subscribeRequest;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public SubscribeRequest getSubsOrThrow(String str) {
                str.getClass();
                Map<String, SubscribeRequest> subsMap = ((ConnectRequest) this.instance).getSubsMap();
                if (!subsMap.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return subsMap.get(str);
            }

            public Builder putSubs(String str, SubscribeRequest subscribeRequest) {
                str.getClass();
                subscribeRequest.getClass();
                copyOnWrite();
                ((ConnectRequest) this.instance).getMutableSubsMap().put(str, subscribeRequest);
                return this;
            }

            public Builder putAllSubs(Map<String, SubscribeRequest> map) {
                copyOnWrite();
                ((ConnectRequest) this.instance).getMutableSubsMap().putAll(map);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public String getName() {
                return ((ConnectRequest) this.instance).getName();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public ByteString getNameBytes() {
                return ((ConnectRequest) this.instance).getNameBytes();
            }

            public Builder setName(String str) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setName(str);
                return this;
            }

            public Builder clearName() {
                copyOnWrite();
                ((ConnectRequest) this.instance).clearName();
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setNameBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public String getVersion() {
                return ((ConnectRequest) this.instance).getVersion();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectRequestOrBuilder
            public ByteString getVersionBytes() {
                return ((ConnectRequest) this.instance).getVersionBytes();
            }

            public Builder setVersion(String str) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setVersion(str);
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((ConnectRequest) this.instance).clearVersion();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((ConnectRequest) this.instance).setVersionBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ConnectRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0000\u0000\u0001Ȉ\u0002\n\u00032\u0004Ȉ\u0005Ȉ", new Object[]{"token_", "data_", "subs_", SubsDefaultEntryHolder.defaultEntry, "name_", "version_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ConnectRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (ConnectRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ConnectRequest connectRequest = new ConnectRequest();
            DEFAULT_INSTANCE = connectRequest;
            GeneratedMessageLite.registerDefaultInstance(ConnectRequest.class, connectRequest);
        }

        public static ConnectRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ConnectRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class ConnectResult extends GeneratedMessageLite<ConnectResult, Builder> implements ConnectResultOrBuilder {
        public static final int CLIENT_FIELD_NUMBER = 1;
        public static final int DATA_FIELD_NUMBER = 5;
        private static final ConnectResult DEFAULT_INSTANCE;
        public static final int EXPIRES_FIELD_NUMBER = 3;
        private static volatile Parser<ConnectResult> PARSER = null;
        public static final int SUBS_FIELD_NUMBER = 6;
        public static final int TTL_FIELD_NUMBER = 4;
        public static final int VERSION_FIELD_NUMBER = 2;
        private boolean expires_;
        private int ttl_;
        private MapFieldLite<String, SubscribeResult> subs_ = MapFieldLite.emptyMapField();
        private String client_ = "";
        private String version_ = "";
        private ByteString data_ = ByteString.EMPTY;

        private ConnectResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public String getClient() {
            return this.client_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public ByteString getClientBytes() {
            return ByteString.copyFromUtf8(this.client_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClient(String str) {
            str.getClass();
            this.client_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClient() {
            this.client_ = getDefaultInstance().getClient();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.client_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public String getVersion() {
            return this.version_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public ByteString getVersionBytes() {
            return ByteString.copyFromUtf8(this.version_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(String str) {
            str.getClass();
            this.version_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = getDefaultInstance().getVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.version_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        /* loaded from: classes6.dex */
        private static final class SubsDefaultEntryHolder {
            static final MapEntryLite<String, SubscribeResult> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, SubscribeResult.getDefaultInstance());

            private SubsDefaultEntryHolder() {
            }
        }

        private MapFieldLite<String, SubscribeResult> internalGetSubs() {
            return this.subs_;
        }

        private MapFieldLite<String, SubscribeResult> internalGetMutableSubs() {
            if (!this.subs_.isMutable()) {
                this.subs_ = this.subs_.mutableCopy();
            }
            return this.subs_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public int getSubsCount() {
            return internalGetSubs().size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public boolean containsSubs(String str) {
            str.getClass();
            return internalGetSubs().containsKey(str);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        @Deprecated
        public Map<String, SubscribeResult> getSubs() {
            return getSubsMap();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public Map<String, SubscribeResult> getSubsMap() {
            return Collections.unmodifiableMap(internalGetSubs());
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult) {
            str.getClass();
            MapFieldLite<String, SubscribeResult> internalGetSubs = internalGetSubs();
            return internalGetSubs.containsKey(str) ? internalGetSubs.get(str) : subscribeResult;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
        public SubscribeResult getSubsOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, SubscribeResult> internalGetSubs = internalGetSubs();
            if (!internalGetSubs.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return internalGetSubs.get(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, SubscribeResult> getMutableSubsMap() {
            return internalGetMutableSubs();
        }

        public static ConnectResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static ConnectResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static ConnectResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static ConnectResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static ConnectResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static ConnectResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static ConnectResult parseFrom(InputStream inputStream) throws IOException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ConnectResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static ConnectResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static ConnectResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static ConnectResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ConnectResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(ConnectResult connectResult) {
            return DEFAULT_INSTANCE.createBuilder(connectResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<ConnectResult, Builder> implements ConnectResultOrBuilder {
            private Builder() {
                super(ConnectResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public String getClient() {
                return ((ConnectResult) this.instance).getClient();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public ByteString getClientBytes() {
                return ((ConnectResult) this.instance).getClientBytes();
            }

            public Builder setClient(String str) {
                copyOnWrite();
                ((ConnectResult) this.instance).setClient(str);
                return this;
            }

            public Builder clearClient() {
                copyOnWrite();
                ((ConnectResult) this.instance).clearClient();
                return this;
            }

            public Builder setClientBytes(ByteString byteString) {
                copyOnWrite();
                ((ConnectResult) this.instance).setClientBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public String getVersion() {
                return ((ConnectResult) this.instance).getVersion();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public ByteString getVersionBytes() {
                return ((ConnectResult) this.instance).getVersionBytes();
            }

            public Builder setVersion(String str) {
                copyOnWrite();
                ((ConnectResult) this.instance).setVersion(str);
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((ConnectResult) this.instance).clearVersion();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((ConnectResult) this.instance).setVersionBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public boolean getExpires() {
                return ((ConnectResult) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((ConnectResult) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((ConnectResult) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public int getTtl() {
                return ((ConnectResult) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((ConnectResult) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((ConnectResult) this.instance).clearTtl();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public ByteString getData() {
                return ((ConnectResult) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((ConnectResult) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((ConnectResult) this.instance).clearData();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public int getSubsCount() {
                return ((ConnectResult) this.instance).getSubsMap().size();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public boolean containsSubs(String str) {
                str.getClass();
                return ((ConnectResult) this.instance).getSubsMap().containsKey(str);
            }

            public Builder clearSubs() {
                copyOnWrite();
                ((ConnectResult) this.instance).getMutableSubsMap().clear();
                return this;
            }

            public Builder removeSubs(String str) {
                str.getClass();
                copyOnWrite();
                ((ConnectResult) this.instance).getMutableSubsMap().remove(str);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            @Deprecated
            public Map<String, SubscribeResult> getSubs() {
                return getSubsMap();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public Map<String, SubscribeResult> getSubsMap() {
                return Collections.unmodifiableMap(((ConnectResult) this.instance).getSubsMap());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public SubscribeResult getSubsOrDefault(String str, SubscribeResult subscribeResult) {
                str.getClass();
                Map<String, SubscribeResult> subsMap = ((ConnectResult) this.instance).getSubsMap();
                return subsMap.containsKey(str) ? subsMap.get(str) : subscribeResult;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.ConnectResultOrBuilder
            public SubscribeResult getSubsOrThrow(String str) {
                str.getClass();
                Map<String, SubscribeResult> subsMap = ((ConnectResult) this.instance).getSubsMap();
                if (!subsMap.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return subsMap.get(str);
            }

            public Builder putSubs(String str, SubscribeResult subscribeResult) {
                str.getClass();
                subscribeResult.getClass();
                copyOnWrite();
                ((ConnectResult) this.instance).getMutableSubsMap().put(str, subscribeResult);
                return this;
            }

            public Builder putAllSubs(Map<String, SubscribeResult> map) {
                copyOnWrite();
                ((ConnectResult) this.instance).getMutableSubsMap().putAll(map);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new ConnectResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004\u000b\u0005\n\u00062", new Object[]{"client_", "version_", "expires_", "ttl_", "data_", "subs_", SubsDefaultEntryHolder.defaultEntry});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<ConnectResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (ConnectResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            ConnectResult connectResult = new ConnectResult();
            DEFAULT_INSTANCE = connectResult;
            GeneratedMessageLite.registerDefaultInstance(ConnectResult.class, connectResult);
        }

        public static ConnectResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ConnectResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class RefreshRequest extends GeneratedMessageLite<RefreshRequest, Builder> implements RefreshRequestOrBuilder {
        private static final RefreshRequest DEFAULT_INSTANCE;
        private static volatile Parser<RefreshRequest> PARSER = null;
        public static final int TOKEN_FIELD_NUMBER = 1;
        private String token_ = "";

        private RefreshRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshRequestOrBuilder
        public String getToken() {
            return this.token_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshRequestOrBuilder
        public ByteString getTokenBytes() {
            return ByteString.copyFromUtf8(this.token_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToken(String str) {
            str.getClass();
            this.token_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearToken() {
            this.token_ = getDefaultInstance().getToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.token_ = byteString.toStringUtf8();
        }

        public static RefreshRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RefreshRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RefreshRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RefreshRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RefreshRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RefreshRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RefreshRequest parseFrom(InputStream inputStream) throws IOException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RefreshRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RefreshRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RefreshRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RefreshRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RefreshRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RefreshRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(RefreshRequest refreshRequest) {
            return DEFAULT_INSTANCE.createBuilder(refreshRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RefreshRequest, Builder> implements RefreshRequestOrBuilder {
            private Builder() {
                super(RefreshRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshRequestOrBuilder
            public String getToken() {
                return ((RefreshRequest) this.instance).getToken();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshRequestOrBuilder
            public ByteString getTokenBytes() {
                return ((RefreshRequest) this.instance).getTokenBytes();
            }

            public Builder setToken(String str) {
                copyOnWrite();
                ((RefreshRequest) this.instance).setToken(str);
                return this;
            }

            public Builder clearToken() {
                copyOnWrite();
                ((RefreshRequest) this.instance).clearToken();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                copyOnWrite();
                ((RefreshRequest) this.instance).setTokenBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new RefreshRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"token_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RefreshRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (RefreshRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            RefreshRequest refreshRequest = new RefreshRequest();
            DEFAULT_INSTANCE = refreshRequest;
            GeneratedMessageLite.registerDefaultInstance(RefreshRequest.class, refreshRequest);
        }

        public static RefreshRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RefreshRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class RefreshResult extends GeneratedMessageLite<RefreshResult, Builder> implements RefreshResultOrBuilder {
        public static final int CLIENT_FIELD_NUMBER = 1;
        private static final RefreshResult DEFAULT_INSTANCE;
        public static final int EXPIRES_FIELD_NUMBER = 3;
        private static volatile Parser<RefreshResult> PARSER = null;
        public static final int TTL_FIELD_NUMBER = 4;
        public static final int VERSION_FIELD_NUMBER = 2;
        private boolean expires_;
        private int ttl_;
        private String client_ = "";
        private String version_ = "";

        private RefreshResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public String getClient() {
            return this.client_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public ByteString getClientBytes() {
            return ByteString.copyFromUtf8(this.client_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClient(String str) {
            str.getClass();
            this.client_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearClient() {
            this.client_ = getDefaultInstance().getClient();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setClientBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.client_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public String getVersion() {
            return this.version_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public ByteString getVersionBytes() {
            return ByteString.copyFromUtf8(this.version_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersion(String str) {
            str.getClass();
            this.version_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearVersion() {
            this.version_ = getDefaultInstance().getVersion();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setVersionBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.version_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        public static RefreshResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RefreshResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RefreshResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RefreshResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RefreshResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RefreshResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RefreshResult parseFrom(InputStream inputStream) throws IOException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RefreshResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RefreshResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RefreshResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RefreshResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RefreshResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RefreshResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(RefreshResult refreshResult) {
            return DEFAULT_INSTANCE.createBuilder(refreshResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RefreshResult, Builder> implements RefreshResultOrBuilder {
            private Builder() {
                super(RefreshResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public String getClient() {
                return ((RefreshResult) this.instance).getClient();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public ByteString getClientBytes() {
                return ((RefreshResult) this.instance).getClientBytes();
            }

            public Builder setClient(String str) {
                copyOnWrite();
                ((RefreshResult) this.instance).setClient(str);
                return this;
            }

            public Builder clearClient() {
                copyOnWrite();
                ((RefreshResult) this.instance).clearClient();
                return this;
            }

            public Builder setClientBytes(ByteString byteString) {
                copyOnWrite();
                ((RefreshResult) this.instance).setClientBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public String getVersion() {
                return ((RefreshResult) this.instance).getVersion();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public ByteString getVersionBytes() {
                return ((RefreshResult) this.instance).getVersionBytes();
            }

            public Builder setVersion(String str) {
                copyOnWrite();
                ((RefreshResult) this.instance).setVersion(str);
                return this;
            }

            public Builder clearVersion() {
                copyOnWrite();
                ((RefreshResult) this.instance).clearVersion();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                copyOnWrite();
                ((RefreshResult) this.instance).setVersionBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public boolean getExpires() {
                return ((RefreshResult) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((RefreshResult) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((RefreshResult) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RefreshResultOrBuilder
            public int getTtl() {
                return ((RefreshResult) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((RefreshResult) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((RefreshResult) this.instance).clearTtl();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new RefreshResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004\u000b", new Object[]{"client_", "version_", "expires_", "ttl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RefreshResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (RefreshResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            RefreshResult refreshResult = new RefreshResult();
            DEFAULT_INSTANCE = refreshResult;
            GeneratedMessageLite.registerDefaultInstance(RefreshResult.class, refreshResult);
        }

        public static RefreshResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RefreshResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class SubscribeRequest extends GeneratedMessageLite<SubscribeRequest, Builder> implements SubscribeRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final SubscribeRequest DEFAULT_INSTANCE;
        public static final int EPOCH_FIELD_NUMBER = 6;
        public static final int OFFSET_FIELD_NUMBER = 7;
        private static volatile Parser<SubscribeRequest> PARSER = null;
        public static final int RECOVER_FIELD_NUMBER = 3;
        public static final int TOKEN_FIELD_NUMBER = 2;
        private long offset_;
        private boolean recover_;
        private String channel_ = "";
        private String token_ = "";
        private String epoch_ = "";

        private SubscribeRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public String getToken() {
            return this.token_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public ByteString getTokenBytes() {
            return ByteString.copyFromUtf8(this.token_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToken(String str) {
            str.getClass();
            this.token_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearToken() {
            this.token_ = getDefaultInstance().getToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.token_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public boolean getRecover() {
            return this.recover_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecover(boolean z) {
            this.recover_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRecover() {
            this.recover_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public String getEpoch() {
            return this.epoch_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public ByteString getEpochBytes() {
            return ByteString.copyFromUtf8(this.epoch_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpoch(String str) {
            str.getClass();
            this.epoch_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEpoch() {
            this.epoch_ = getDefaultInstance().getEpoch();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpochBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.epoch_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        public static SubscribeRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SubscribeRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SubscribeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SubscribeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SubscribeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SubscribeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SubscribeRequest parseFrom(InputStream inputStream) throws IOException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscribeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscribeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SubscribeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscribeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscribeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SubscribeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SubscribeRequest subscribeRequest) {
            return DEFAULT_INSTANCE.createBuilder(subscribeRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubscribeRequest, Builder> implements SubscribeRequestOrBuilder {
            private Builder() {
                super(SubscribeRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public String getChannel() {
                return ((SubscribeRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((SubscribeRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((SubscribeRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setChannelBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public String getToken() {
                return ((SubscribeRequest) this.instance).getToken();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public ByteString getTokenBytes() {
                return ((SubscribeRequest) this.instance).getTokenBytes();
            }

            public Builder setToken(String str) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setToken(str);
                return this;
            }

            public Builder clearToken() {
                copyOnWrite();
                ((SubscribeRequest) this.instance).clearToken();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setTokenBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public boolean getRecover() {
                return ((SubscribeRequest) this.instance).getRecover();
            }

            public Builder setRecover(boolean z) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setRecover(z);
                return this;
            }

            public Builder clearRecover() {
                copyOnWrite();
                ((SubscribeRequest) this.instance).clearRecover();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public String getEpoch() {
                return ((SubscribeRequest) this.instance).getEpoch();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public ByteString getEpochBytes() {
                return ((SubscribeRequest) this.instance).getEpochBytes();
            }

            public Builder setEpoch(String str) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setEpoch(str);
                return this;
            }

            public Builder clearEpoch() {
                copyOnWrite();
                ((SubscribeRequest) this.instance).clearEpoch();
                return this;
            }

            public Builder setEpochBytes(ByteString byteString) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setEpochBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeRequestOrBuilder
            public long getOffset() {
                return ((SubscribeRequest) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((SubscribeRequest) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((SubscribeRequest) this.instance).clearOffset();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SubscribeRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0007\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0006Ȉ\u0007\u0003", new Object[]{"channel_", "token_", "recover_", "epoch_", "offset_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscribeRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubscribeRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SubscribeRequest subscribeRequest = new SubscribeRequest();
            DEFAULT_INSTANCE = subscribeRequest;
            GeneratedMessageLite.registerDefaultInstance(SubscribeRequest.class, subscribeRequest);
        }

        public static SubscribeRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SubscribeRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class SubscribeResult extends GeneratedMessageLite<SubscribeResult, Builder> implements SubscribeResultOrBuilder {
        public static final int DATA_FIELD_NUMBER = 11;
        private static final SubscribeResult DEFAULT_INSTANCE;
        public static final int EPOCH_FIELD_NUMBER = 6;
        public static final int EXPIRES_FIELD_NUMBER = 1;
        public static final int OFFSET_FIELD_NUMBER = 9;
        private static volatile Parser<SubscribeResult> PARSER = null;
        public static final int POSITIONED_FIELD_NUMBER = 10;
        public static final int PUBLICATIONS_FIELD_NUMBER = 7;
        public static final int RECOVERABLE_FIELD_NUMBER = 3;
        public static final int RECOVERED_FIELD_NUMBER = 8;
        public static final int TTL_FIELD_NUMBER = 2;
        private boolean expires_;
        private long offset_;
        private boolean positioned_;
        private boolean recoverable_;
        private boolean recovered_;
        private int ttl_;
        private String epoch_ = "";
        private Internal.ProtobufList<Publication> publications_ = emptyProtobufList();
        private ByteString data_ = ByteString.EMPTY;

        private SubscribeResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public boolean getRecoverable() {
            return this.recoverable_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecoverable(boolean z) {
            this.recoverable_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRecoverable() {
            this.recoverable_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public String getEpoch() {
            return this.epoch_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public ByteString getEpochBytes() {
            return ByteString.copyFromUtf8(this.epoch_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpoch(String str) {
            str.getClass();
            this.epoch_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEpoch() {
            this.epoch_ = getDefaultInstance().getEpoch();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpochBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.epoch_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public List<Publication> getPublicationsList() {
            return this.publications_;
        }

        public List<? extends PublicationOrBuilder> getPublicationsOrBuilderList() {
            return this.publications_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public int getPublicationsCount() {
            return this.publications_.size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public Publication getPublications(int i) {
            return this.publications_.get(i);
        }

        public PublicationOrBuilder getPublicationsOrBuilder(int i) {
            return this.publications_.get(i);
        }

        private void ensurePublicationsIsMutable() {
            Internal.ProtobufList<Publication> protobufList = this.publications_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.publications_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPublications(int i, Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.set(i, publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublications(Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.add(publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublications(int i, Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.add(i, publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPublications(Iterable<? extends Publication> iterable) {
            ensurePublicationsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.publications_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPublications() {
            this.publications_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removePublications(int i) {
            ensurePublicationsIsMutable();
            this.publications_.remove(i);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public boolean getRecovered() {
            return this.recovered_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRecovered(boolean z) {
            this.recovered_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRecovered() {
            this.recovered_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public boolean getPositioned() {
            return this.positioned_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPositioned(boolean z) {
            this.positioned_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPositioned() {
            this.positioned_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static SubscribeResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SubscribeResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SubscribeResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SubscribeResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SubscribeResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SubscribeResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SubscribeResult parseFrom(InputStream inputStream) throws IOException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscribeResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscribeResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SubscribeResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubscribeResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubscribeResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SubscribeResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SubscribeResult subscribeResult) {
            return DEFAULT_INSTANCE.createBuilder(subscribeResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubscribeResult, Builder> implements SubscribeResultOrBuilder {
            private Builder() {
                super(SubscribeResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public boolean getExpires() {
                return ((SubscribeResult) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public int getTtl() {
                return ((SubscribeResult) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearTtl();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public boolean getRecoverable() {
                return ((SubscribeResult) this.instance).getRecoverable();
            }

            public Builder setRecoverable(boolean z) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setRecoverable(z);
                return this;
            }

            public Builder clearRecoverable() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearRecoverable();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public String getEpoch() {
                return ((SubscribeResult) this.instance).getEpoch();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public ByteString getEpochBytes() {
                return ((SubscribeResult) this.instance).getEpochBytes();
            }

            public Builder setEpoch(String str) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setEpoch(str);
                return this;
            }

            public Builder clearEpoch() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearEpoch();
                return this;
            }

            public Builder setEpochBytes(ByteString byteString) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setEpochBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public List<Publication> getPublicationsList() {
                return Collections.unmodifiableList(((SubscribeResult) this.instance).getPublicationsList());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public int getPublicationsCount() {
                return ((SubscribeResult) this.instance).getPublicationsCount();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public Publication getPublications(int i) {
                return ((SubscribeResult) this.instance).getPublications(i);
            }

            public Builder setPublications(int i, Publication publication) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setPublications(i, publication);
                return this;
            }

            public Builder setPublications(int i, Publication.Builder builder) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setPublications(i, builder.build());
                return this;
            }

            public Builder addPublications(Publication publication) {
                copyOnWrite();
                ((SubscribeResult) this.instance).addPublications(publication);
                return this;
            }

            public Builder addPublications(int i, Publication publication) {
                copyOnWrite();
                ((SubscribeResult) this.instance).addPublications(i, publication);
                return this;
            }

            public Builder addPublications(Publication.Builder builder) {
                copyOnWrite();
                ((SubscribeResult) this.instance).addPublications(builder.build());
                return this;
            }

            public Builder addPublications(int i, Publication.Builder builder) {
                copyOnWrite();
                ((SubscribeResult) this.instance).addPublications(i, builder.build());
                return this;
            }

            public Builder addAllPublications(Iterable<? extends Publication> iterable) {
                copyOnWrite();
                ((SubscribeResult) this.instance).addAllPublications(iterable);
                return this;
            }

            public Builder clearPublications() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearPublications();
                return this;
            }

            public Builder removePublications(int i) {
                copyOnWrite();
                ((SubscribeResult) this.instance).removePublications(i);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public boolean getRecovered() {
                return ((SubscribeResult) this.instance).getRecovered();
            }

            public Builder setRecovered(boolean z) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setRecovered(z);
                return this;
            }

            public Builder clearRecovered() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearRecovered();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public long getOffset() {
                return ((SubscribeResult) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearOffset();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public boolean getPositioned() {
                return ((SubscribeResult) this.instance).getPositioned();
            }

            public Builder setPositioned(boolean z) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setPositioned(z);
                return this;
            }

            public Builder clearPositioned() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearPositioned();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubscribeResultOrBuilder
            public ByteString getData() {
                return ((SubscribeResult) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((SubscribeResult) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((SubscribeResult) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SubscribeResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\u000b\t\u0000\u0001\u0000\u0001\u0007\u0002\u000b\u0003\u0007\u0006Ȉ\u0007\u001b\b\u0007\t\u0003\n\u0007\u000b\n", new Object[]{"expires_", "ttl_", "recoverable_", "epoch_", "publications_", Publication.class, "recovered_", "offset_", "positioned_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubscribeResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubscribeResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SubscribeResult subscribeResult = new SubscribeResult();
            DEFAULT_INSTANCE = subscribeResult;
            GeneratedMessageLite.registerDefaultInstance(SubscribeResult.class, subscribeResult);
        }

        public static SubscribeResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SubscribeResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class SubRefreshRequest extends GeneratedMessageLite<SubRefreshRequest, Builder> implements SubRefreshRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final SubRefreshRequest DEFAULT_INSTANCE;
        private static volatile Parser<SubRefreshRequest> PARSER = null;
        public static final int TOKEN_FIELD_NUMBER = 2;
        private String channel_ = "";
        private String token_ = "";

        private SubRefreshRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
        public String getToken() {
            return this.token_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
        public ByteString getTokenBytes() {
            return ByteString.copyFromUtf8(this.token_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setToken(String str) {
            str.getClass();
            this.token_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearToken() {
            this.token_ = getDefaultInstance().getToken();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTokenBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.token_ = byteString.toStringUtf8();
        }

        public static SubRefreshRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SubRefreshRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SubRefreshRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SubRefreshRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SubRefreshRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SubRefreshRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SubRefreshRequest parseFrom(InputStream inputStream) throws IOException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubRefreshRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubRefreshRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SubRefreshRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubRefreshRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubRefreshRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SubRefreshRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SubRefreshRequest subRefreshRequest) {
            return DEFAULT_INSTANCE.createBuilder(subRefreshRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubRefreshRequest, Builder> implements SubRefreshRequestOrBuilder {
            private Builder() {
                super(SubRefreshRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
            public String getChannel() {
                return ((SubRefreshRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((SubRefreshRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).setChannelBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
            public String getToken() {
                return ((SubRefreshRequest) this.instance).getToken();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshRequestOrBuilder
            public ByteString getTokenBytes() {
                return ((SubRefreshRequest) this.instance).getTokenBytes();
            }

            public Builder setToken(String str) {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).setToken(str);
                return this;
            }

            public Builder clearToken() {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).clearToken();
                return this;
            }

            public Builder setTokenBytes(ByteString byteString) {
                copyOnWrite();
                ((SubRefreshRequest) this.instance).setTokenBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SubRefreshRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"channel_", "token_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubRefreshRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubRefreshRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SubRefreshRequest subRefreshRequest = new SubRefreshRequest();
            DEFAULT_INSTANCE = subRefreshRequest;
            GeneratedMessageLite.registerDefaultInstance(SubRefreshRequest.class, subRefreshRequest);
        }

        public static SubRefreshRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SubRefreshRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class SubRefreshResult extends GeneratedMessageLite<SubRefreshResult, Builder> implements SubRefreshResultOrBuilder {
        private static final SubRefreshResult DEFAULT_INSTANCE;
        public static final int EXPIRES_FIELD_NUMBER = 1;
        private static volatile Parser<SubRefreshResult> PARSER = null;
        public static final int TTL_FIELD_NUMBER = 2;
        private boolean expires_;
        private int ttl_;

        private SubRefreshResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshResultOrBuilder
        public boolean getExpires() {
            return this.expires_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExpires(boolean z) {
            this.expires_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExpires() {
            this.expires_ = false;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshResultOrBuilder
        public int getTtl() {
            return this.ttl_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTtl(int i) {
            this.ttl_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTtl() {
            this.ttl_ = 0;
        }

        public static SubRefreshResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SubRefreshResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SubRefreshResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SubRefreshResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SubRefreshResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SubRefreshResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SubRefreshResult parseFrom(InputStream inputStream) throws IOException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubRefreshResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubRefreshResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SubRefreshResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SubRefreshResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SubRefreshResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SubRefreshResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SubRefreshResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SubRefreshResult subRefreshResult) {
            return DEFAULT_INSTANCE.createBuilder(subRefreshResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SubRefreshResult, Builder> implements SubRefreshResultOrBuilder {
            private Builder() {
                super(SubRefreshResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshResultOrBuilder
            public boolean getExpires() {
                return ((SubRefreshResult) this.instance).getExpires();
            }

            public Builder setExpires(boolean z) {
                copyOnWrite();
                ((SubRefreshResult) this.instance).setExpires(z);
                return this;
            }

            public Builder clearExpires() {
                copyOnWrite();
                ((SubRefreshResult) this.instance).clearExpires();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SubRefreshResultOrBuilder
            public int getTtl() {
                return ((SubRefreshResult) this.instance).getTtl();
            }

            public Builder setTtl(int i) {
                copyOnWrite();
                ((SubRefreshResult) this.instance).setTtl(i);
                return this;
            }

            public Builder clearTtl() {
                copyOnWrite();
                ((SubRefreshResult) this.instance).clearTtl();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SubRefreshResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0007\u0002\u000b", new Object[]{"expires_", "ttl_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SubRefreshResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (SubRefreshResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SubRefreshResult subRefreshResult = new SubRefreshResult();
            DEFAULT_INSTANCE = subRefreshResult;
            GeneratedMessageLite.registerDefaultInstance(SubRefreshResult.class, subRefreshResult);
        }

        public static SubRefreshResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SubRefreshResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class UnsubscribeRequest extends GeneratedMessageLite<UnsubscribeRequest, Builder> implements UnsubscribeRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final UnsubscribeRequest DEFAULT_INSTANCE;
        private static volatile Parser<UnsubscribeRequest> PARSER;
        private String channel_ = "";

        private UnsubscribeRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.UnsubscribeRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.UnsubscribeRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        public static UnsubscribeRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static UnsubscribeRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static UnsubscribeRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static UnsubscribeRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static UnsubscribeRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static UnsubscribeRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static UnsubscribeRequest parseFrom(InputStream inputStream) throws IOException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UnsubscribeRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UnsubscribeRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UnsubscribeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UnsubscribeRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UnsubscribeRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static UnsubscribeRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(UnsubscribeRequest unsubscribeRequest) {
            return DEFAULT_INSTANCE.createBuilder(unsubscribeRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UnsubscribeRequest, Builder> implements UnsubscribeRequestOrBuilder {
            private Builder() {
                super(UnsubscribeRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.UnsubscribeRequestOrBuilder
            public String getChannel() {
                return ((UnsubscribeRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.UnsubscribeRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((UnsubscribeRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((UnsubscribeRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((UnsubscribeRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((UnsubscribeRequest) this.instance).setChannelBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new UnsubscribeRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"channel_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UnsubscribeRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (UnsubscribeRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            UnsubscribeRequest unsubscribeRequest = new UnsubscribeRequest();
            DEFAULT_INSTANCE = unsubscribeRequest;
            GeneratedMessageLite.registerDefaultInstance(UnsubscribeRequest.class, unsubscribeRequest);
        }

        public static UnsubscribeRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UnsubscribeRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class UnsubscribeResult extends GeneratedMessageLite<UnsubscribeResult, Builder> implements UnsubscribeResultOrBuilder {
        private static final UnsubscribeResult DEFAULT_INSTANCE;
        private static volatile Parser<UnsubscribeResult> PARSER;

        private UnsubscribeResult() {
        }

        public static UnsubscribeResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static UnsubscribeResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static UnsubscribeResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static UnsubscribeResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static UnsubscribeResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static UnsubscribeResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static UnsubscribeResult parseFrom(InputStream inputStream) throws IOException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UnsubscribeResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UnsubscribeResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (UnsubscribeResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static UnsubscribeResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static UnsubscribeResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static UnsubscribeResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (UnsubscribeResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(UnsubscribeResult unsubscribeResult) {
            return DEFAULT_INSTANCE.createBuilder(unsubscribeResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<UnsubscribeResult, Builder> implements UnsubscribeResultOrBuilder {
            private Builder() {
                super(UnsubscribeResult.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new UnsubscribeResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<UnsubscribeResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (UnsubscribeResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            UnsubscribeResult unsubscribeResult = new UnsubscribeResult();
            DEFAULT_INSTANCE = unsubscribeResult;
            GeneratedMessageLite.registerDefaultInstance(UnsubscribeResult.class, unsubscribeResult);
        }

        public static UnsubscribeResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UnsubscribeResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PublishRequest extends GeneratedMessageLite<PublishRequest, Builder> implements PublishRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        public static final int DATA_FIELD_NUMBER = 2;
        private static final PublishRequest DEFAULT_INSTANCE;
        private static volatile Parser<PublishRequest> PARSER;
        private String channel_ = "";
        private ByteString data_ = ByteString.EMPTY;

        private PublishRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static PublishRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PublishRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PublishRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PublishRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PublishRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PublishRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PublishRequest parseFrom(InputStream inputStream) throws IOException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PublishRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PublishRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PublishRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PublishRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PublishRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PublishRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PublishRequest publishRequest) {
            return DEFAULT_INSTANCE.createBuilder(publishRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PublishRequest, Builder> implements PublishRequestOrBuilder {
            private Builder() {
                super(PublishRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
            public String getChannel() {
                return ((PublishRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((PublishRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((PublishRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((PublishRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((PublishRequest) this.instance).setChannelBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PublishRequestOrBuilder
            public ByteString getData() {
                return ((PublishRequest) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((PublishRequest) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((PublishRequest) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PublishRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"channel_", "data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PublishRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (PublishRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PublishRequest publishRequest = new PublishRequest();
            DEFAULT_INSTANCE = publishRequest;
            GeneratedMessageLite.registerDefaultInstance(PublishRequest.class, publishRequest);
        }

        public static PublishRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PublishRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PublishResult extends GeneratedMessageLite<PublishResult, Builder> implements PublishResultOrBuilder {
        private static final PublishResult DEFAULT_INSTANCE;
        private static volatile Parser<PublishResult> PARSER;

        private PublishResult() {
        }

        public static PublishResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PublishResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PublishResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PublishResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PublishResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PublishResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PublishResult parseFrom(InputStream inputStream) throws IOException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PublishResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PublishResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PublishResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PublishResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PublishResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PublishResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PublishResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PublishResult publishResult) {
            return DEFAULT_INSTANCE.createBuilder(publishResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PublishResult, Builder> implements PublishResultOrBuilder {
            private Builder() {
                super(PublishResult.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PublishResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PublishResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (PublishResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PublishResult publishResult = new PublishResult();
            DEFAULT_INSTANCE = publishResult;
            GeneratedMessageLite.registerDefaultInstance(PublishResult.class, publishResult);
        }

        public static PublishResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PublishResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PresenceRequest extends GeneratedMessageLite<PresenceRequest, Builder> implements PresenceRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final PresenceRequest DEFAULT_INSTANCE;
        private static volatile Parser<PresenceRequest> PARSER;
        private String channel_ = "";

        private PresenceRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        public static PresenceRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PresenceRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PresenceRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PresenceRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PresenceRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PresenceRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PresenceRequest parseFrom(InputStream inputStream) throws IOException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PresenceRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PresenceRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PresenceRequest presenceRequest) {
            return DEFAULT_INSTANCE.createBuilder(presenceRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PresenceRequest, Builder> implements PresenceRequestOrBuilder {
            private Builder() {
                super(PresenceRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceRequestOrBuilder
            public String getChannel() {
                return ((PresenceRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((PresenceRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((PresenceRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((PresenceRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((PresenceRequest) this.instance).setChannelBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PresenceRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"channel_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PresenceRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (PresenceRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PresenceRequest presenceRequest = new PresenceRequest();
            DEFAULT_INSTANCE = presenceRequest;
            GeneratedMessageLite.registerDefaultInstance(PresenceRequest.class, presenceRequest);
        }

        public static PresenceRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PresenceRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PresenceResult extends GeneratedMessageLite<PresenceResult, Builder> implements PresenceResultOrBuilder {
        private static final PresenceResult DEFAULT_INSTANCE;
        private static volatile Parser<PresenceResult> PARSER = null;
        public static final int PRESENCE_FIELD_NUMBER = 1;
        private MapFieldLite<String, ClientInfo> presence_ = MapFieldLite.emptyMapField();

        private PresenceResult() {
        }

        /* loaded from: classes6.dex */
        private static final class PresenceDefaultEntryHolder {
            static final MapEntryLite<String, ClientInfo> defaultEntry = MapEntryLite.newDefaultInstance(WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, ClientInfo.getDefaultInstance());

            private PresenceDefaultEntryHolder() {
            }
        }

        private MapFieldLite<String, ClientInfo> internalGetPresence() {
            return this.presence_;
        }

        private MapFieldLite<String, ClientInfo> internalGetMutablePresence() {
            if (!this.presence_.isMutable()) {
                this.presence_ = this.presence_.mutableCopy();
            }
            return this.presence_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        public int getPresenceCount() {
            return internalGetPresence().size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        public boolean containsPresence(String str) {
            str.getClass();
            return internalGetPresence().containsKey(str);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        @Deprecated
        public Map<String, ClientInfo> getPresence() {
            return getPresenceMap();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        public Map<String, ClientInfo> getPresenceMap() {
            return Collections.unmodifiableMap(internalGetPresence());
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        public ClientInfo getPresenceOrDefault(String str, ClientInfo clientInfo) {
            str.getClass();
            MapFieldLite<String, ClientInfo> internalGetPresence = internalGetPresence();
            return internalGetPresence.containsKey(str) ? internalGetPresence.get(str) : clientInfo;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
        public ClientInfo getPresenceOrThrow(String str) {
            str.getClass();
            MapFieldLite<String, ClientInfo> internalGetPresence = internalGetPresence();
            if (!internalGetPresence.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return internalGetPresence.get(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Map<String, ClientInfo> getMutablePresenceMap() {
            return internalGetMutablePresence();
        }

        public static PresenceResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PresenceResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PresenceResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PresenceResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PresenceResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PresenceResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PresenceResult parseFrom(InputStream inputStream) throws IOException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PresenceResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PresenceResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PresenceResult presenceResult) {
            return DEFAULT_INSTANCE.createBuilder(presenceResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PresenceResult, Builder> implements PresenceResultOrBuilder {
            private Builder() {
                super(PresenceResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            public int getPresenceCount() {
                return ((PresenceResult) this.instance).getPresenceMap().size();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            public boolean containsPresence(String str) {
                str.getClass();
                return ((PresenceResult) this.instance).getPresenceMap().containsKey(str);
            }

            public Builder clearPresence() {
                copyOnWrite();
                ((PresenceResult) this.instance).getMutablePresenceMap().clear();
                return this;
            }

            public Builder removePresence(String str) {
                str.getClass();
                copyOnWrite();
                ((PresenceResult) this.instance).getMutablePresenceMap().remove(str);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            @Deprecated
            public Map<String, ClientInfo> getPresence() {
                return getPresenceMap();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            public Map<String, ClientInfo> getPresenceMap() {
                return Collections.unmodifiableMap(((PresenceResult) this.instance).getPresenceMap());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            public ClientInfo getPresenceOrDefault(String str, ClientInfo clientInfo) {
                str.getClass();
                Map<String, ClientInfo> presenceMap = ((PresenceResult) this.instance).getPresenceMap();
                return presenceMap.containsKey(str) ? presenceMap.get(str) : clientInfo;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceResultOrBuilder
            public ClientInfo getPresenceOrThrow(String str) {
                str.getClass();
                Map<String, ClientInfo> presenceMap = ((PresenceResult) this.instance).getPresenceMap();
                if (!presenceMap.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return presenceMap.get(str);
            }

            public Builder putPresence(String str, ClientInfo clientInfo) {
                str.getClass();
                clientInfo.getClass();
                copyOnWrite();
                ((PresenceResult) this.instance).getMutablePresenceMap().put(str, clientInfo);
                return this;
            }

            public Builder putAllPresence(Map<String, ClientInfo> map) {
                copyOnWrite();
                ((PresenceResult) this.instance).getMutablePresenceMap().putAll(map);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PresenceResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"presence_", PresenceDefaultEntryHolder.defaultEntry});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PresenceResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (PresenceResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PresenceResult presenceResult = new PresenceResult();
            DEFAULT_INSTANCE = presenceResult;
            GeneratedMessageLite.registerDefaultInstance(PresenceResult.class, presenceResult);
        }

        public static PresenceResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PresenceResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PresenceStatsRequest extends GeneratedMessageLite<PresenceStatsRequest, Builder> implements PresenceStatsRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final PresenceStatsRequest DEFAULT_INSTANCE;
        private static volatile Parser<PresenceStatsRequest> PARSER;
        private String channel_ = "";

        private PresenceStatsRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        public static PresenceStatsRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PresenceStatsRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PresenceStatsRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PresenceStatsRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PresenceStatsRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PresenceStatsRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PresenceStatsRequest parseFrom(InputStream inputStream) throws IOException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceStatsRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceStatsRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PresenceStatsRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceStatsRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceStatsRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PresenceStatsRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PresenceStatsRequest presenceStatsRequest) {
            return DEFAULT_INSTANCE.createBuilder(presenceStatsRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PresenceStatsRequest, Builder> implements PresenceStatsRequestOrBuilder {
            private Builder() {
                super(PresenceStatsRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsRequestOrBuilder
            public String getChannel() {
                return ((PresenceStatsRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((PresenceStatsRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((PresenceStatsRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((PresenceStatsRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((PresenceStatsRequest) this.instance).setChannelBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PresenceStatsRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"channel_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PresenceStatsRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (PresenceStatsRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PresenceStatsRequest presenceStatsRequest = new PresenceStatsRequest();
            DEFAULT_INSTANCE = presenceStatsRequest;
            GeneratedMessageLite.registerDefaultInstance(PresenceStatsRequest.class, presenceStatsRequest);
        }

        public static PresenceStatsRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PresenceStatsRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PresenceStatsResult extends GeneratedMessageLite<PresenceStatsResult, Builder> implements PresenceStatsResultOrBuilder {
        private static final PresenceStatsResult DEFAULT_INSTANCE;
        public static final int NUM_CLIENTS_FIELD_NUMBER = 1;
        public static final int NUM_USERS_FIELD_NUMBER = 2;
        private static volatile Parser<PresenceStatsResult> PARSER;
        private int numClients_;
        private int numUsers_;

        private PresenceStatsResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsResultOrBuilder
        public int getNumClients() {
            return this.numClients_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumClients(int i) {
            this.numClients_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumClients() {
            this.numClients_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsResultOrBuilder
        public int getNumUsers() {
            return this.numUsers_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setNumUsers(int i) {
            this.numUsers_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearNumUsers() {
            this.numUsers_ = 0;
        }

        public static PresenceStatsResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PresenceStatsResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PresenceStatsResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PresenceStatsResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PresenceStatsResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PresenceStatsResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PresenceStatsResult parseFrom(InputStream inputStream) throws IOException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceStatsResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceStatsResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PresenceStatsResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PresenceStatsResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PresenceStatsResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PresenceStatsResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PresenceStatsResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PresenceStatsResult presenceStatsResult) {
            return DEFAULT_INSTANCE.createBuilder(presenceStatsResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PresenceStatsResult, Builder> implements PresenceStatsResultOrBuilder {
            private Builder() {
                super(PresenceStatsResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsResultOrBuilder
            public int getNumClients() {
                return ((PresenceStatsResult) this.instance).getNumClients();
            }

            public Builder setNumClients(int i) {
                copyOnWrite();
                ((PresenceStatsResult) this.instance).setNumClients(i);
                return this;
            }

            public Builder clearNumClients() {
                copyOnWrite();
                ((PresenceStatsResult) this.instance).clearNumClients();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.PresenceStatsResultOrBuilder
            public int getNumUsers() {
                return ((PresenceStatsResult) this.instance).getNumUsers();
            }

            public Builder setNumUsers(int i) {
                copyOnWrite();
                ((PresenceStatsResult) this.instance).setNumUsers(i);
                return this;
            }

            public Builder clearNumUsers() {
                copyOnWrite();
                ((PresenceStatsResult) this.instance).clearNumUsers();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PresenceStatsResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"numClients_", "numUsers_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PresenceStatsResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (PresenceStatsResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PresenceStatsResult presenceStatsResult = new PresenceStatsResult();
            DEFAULT_INSTANCE = presenceStatsResult;
            GeneratedMessageLite.registerDefaultInstance(PresenceStatsResult.class, presenceStatsResult);
        }

        public static PresenceStatsResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PresenceStatsResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class StreamPosition extends GeneratedMessageLite<StreamPosition, Builder> implements StreamPositionOrBuilder {
        private static final StreamPosition DEFAULT_INSTANCE;
        public static final int EPOCH_FIELD_NUMBER = 2;
        public static final int OFFSET_FIELD_NUMBER = 1;
        private static volatile Parser<StreamPosition> PARSER;
        private String epoch_ = "";
        private long offset_;

        private StreamPosition() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
        public String getEpoch() {
            return this.epoch_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
        public ByteString getEpochBytes() {
            return ByteString.copyFromUtf8(this.epoch_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpoch(String str) {
            str.getClass();
            this.epoch_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEpoch() {
            this.epoch_ = getDefaultInstance().getEpoch();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpochBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.epoch_ = byteString.toStringUtf8();
        }

        public static StreamPosition parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static StreamPosition parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static StreamPosition parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static StreamPosition parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static StreamPosition parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static StreamPosition parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static StreamPosition parseFrom(InputStream inputStream) throws IOException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StreamPosition parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StreamPosition parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StreamPosition) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static StreamPosition parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StreamPosition) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static StreamPosition parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static StreamPosition parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StreamPosition) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(StreamPosition streamPosition) {
            return DEFAULT_INSTANCE.createBuilder(streamPosition);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<StreamPosition, Builder> implements StreamPositionOrBuilder {
            private Builder() {
                super(StreamPosition.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
            public long getOffset() {
                return ((StreamPosition) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((StreamPosition) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((StreamPosition) this.instance).clearOffset();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
            public String getEpoch() {
                return ((StreamPosition) this.instance).getEpoch();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.StreamPositionOrBuilder
            public ByteString getEpochBytes() {
                return ((StreamPosition) this.instance).getEpochBytes();
            }

            public Builder setEpoch(String str) {
                copyOnWrite();
                ((StreamPosition) this.instance).setEpoch(str);
                return this;
            }

            public Builder clearEpoch() {
                copyOnWrite();
                ((StreamPosition) this.instance).clearEpoch();
                return this;
            }

            public Builder setEpochBytes(ByteString byteString) {
                copyOnWrite();
                ((StreamPosition) this.instance).setEpochBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new StreamPosition();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0003\u0002Ȉ", new Object[]{"offset_", "epoch_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<StreamPosition> parser = PARSER;
                    if (parser == null) {
                        synchronized (StreamPosition.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            StreamPosition streamPosition = new StreamPosition();
            DEFAULT_INSTANCE = streamPosition;
            GeneratedMessageLite.registerDefaultInstance(StreamPosition.class, streamPosition);
        }

        public static StreamPosition getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StreamPosition> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class HistoryRequest extends GeneratedMessageLite<HistoryRequest, Builder> implements HistoryRequestOrBuilder {
        public static final int CHANNEL_FIELD_NUMBER = 1;
        private static final HistoryRequest DEFAULT_INSTANCE;
        public static final int LIMIT_FIELD_NUMBER = 7;
        private static volatile Parser<HistoryRequest> PARSER = null;
        public static final int REVERSE_FIELD_NUMBER = 9;
        public static final int SINCE_FIELD_NUMBER = 8;
        private String channel_ = "";
        private int limit_;
        private boolean reverse_;
        private StreamPosition since_;

        private HistoryRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public String getChannel() {
            return this.channel_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public ByteString getChannelBytes() {
            return ByteString.copyFromUtf8(this.channel_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannel(String str) {
            str.getClass();
            this.channel_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearChannel() {
            this.channel_ = getDefaultInstance().getChannel();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setChannelBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.channel_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public int getLimit() {
            return this.limit_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLimit(int i) {
            this.limit_ = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLimit() {
            this.limit_ = 0;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public boolean hasSince() {
            return this.since_ != null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public StreamPosition getSince() {
            StreamPosition streamPosition = this.since_;
            return streamPosition == null ? StreamPosition.getDefaultInstance() : streamPosition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSince(StreamPosition streamPosition) {
            streamPosition.getClass();
            this.since_ = streamPosition;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSince(StreamPosition streamPosition) {
            streamPosition.getClass();
            StreamPosition streamPosition2 = this.since_;
            if (streamPosition2 != null && streamPosition2 != StreamPosition.getDefaultInstance()) {
                this.since_ = StreamPosition.newBuilder(this.since_).mergeFrom((StreamPosition.Builder) streamPosition).buildPartial();
            } else {
                this.since_ = streamPosition;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSince() {
            this.since_ = null;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
        public boolean getReverse() {
            return this.reverse_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReverse(boolean z) {
            this.reverse_ = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReverse() {
            this.reverse_ = false;
        }

        public static HistoryRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static HistoryRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HistoryRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HistoryRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HistoryRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HistoryRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HistoryRequest parseFrom(InputStream inputStream) throws IOException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoryRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoryRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HistoryRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoryRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoryRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HistoryRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(HistoryRequest historyRequest) {
            return DEFAULT_INSTANCE.createBuilder(historyRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<HistoryRequest, Builder> implements HistoryRequestOrBuilder {
            private Builder() {
                super(HistoryRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public String getChannel() {
                return ((HistoryRequest) this.instance).getChannel();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public ByteString getChannelBytes() {
                return ((HistoryRequest) this.instance).getChannelBytes();
            }

            public Builder setChannel(String str) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setChannel(str);
                return this;
            }

            public Builder clearChannel() {
                copyOnWrite();
                ((HistoryRequest) this.instance).clearChannel();
                return this;
            }

            public Builder setChannelBytes(ByteString byteString) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setChannelBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public int getLimit() {
                return ((HistoryRequest) this.instance).getLimit();
            }

            public Builder setLimit(int i) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setLimit(i);
                return this;
            }

            public Builder clearLimit() {
                copyOnWrite();
                ((HistoryRequest) this.instance).clearLimit();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public boolean hasSince() {
                return ((HistoryRequest) this.instance).hasSince();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public StreamPosition getSince() {
                return ((HistoryRequest) this.instance).getSince();
            }

            public Builder setSince(StreamPosition streamPosition) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setSince(streamPosition);
                return this;
            }

            public Builder setSince(StreamPosition.Builder builder) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setSince(builder.build());
                return this;
            }

            public Builder mergeSince(StreamPosition streamPosition) {
                copyOnWrite();
                ((HistoryRequest) this.instance).mergeSince(streamPosition);
                return this;
            }

            public Builder clearSince() {
                copyOnWrite();
                ((HistoryRequest) this.instance).clearSince();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryRequestOrBuilder
            public boolean getReverse() {
                return ((HistoryRequest) this.instance).getReverse();
            }

            public Builder setReverse(boolean z) {
                copyOnWrite();
                ((HistoryRequest) this.instance).setReverse(z);
                return this;
            }

            public Builder clearReverse() {
                copyOnWrite();
                ((HistoryRequest) this.instance).clearReverse();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new HistoryRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\t\u0004\u0000\u0000\u0000\u0001Ȉ\u0007\u0004\b\t\t\u0007", new Object[]{"channel_", "limit_", "since_", "reverse_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HistoryRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (HistoryRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            HistoryRequest historyRequest = new HistoryRequest();
            DEFAULT_INSTANCE = historyRequest;
            GeneratedMessageLite.registerDefaultInstance(HistoryRequest.class, historyRequest);
        }

        public static HistoryRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<HistoryRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class HistoryResult extends GeneratedMessageLite<HistoryResult, Builder> implements HistoryResultOrBuilder {
        private static final HistoryResult DEFAULT_INSTANCE;
        public static final int EPOCH_FIELD_NUMBER = 2;
        public static final int OFFSET_FIELD_NUMBER = 3;
        private static volatile Parser<HistoryResult> PARSER = null;
        public static final int PUBLICATIONS_FIELD_NUMBER = 1;
        private long offset_;
        private Internal.ProtobufList<Publication> publications_ = emptyProtobufList();
        private String epoch_ = "";

        private HistoryResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public List<Publication> getPublicationsList() {
            return this.publications_;
        }

        public List<? extends PublicationOrBuilder> getPublicationsOrBuilderList() {
            return this.publications_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public int getPublicationsCount() {
            return this.publications_.size();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public Publication getPublications(int i) {
            return this.publications_.get(i);
        }

        public PublicationOrBuilder getPublicationsOrBuilder(int i) {
            return this.publications_.get(i);
        }

        private void ensurePublicationsIsMutable() {
            Internal.ProtobufList<Publication> protobufList = this.publications_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.publications_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setPublications(int i, Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.set(i, publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublications(Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.add(publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addPublications(int i, Publication publication) {
            publication.getClass();
            ensurePublicationsIsMutable();
            this.publications_.add(i, publication);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllPublications(Iterable<? extends Publication> iterable) {
            ensurePublicationsIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.publications_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearPublications() {
            this.publications_ = emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removePublications(int i) {
            ensurePublicationsIsMutable();
            this.publications_.remove(i);
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public String getEpoch() {
            return this.epoch_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public ByteString getEpochBytes() {
            return ByteString.copyFromUtf8(this.epoch_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpoch(String str) {
            str.getClass();
            this.epoch_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearEpoch() {
            this.epoch_ = getDefaultInstance().getEpoch();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setEpochBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.epoch_ = byteString.toStringUtf8();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
        public long getOffset() {
            return this.offset_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setOffset(long j) {
            this.offset_ = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOffset() {
            this.offset_ = 0L;
        }

        public static HistoryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static HistoryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static HistoryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static HistoryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static HistoryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static HistoryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static HistoryResult parseFrom(InputStream inputStream) throws IOException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HistoryResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static HistoryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static HistoryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static HistoryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HistoryResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(HistoryResult historyResult) {
            return DEFAULT_INSTANCE.createBuilder(historyResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<HistoryResult, Builder> implements HistoryResultOrBuilder {
            private Builder() {
                super(HistoryResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public List<Publication> getPublicationsList() {
                return Collections.unmodifiableList(((HistoryResult) this.instance).getPublicationsList());
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public int getPublicationsCount() {
                return ((HistoryResult) this.instance).getPublicationsCount();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public Publication getPublications(int i) {
                return ((HistoryResult) this.instance).getPublications(i);
            }

            public Builder setPublications(int i, Publication publication) {
                copyOnWrite();
                ((HistoryResult) this.instance).setPublications(i, publication);
                return this;
            }

            public Builder setPublications(int i, Publication.Builder builder) {
                copyOnWrite();
                ((HistoryResult) this.instance).setPublications(i, builder.build());
                return this;
            }

            public Builder addPublications(Publication publication) {
                copyOnWrite();
                ((HistoryResult) this.instance).addPublications(publication);
                return this;
            }

            public Builder addPublications(int i, Publication publication) {
                copyOnWrite();
                ((HistoryResult) this.instance).addPublications(i, publication);
                return this;
            }

            public Builder addPublications(Publication.Builder builder) {
                copyOnWrite();
                ((HistoryResult) this.instance).addPublications(builder.build());
                return this;
            }

            public Builder addPublications(int i, Publication.Builder builder) {
                copyOnWrite();
                ((HistoryResult) this.instance).addPublications(i, builder.build());
                return this;
            }

            public Builder addAllPublications(Iterable<? extends Publication> iterable) {
                copyOnWrite();
                ((HistoryResult) this.instance).addAllPublications(iterable);
                return this;
            }

            public Builder clearPublications() {
                copyOnWrite();
                ((HistoryResult) this.instance).clearPublications();
                return this;
            }

            public Builder removePublications(int i) {
                copyOnWrite();
                ((HistoryResult) this.instance).removePublications(i);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public String getEpoch() {
                return ((HistoryResult) this.instance).getEpoch();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public ByteString getEpochBytes() {
                return ((HistoryResult) this.instance).getEpochBytes();
            }

            public Builder setEpoch(String str) {
                copyOnWrite();
                ((HistoryResult) this.instance).setEpoch(str);
                return this;
            }

            public Builder clearEpoch() {
                copyOnWrite();
                ((HistoryResult) this.instance).clearEpoch();
                return this;
            }

            public Builder setEpochBytes(ByteString byteString) {
                copyOnWrite();
                ((HistoryResult) this.instance).setEpochBytes(byteString);
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.HistoryResultOrBuilder
            public long getOffset() {
                return ((HistoryResult) this.instance).getOffset();
            }

            public Builder setOffset(long j) {
                copyOnWrite();
                ((HistoryResult) this.instance).setOffset(j);
                return this;
            }

            public Builder clearOffset() {
                copyOnWrite();
                ((HistoryResult) this.instance).clearOffset();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new HistoryResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002Ȉ\u0003\u0003", new Object[]{"publications_", Publication.class, "epoch_", "offset_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<HistoryResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (HistoryResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            HistoryResult historyResult = new HistoryResult();
            DEFAULT_INSTANCE = historyResult;
            GeneratedMessageLite.registerDefaultInstance(HistoryResult.class, historyResult);
        }

        public static HistoryResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<HistoryResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PingRequest extends GeneratedMessageLite<PingRequest, Builder> implements PingRequestOrBuilder {
        private static final PingRequest DEFAULT_INSTANCE;
        private static volatile Parser<PingRequest> PARSER;

        private PingRequest() {
        }

        public static PingRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PingRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PingRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PingRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PingRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PingRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PingRequest parseFrom(InputStream inputStream) throws IOException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PingRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PingRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PingRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PingRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PingRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PingRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PingRequest pingRequest) {
            return DEFAULT_INSTANCE.createBuilder(pingRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PingRequest, Builder> implements PingRequestOrBuilder {
            private Builder() {
                super(PingRequest.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PingRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PingRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (PingRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PingRequest pingRequest = new PingRequest();
            DEFAULT_INSTANCE = pingRequest;
            GeneratedMessageLite.registerDefaultInstance(PingRequest.class, pingRequest);
        }

        public static PingRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PingRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class PingResult extends GeneratedMessageLite<PingResult, Builder> implements PingResultOrBuilder {
        private static final PingResult DEFAULT_INSTANCE;
        private static volatile Parser<PingResult> PARSER;

        private PingResult() {
        }

        public static PingResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static PingResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static PingResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static PingResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static PingResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static PingResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static PingResult parseFrom(InputStream inputStream) throws IOException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PingResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PingResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (PingResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static PingResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static PingResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static PingResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (PingResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(PingResult pingResult) {
            return DEFAULT_INSTANCE.createBuilder(pingResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<PingResult, Builder> implements PingResultOrBuilder {
            private Builder() {
                super(PingResult.DEFAULT_INSTANCE);
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new PingResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0000", null);
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<PingResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (PingResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            PingResult pingResult = new PingResult();
            DEFAULT_INSTANCE = pingResult;
            GeneratedMessageLite.registerDefaultInstance(PingResult.class, pingResult);
        }

        public static PingResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PingResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class RPCRequest extends GeneratedMessageLite<RPCRequest, Builder> implements RPCRequestOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final RPCRequest DEFAULT_INSTANCE;
        public static final int METHOD_FIELD_NUMBER = 2;
        private static volatile Parser<RPCRequest> PARSER;
        private ByteString data_ = ByteString.EMPTY;
        private String method_ = "";

        private RPCRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
        public String getMethod() {
            return this.method_;
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
        public ByteString getMethodBytes() {
            return ByteString.copyFromUtf8(this.method_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethod(String str) {
            str.getClass();
            this.method_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMethod() {
            this.method_ = getDefaultInstance().getMethod();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMethodBytes(ByteString byteString) {
            checkByteStringIsUtf8(byteString);
            this.method_ = byteString.toStringUtf8();
        }

        public static RPCRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RPCRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RPCRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RPCRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RPCRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RPCRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RPCRequest parseFrom(InputStream inputStream) throws IOException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RPCRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RPCRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RPCRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RPCRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RPCRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RPCRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(RPCRequest rPCRequest) {
            return DEFAULT_INSTANCE.createBuilder(rPCRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RPCRequest, Builder> implements RPCRequestOrBuilder {
            private Builder() {
                super(RPCRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
            public ByteString getData() {
                return ((RPCRequest) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((RPCRequest) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((RPCRequest) this.instance).clearData();
                return this;
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
            public String getMethod() {
                return ((RPCRequest) this.instance).getMethod();
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCRequestOrBuilder
            public ByteString getMethodBytes() {
                return ((RPCRequest) this.instance).getMethodBytes();
            }

            public Builder setMethod(String str) {
                copyOnWrite();
                ((RPCRequest) this.instance).setMethod(str);
                return this;
            }

            public Builder clearMethod() {
                copyOnWrite();
                ((RPCRequest) this.instance).clearMethod();
                return this;
            }

            public Builder setMethodBytes(ByteString byteString) {
                copyOnWrite();
                ((RPCRequest) this.instance).setMethodBytes(byteString);
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new RPCRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002Ȉ", new Object[]{"data_", "method_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RPCRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (RPCRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            RPCRequest rPCRequest = new RPCRequest();
            DEFAULT_INSTANCE = rPCRequest;
            GeneratedMessageLite.registerDefaultInstance(RPCRequest.class, rPCRequest);
        }

        public static RPCRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RPCRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class RPCResult extends GeneratedMessageLite<RPCResult, Builder> implements RPCResultOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final RPCResult DEFAULT_INSTANCE;
        private static volatile Parser<RPCResult> PARSER;
        private ByteString data_ = ByteString.EMPTY;

        private RPCResult() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCResultOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static RPCResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static RPCResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static RPCResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static RPCResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static RPCResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static RPCResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static RPCResult parseFrom(InputStream inputStream) throws IOException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RPCResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RPCResult parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (RPCResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static RPCResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCResult) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static RPCResult parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static RPCResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (RPCResult) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(RPCResult rPCResult) {
            return DEFAULT_INSTANCE.createBuilder(rPCResult);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<RPCResult, Builder> implements RPCResultOrBuilder {
            private Builder() {
                super(RPCResult.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.RPCResultOrBuilder
            public ByteString getData() {
                return ((RPCResult) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((RPCResult) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((RPCResult) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new RPCResult();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<RPCResult> parser = PARSER;
                    if (parser == null) {
                        synchronized (RPCResult.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            RPCResult rPCResult = new RPCResult();
            DEFAULT_INSTANCE = rPCResult;
            GeneratedMessageLite.registerDefaultInstance(RPCResult.class, rPCResult);
        }

        public static RPCResult getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<RPCResult> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }

    /* loaded from: classes6.dex */
    public static final class SendRequest extends GeneratedMessageLite<SendRequest, Builder> implements SendRequestOrBuilder {
        public static final int DATA_FIELD_NUMBER = 1;
        private static final SendRequest DEFAULT_INSTANCE;
        private static volatile Parser<SendRequest> PARSER;
        private ByteString data_ = ByteString.EMPTY;

        private SendRequest() {
        }

        @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SendRequestOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearData() {
            this.data_ = getDefaultInstance().getData();
        }

        public static SendRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static SendRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static SendRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static SendRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static SendRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static SendRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static SendRequest parseFrom(InputStream inputStream) throws IOException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SendRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SendRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SendRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static SendRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SendRequest) parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static SendRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static SendRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SendRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SendRequest sendRequest) {
            return DEFAULT_INSTANCE.createBuilder(sendRequest);
        }

        /* loaded from: classes6.dex */
        public static final class Builder extends GeneratedMessageLite.Builder<SendRequest, Builder> implements SendRequestOrBuilder {
            private Builder() {
                super(SendRequest.DEFAULT_INSTANCE);
            }

            @Override // io.github.centrifugal.centrifuge.internal.protocol.Protocol.SendRequestOrBuilder
            public ByteString getData() {
                return ((SendRequest) this.instance).getData();
            }

            public Builder setData(ByteString byteString) {
                copyOnWrite();
                ((SendRequest) this.instance).setData(byteString);
                return this;
            }

            public Builder clearData() {
                copyOnWrite();
                ((SendRequest) this.instance).clearData();
                return this;
            }
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (AnonymousClass1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                case 1:
                    return new SendRequest();
                case 2:
                    return new Builder();
                case 3:
                    return newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"data_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<SendRequest> parser = PARSER;
                    if (parser == null) {
                        synchronized (SendRequest.class) {
                            parser = PARSER;
                            if (parser == null) {
                                parser = new GeneratedMessageLite.DefaultInstanceBasedParser<>(DEFAULT_INSTANCE);
                                PARSER = parser;
                            }
                        }
                    }
                    return parser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        static {
            SendRequest sendRequest = new SendRequest();
            DEFAULT_INSTANCE = sendRequest;
            GeneratedMessageLite.registerDefaultInstance(SendRequest.class, sendRequest);
        }

        public static SendRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SendRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }
    }
}
