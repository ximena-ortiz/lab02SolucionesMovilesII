package com.softlabs.network.model.request.casino;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoSessionRequest.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;", "", "data", "Lcom/softlabs/network/model/request/casino/CasinoSessionRequestData;", "(Lcom/softlabs/network/model/request/casino/CasinoSessionRequestData;)V", "getData", "()Lcom/softlabs/network/model/request/casino/CasinoSessionRequestData;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoSessionRequest {
    private final CasinoSessionRequestData data;

    public static /* synthetic */ CasinoSessionRequest copy$default(CasinoSessionRequest casinoSessionRequest, CasinoSessionRequestData casinoSessionRequestData, int i, Object obj) {
        if ((i & 1) != 0) {
            casinoSessionRequestData = casinoSessionRequest.data;
        }
        return casinoSessionRequest.copy(casinoSessionRequestData);
    }

    public final CasinoSessionRequestData component1() {
        return this.data;
    }

    public final CasinoSessionRequest copy(CasinoSessionRequestData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new CasinoSessionRequest(data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CasinoSessionRequest) && Intrinsics.areEqual(this.data, ((CasinoSessionRequest) obj).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        CasinoSessionRequestData casinoSessionRequestData = this.data;
        return "CasinoSessionRequest(data=" + casinoSessionRequestData + ")";
    }

    public CasinoSessionRequest(CasinoSessionRequestData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
    }

    public final CasinoSessionRequestData getData() {
        return this.data;
    }
}
