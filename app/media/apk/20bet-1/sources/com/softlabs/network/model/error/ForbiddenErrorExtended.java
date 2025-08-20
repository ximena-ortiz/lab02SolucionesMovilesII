package com.softlabs.network.model.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForbiddenError.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/network/model/error/ForbiddenErrorExtended;", "", "code", "", "data", "Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;", "(Ljava/lang/Integer;Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;)V", "getCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getData", "()Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;", "component1", "component2", "copy", "(Ljava/lang/Integer;Lcom/softlabs/network/model/error/ForbiddenErrorExtendedData;)Lcom/softlabs/network/model/error/ForbiddenErrorExtended;", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForbiddenErrorExtended {
    private final Integer code;
    private final ForbiddenErrorExtendedData data;

    public static /* synthetic */ ForbiddenErrorExtended copy$default(ForbiddenErrorExtended forbiddenErrorExtended, Integer num, ForbiddenErrorExtendedData forbiddenErrorExtendedData, int i, Object obj) {
        if ((i & 1) != 0) {
            num = forbiddenErrorExtended.code;
        }
        if ((i & 2) != 0) {
            forbiddenErrorExtendedData = forbiddenErrorExtended.data;
        }
        return forbiddenErrorExtended.copy(num, forbiddenErrorExtendedData);
    }

    public final Integer component1() {
        return this.code;
    }

    public final ForbiddenErrorExtendedData component2() {
        return this.data;
    }

    public final ForbiddenErrorExtended copy(Integer num, ForbiddenErrorExtendedData forbiddenErrorExtendedData) {
        return new ForbiddenErrorExtended(num, forbiddenErrorExtendedData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForbiddenErrorExtended) {
            ForbiddenErrorExtended forbiddenErrorExtended = (ForbiddenErrorExtended) obj;
            return Intrinsics.areEqual(this.code, forbiddenErrorExtended.code) && Intrinsics.areEqual(this.data, forbiddenErrorExtended.data);
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.code;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        ForbiddenErrorExtendedData forbiddenErrorExtendedData = this.data;
        return hashCode + (forbiddenErrorExtendedData != null ? forbiddenErrorExtendedData.hashCode() : 0);
    }

    public String toString() {
        Integer num = this.code;
        ForbiddenErrorExtendedData forbiddenErrorExtendedData = this.data;
        return "ForbiddenErrorExtended(code=" + num + ", data=" + forbiddenErrorExtendedData + ")";
    }

    public ForbiddenErrorExtended(Integer num, ForbiddenErrorExtendedData forbiddenErrorExtendedData) {
        this.code = num;
        this.data = forbiddenErrorExtendedData;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final ForbiddenErrorExtendedData getData() {
        return this.data;
    }
}
