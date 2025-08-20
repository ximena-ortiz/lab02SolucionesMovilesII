package com.softlabs.bet20.architecture.core.network;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BaseResponse.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\nHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\u0011J`\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "status", "", "hash", "code", "", "message", "messages", "", "data", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getHash", "getMessage", "getMessages", "()Ljava/util/List;", "getStatus", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Integer;Ljava/lang/Object;Ljava/util/List;Ljava/lang/Object;)Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BaseResponse<T> {
    public static final int $stable = 8;
    private final Integer code;
    private final T data;
    private final Object hash;
    private final Object message;
    private final List<String> messages;
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BaseResponse copy$default(BaseResponse baseResponse, String str, Object obj, Integer num, Object obj2, List list, Object obj3, int i, Object obj4) {
        if ((i & 1) != 0) {
            str = baseResponse.status;
        }
        if ((i & 2) != 0) {
            obj = baseResponse.hash;
        }
        Object obj5 = obj;
        if ((i & 4) != 0) {
            num = baseResponse.code;
        }
        Integer num2 = num;
        if ((i & 8) != 0) {
            obj2 = baseResponse.message;
        }
        Object obj6 = obj2;
        List<String> list2 = list;
        if ((i & 16) != 0) {
            list2 = baseResponse.messages;
        }
        List list3 = list2;
        T t = obj3;
        if ((i & 32) != 0) {
            t = baseResponse.data;
        }
        return baseResponse.copy(str, obj5, num2, obj6, list3, t);
    }

    public final String component1() {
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

    public final BaseResponse<T> copy(String str, Object obj, Integer num, Object obj2, List<String> messages, T t) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        return new BaseResponse<>(str, obj, num, obj2, messages, t);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BaseResponse) {
            BaseResponse baseResponse = (BaseResponse) obj;
            return Intrinsics.areEqual(this.status, baseResponse.status) && Intrinsics.areEqual(this.hash, baseResponse.hash) && Intrinsics.areEqual(this.code, baseResponse.code) && Intrinsics.areEqual(this.message, baseResponse.message) && Intrinsics.areEqual(this.messages, baseResponse.messages) && Intrinsics.areEqual(this.data, baseResponse.data);
        }
        return false;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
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
        String str = this.status;
        Object obj = this.hash;
        Integer num = this.code;
        Object obj2 = this.message;
        List<String> list = this.messages;
        T t = this.data;
        return "BaseResponse(status=" + str + ", hash=" + obj + ", code=" + num + ", message=" + obj2 + ", messages=" + list + ", data=" + t + ")";
    }

    public BaseResponse(String str, Object obj, Integer num, Object obj2, List<String> messages, T t) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.status = str;
        this.hash = obj;
        this.code = num;
        this.message = obj2;
        this.messages = messages;
        this.data = t;
    }

    public final String getStatus() {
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
}
