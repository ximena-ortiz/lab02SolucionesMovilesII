package com.softlabs.network.model.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForbiddenError.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;", "", "apiErrorCode", "", "message", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getApiErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForbiddenErrorExtendedData {
    private final Integer apiErrorCode;
    private final String message;

    public static /* synthetic */ ForbiddenErrorExtendedData copy$default(ForbiddenErrorExtendedData forbiddenErrorExtendedData, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = forbiddenErrorExtendedData.apiErrorCode;
        }
        if ((i & 2) != 0) {
            str = forbiddenErrorExtendedData.message;
        }
        return forbiddenErrorExtendedData.copy(num, str);
    }

    public final Integer component1() {
        return this.apiErrorCode;
    }

    public final String component2() {
        return this.message;
    }

    public final ForbiddenErrorExtendedData copy(Integer num, String str) {
        return new ForbiddenErrorExtendedData(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForbiddenErrorExtendedData) {
            ForbiddenErrorExtendedData forbiddenErrorExtendedData = (ForbiddenErrorExtendedData) obj;
            return Intrinsics.areEqual(this.apiErrorCode, forbiddenErrorExtendedData.apiErrorCode) && Intrinsics.areEqual(this.message, forbiddenErrorExtendedData.message);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.apiErrorCode;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.message;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.apiErrorCode;
        String str = this.message;
        return "ForbiddenErrorExtendedData(apiErrorCode=" + num + ", message=" + str + ")";
    }

    public ForbiddenErrorExtendedData(Integer num, String str) {
        this.apiErrorCode = num;
        this.message = str;
    }

    public final Integer getApiErrorCode() {
        return this.apiErrorCode;
    }

    public final String getMessage() {
        return this.message;
    }
}
