package com.softlabs.network.model.response.casino;

import kotlin.Metadata;
/* compiled from: CasinoException.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoException;", "", "code", "", "disabledStatusCode", "apiErrorCode", "(III)V", "getApiErrorCode", "()I", "getCode", "getDisabledStatusCode", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoException {
    private final int apiErrorCode;
    private final int code;
    private final int disabledStatusCode;

    public static /* synthetic */ CasinoException copy$default(CasinoException casinoException, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = casinoException.code;
        }
        if ((i4 & 2) != 0) {
            i2 = casinoException.disabledStatusCode;
        }
        if ((i4 & 4) != 0) {
            i3 = casinoException.apiErrorCode;
        }
        return casinoException.copy(i, i2, i3);
    }

    public final int component1() {
        return this.code;
    }

    public final int component2() {
        return this.disabledStatusCode;
    }

    public final int component3() {
        return this.apiErrorCode;
    }

    public final CasinoException copy(int i, int i2, int i3) {
        return new CasinoException(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoException) {
            CasinoException casinoException = (CasinoException) obj;
            return this.code == casinoException.code && this.disabledStatusCode == casinoException.disabledStatusCode && this.apiErrorCode == casinoException.apiErrorCode;
        }
        return false;
    }

    public int hashCode() {
        return (((this.code * 31) + this.disabledStatusCode) * 31) + this.apiErrorCode;
    }

    public String toString() {
        int i = this.code;
        int i2 = this.disabledStatusCode;
        int i3 = this.apiErrorCode;
        return "CasinoException(code=" + i + ", disabledStatusCode=" + i2 + ", apiErrorCode=" + i3 + ")";
    }

    public CasinoException(int i, int i2, int i3) {
        this.code = i;
        this.disabledStatusCode = i2;
        this.apiErrorCode = i3;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getDisabledStatusCode() {
        return this.disabledStatusCode;
    }

    public final int getApiErrorCode() {
        return this.apiErrorCode;
    }
}
