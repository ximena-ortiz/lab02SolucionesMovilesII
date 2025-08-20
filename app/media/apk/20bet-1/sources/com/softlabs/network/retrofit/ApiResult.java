package com.softlabs.network.retrofit;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.bet20.GlobalKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ApiResult.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0002\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/network/retrofit/ApiResult;", ExifInterface.GPS_DIRECTION_TRUE, "", "()V", "Error", "Success", "Lcom/softlabs/network/retrofit/ApiResult$Error;", "Lcom/softlabs/network/retrofit/ApiResult$Success;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class ApiResult<T> {
    public /* synthetic */ ApiResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: ApiResult.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0003\u001a\u00028\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/softlabs/network/retrofit/ApiResult$Success;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/network/retrofit/ApiResult;", "value", "(Ljava/lang/Object;)V", "getValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Success<T> extends ApiResult<T> {
        private final T value;

        public Success(T t) {
            super(null);
            this.value = t;
        }

        public final T getValue() {
            return this.value;
        }
    }

    private ApiResult() {
    }

    /* compiled from: ApiResult.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0015\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001&B\u0089\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012(\b\u0002\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00018\u0001\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0010\u001a\u0004\u0018\u00018\u0001¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R1\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b%\u0010\u0015¨\u0006'"}, d2 = {"Lcom/softlabs/network/retrofit/ApiResult$Error;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/softlabs/network/retrofit/ApiResult;", "message", "", "throwable", "", "type", "Lcom/softlabs/network/retrofit/ApiResult$Error$Type;", "apiErrorCode", "", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "code", "hashMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "data", "listMessages", "", "(Ljava/lang/String;Ljava/lang/Throwable;Lcom/softlabs/network/retrofit/ApiResult$Error$Type;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/HashMap;Ljava/lang/Object;Ljava/util/List;)V", "getApiErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCode", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getHashMap", "()Ljava/util/HashMap;", "getListMessages", "()Ljava/util/List;", "getMessage", "()Ljava/lang/String;", "getThrowable", "()Ljava/lang/Throwable;", "getType", "()Lcom/softlabs/network/retrofit/ApiResult$Error$Type;", "getVerificationAuthType", "Type", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error<T> extends ApiResult<T> {
        private final Integer apiErrorCode;
        private final Integer code;
        private final T data;
        private final HashMap<String, String> hashMap;
        private final List<String> listMessages;
        private final String message;
        private final Throwable throwable;
        private final Type type;
        private final Integer verificationAuthType;

        public /* synthetic */ Error(String str, Throwable th, Type type, Integer num, Integer num2, Integer num3, HashMap hashMap, Object obj, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, th, type, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : hashMap, (i & 128) != 0 ? null : obj, (i & 256) != 0 ? null : list);
        }

        public final String getMessage() {
            return this.message;
        }

        public final Throwable getThrowable() {
            return this.throwable;
        }

        public final Type getType() {
            return this.type;
        }

        public final Integer getApiErrorCode() {
            return this.apiErrorCode;
        }

        public final Integer getVerificationAuthType() {
            return this.verificationAuthType;
        }

        public final Integer getCode() {
            return this.code;
        }

        public final HashMap<String, String> getHashMap() {
            return this.hashMap;
        }

        public final T getData() {
            return this.data;
        }

        public final List<String> getListMessages() {
            return this.listMessages;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: ApiResult.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/network/retrofit/ApiResult$Error$Type;", "", "(Ljava/lang/String;I)V", "REQUEST", "SERVER", "UNAUTHORIZED", "FORBIDDEN", "BANNED", "GLOBAL", "UNKNOWN", "CANCELLED", "UN_PROCESSABLE_ENTITY", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes6.dex */
        public static final class Type {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Type[] $VALUES;
            public static final Type REQUEST = new Type("REQUEST", 0);
            public static final Type SERVER = new Type("SERVER", 1);
            public static final Type UNAUTHORIZED = new Type("UNAUTHORIZED", 2);
            public static final Type FORBIDDEN = new Type("FORBIDDEN", 3);
            public static final Type BANNED = new Type("BANNED", 4);
            public static final Type GLOBAL = new Type("GLOBAL", 5);
            public static final Type UNKNOWN = new Type("UNKNOWN", 6);
            public static final Type CANCELLED = new Type("CANCELLED", 7);
            public static final Type UN_PROCESSABLE_ENTITY = new Type("UN_PROCESSABLE_ENTITY", 8);

            private static final /* synthetic */ Type[] $values() {
                return new Type[]{REQUEST, SERVER, UNAUTHORIZED, FORBIDDEN, BANNED, GLOBAL, UNKNOWN, CANCELLED, UN_PROCESSABLE_ENTITY};
            }

            public static EnumEntries<Type> getEntries() {
                return $ENTRIES;
            }

            public static Type valueOf(String str) {
                return (Type) Enum.valueOf(Type.class, str);
            }

            public static Type[] values() {
                return (Type[]) $VALUES.clone();
            }

            private Type(String str, int i) {
            }

            static {
                Type[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String message, Throwable throwable, Type type, Integer num, Integer num2, Integer num3, HashMap<String, String> hashMap, T t, List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Intrinsics.checkNotNullParameter(type, "type");
            this.message = message;
            this.throwable = throwable;
            this.type = type;
            this.apiErrorCode = num;
            this.verificationAuthType = num2;
            this.code = num3;
            this.hashMap = hashMap;
            this.data = t;
            this.listMessages = list;
        }
    }
}
