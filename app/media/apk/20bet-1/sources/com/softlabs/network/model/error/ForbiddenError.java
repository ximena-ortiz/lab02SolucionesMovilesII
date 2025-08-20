package com.softlabs.network.model.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForbiddenError.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/error/ForbiddenError;", "", "status", "", "code", "", "message", "apiErrorCode", "disabledStatusCode", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getApiErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCode", "getDisabledStatusCode", "getMessage", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/softlabs/network/model/error/ForbiddenError;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForbiddenError {
    private final Integer apiErrorCode;
    private final Integer code;
    private final Integer disabledStatusCode;
    private final String message;
    private final String status;

    public static /* synthetic */ ForbiddenError copy$default(ForbiddenError forbiddenError, String str, Integer num, String str2, Integer num2, Integer num3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = forbiddenError.status;
        }
        if ((i & 2) != 0) {
            num = forbiddenError.code;
        }
        Integer num4 = num;
        if ((i & 4) != 0) {
            str2 = forbiddenError.message;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            num2 = forbiddenError.apiErrorCode;
        }
        Integer num5 = num2;
        if ((i & 16) != 0) {
            num3 = forbiddenError.disabledStatusCode;
        }
        return forbiddenError.copy(str, num4, str3, num5, num3);
    }

    public final String component1() {
        return this.status;
    }

    public final Integer component2() {
        return this.code;
    }

    public final String component3() {
        return this.message;
    }

    public final Integer component4() {
        return this.apiErrorCode;
    }

    public final Integer component5() {
        return this.disabledStatusCode;
    }

    public final ForbiddenError copy(String str, Integer num, String str2, Integer num2, Integer num3) {
        return new ForbiddenError(str, num, str2, num2, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForbiddenError) {
            ForbiddenError forbiddenError = (ForbiddenError) obj;
            return Intrinsics.areEqual(this.status, forbiddenError.status) && Intrinsics.areEqual(this.code, forbiddenError.code) && Intrinsics.areEqual(this.message, forbiddenError.message) && Intrinsics.areEqual(this.apiErrorCode, forbiddenError.apiErrorCode) && Intrinsics.areEqual(this.disabledStatusCode, forbiddenError.disabledStatusCode);
        }
        return false;
    }

    public int hashCode() {
        String str = this.status;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.code;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.message;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.apiErrorCode;
        int hashCode4 = (hashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.disabledStatusCode;
        return hashCode4 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        String str = this.status;
        Integer num = this.code;
        String str2 = this.message;
        Integer num2 = this.apiErrorCode;
        Integer num3 = this.disabledStatusCode;
        return "ForbiddenError(status=" + str + ", code=" + num + ", message=" + str2 + ", apiErrorCode=" + num2 + ", disabledStatusCode=" + num3 + ")";
    }

    public ForbiddenError(String str, Integer num, String str2, Integer num2, Integer num3) {
        this.status = str;
        this.code = num;
        this.message = str2;
        this.apiErrorCode = num2;
        this.disabledStatusCode = num3;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getApiErrorCode() {
        return this.apiErrorCode;
    }

    public final Integer getDisabledStatusCode() {
        return this.disabledStatusCode;
    }
}
