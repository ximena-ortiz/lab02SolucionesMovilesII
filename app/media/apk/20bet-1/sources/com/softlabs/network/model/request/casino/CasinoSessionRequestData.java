package com.softlabs.network.model.request.casino;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoSessionRequest.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/request/casino/CasinoSessionRequestData;", "", "gameIdentifier", "", "returnUrl", "depositUrl", CasinoConstantsKt.MOBILE_SORT_TYPE, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDepositUrl", "()Ljava/lang/String;", "getGameIdentifier", "getMobile", "()Z", "getReturnUrl", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoSessionRequestData {
    @SerializedName("deposit_url")
    private final String depositUrl;
    @SerializedName("game_identifier")
    private final String gameIdentifier;
    private final boolean mobile;
    @SerializedName("return_url")
    private final String returnUrl;

    public static /* synthetic */ CasinoSessionRequestData copy$default(CasinoSessionRequestData casinoSessionRequestData, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = casinoSessionRequestData.gameIdentifier;
        }
        if ((i & 2) != 0) {
            str2 = casinoSessionRequestData.returnUrl;
        }
        if ((i & 4) != 0) {
            str3 = casinoSessionRequestData.depositUrl;
        }
        if ((i & 8) != 0) {
            z = casinoSessionRequestData.mobile;
        }
        return casinoSessionRequestData.copy(str, str2, str3, z);
    }

    public final String component1() {
        return this.gameIdentifier;
    }

    public final String component2() {
        return this.returnUrl;
    }

    public final String component3() {
        return this.depositUrl;
    }

    public final boolean component4() {
        return this.mobile;
    }

    public final CasinoSessionRequestData copy(String gameIdentifier, String returnUrl, String depositUrl, boolean z) {
        Intrinsics.checkNotNullParameter(gameIdentifier, "gameIdentifier");
        Intrinsics.checkNotNullParameter(returnUrl, "returnUrl");
        Intrinsics.checkNotNullParameter(depositUrl, "depositUrl");
        return new CasinoSessionRequestData(gameIdentifier, returnUrl, depositUrl, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoSessionRequestData) {
            CasinoSessionRequestData casinoSessionRequestData = (CasinoSessionRequestData) obj;
            return Intrinsics.areEqual(this.gameIdentifier, casinoSessionRequestData.gameIdentifier) && Intrinsics.areEqual(this.returnUrl, casinoSessionRequestData.returnUrl) && Intrinsics.areEqual(this.depositUrl, casinoSessionRequestData.depositUrl) && this.mobile == casinoSessionRequestData.mobile;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.gameIdentifier.hashCode() * 31) + this.returnUrl.hashCode()) * 31) + this.depositUrl.hashCode()) * 31;
        boolean z = this.mobile;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        String str = this.gameIdentifier;
        String str2 = this.returnUrl;
        String str3 = this.depositUrl;
        boolean z = this.mobile;
        return "CasinoSessionRequestData(gameIdentifier=" + str + ", returnUrl=" + str2 + ", depositUrl=" + str3 + ", mobile=" + z + ")";
    }

    public CasinoSessionRequestData(String gameIdentifier, String returnUrl, String depositUrl, boolean z) {
        Intrinsics.checkNotNullParameter(gameIdentifier, "gameIdentifier");
        Intrinsics.checkNotNullParameter(returnUrl, "returnUrl");
        Intrinsics.checkNotNullParameter(depositUrl, "depositUrl");
        this.gameIdentifier = gameIdentifier;
        this.returnUrl = returnUrl;
        this.depositUrl = depositUrl;
        this.mobile = z;
    }

    public final String getGameIdentifier() {
        return this.gameIdentifier;
    }

    public final String getReturnUrl() {
        return this.returnUrl;
    }

    public final String getDepositUrl() {
        return this.depositUrl;
    }

    public final boolean getMobile() {
        return this.mobile;
    }
}
