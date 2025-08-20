package com.softlabs.network.model.response;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.core.domain.enums.ServerResponseStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BaseApiResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BC\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\rJ\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0012J^\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\u0006\u0010'\u001a\u00020\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\f\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "status", "Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "hash", "code", "", "message", "messages", "", "", "data", "(Lcom/softlabs/core/domain/enums/ServerResponseStatus;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getHash", "getMessage", "getMessages", "()Ljava/util/List;", "getStatus", "()Lcom/softlabs/core/domain/enums/ServerResponseStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Lcom/softlabs/core/domain/enums/ServerResponseStatus;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)Lcom/softlabs/network/model/response/BaseApiResponse;", "equals", "", "other", "hashCode", "toString", "tryGetMessage", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BaseApiResponse<T> {
    private final Integer code;
    private final T data;
    private final Object hash;
    private final Object message;
    private final List<String> messages;
    private final ServerResponseStatus status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseApiResponse copy$default(BaseApiResponse baseApiResponse, ServerResponseStatus serverResponseStatus, Object obj, Integer num, Object obj2, List list, Object obj3, int i, Object obj4) {
        if ((i & 1) != 0) {
            serverResponseStatus = baseApiResponse.status;
        }
        if ((i & 2) != 0) {
            obj = baseApiResponse.hash;
        }
        Object obj5 = obj;
        if ((i & 4) != 0) {
            num = baseApiResponse.code;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            obj2 = baseApiResponse.message;
        }
        Object obj6 = obj2;
        List<String> list2 = list;
        if ((i & 16) != 0) {
            list2 = baseApiResponse.messages;
        }
        List list3 = list2;
        T t = obj3;
        if ((i & 32) != 0) {
            t = baseApiResponse.data;
        }
        return baseApiResponse.copy(serverResponseStatus, obj5, num2, obj6, list3, t);
    }

    public final ServerResponseStatus component1() {
        return this.status;
    }

    public final Object component2() {
        return this.hash;
    }

    public final Integer component3() {
        return this.code;
    }

    public final Object component4() {
        return this.message;
    }

    public final List<String> component5() {
        return this.messages;
    }

    public final T component6() {
        return this.data;
    }

    public final BaseApiResponse<T> copy(ServerResponseStatus status, Object obj, Integer num, Object obj2, List<String> messages, T t) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new BaseApiResponse<>(status, obj, num, obj2, messages, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BaseApiResponse) {
            BaseApiResponse baseApiResponse = (BaseApiResponse) obj;
            return this.status == baseApiResponse.status && Intrinsics.areEqual(this.hash, baseApiResponse.hash) && Intrinsics.areEqual(this.code, baseApiResponse.code) && Intrinsics.areEqual(this.message, baseApiResponse.message) && Intrinsics.areEqual(this.messages, baseApiResponse.messages) && Intrinsics.areEqual(this.data, baseApiResponse.data);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.status.hashCode() * 31;
        Object obj = this.hash;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num = this.code;
        int hashCode3 = (hashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj2 = this.message;
        int hashCode4 = (((hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.messages.hashCode()) * 31;
        T t = this.data;
        return hashCode4 + (t != null ? t.hashCode() : 0);
    }

    public String toString() {
        ServerResponseStatus serverResponseStatus = this.status;
        Object obj = this.hash;
        Integer num = this.code;
        Object obj2 = this.message;
        List<String> list = this.messages;
        T t = this.data;
        return "BaseApiResponse(status=" + serverResponseStatus + ", hash=" + obj + ", code=" + num + ", message=" + obj2 + ", messages=" + list + ", data=" + t + ")";
    }

    public BaseApiResponse(ServerResponseStatus status, Object obj, Integer num, Object obj2, List<String> messages, T t) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.status = status;
        this.hash = obj;
        this.code = num;
        this.message = obj2;
        this.messages = messages;
        this.data = t;
    }

    public final ServerResponseStatus getStatus() {
        return this.status;
    }

    public final Object getHash() {
        return this.hash;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final Object getMessage() {
        return this.message;
    }

    public final List<String> getMessages() {
        return this.messages;
    }

    public final T getData() {
        return this.data;
    }

    public final String tryGetMessage() {
        String obj;
        Object obj2 = this.message;
        return (obj2 == null || (obj = obj2.toString()) == null) ? (String) CollectionsKt.first((List<? extends Object>) this.messages) : obj;
    }
}
