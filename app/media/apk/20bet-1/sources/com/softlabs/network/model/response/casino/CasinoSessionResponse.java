package com.softlabs.network.model.response.casino;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoSessionResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoSessionResponse;", "", "launchOptions", "Lcom/softlabs/network/model/response/casino/LaunchOptions;", "gameLaunchUrl", "", "(Lcom/softlabs/network/model/response/casino/LaunchOptions;Ljava/lang/String;)V", "getGameLaunchUrl", "()Ljava/lang/String;", "getLaunchOptions", "()Lcom/softlabs/network/model/response/casino/LaunchOptions;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoSessionResponse {
    private final String gameLaunchUrl;
    @SerializedName("launch_options")
    private final LaunchOptions launchOptions;

    public static /* synthetic */ CasinoSessionResponse copy$default(CasinoSessionResponse casinoSessionResponse, LaunchOptions launchOptions, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            launchOptions = casinoSessionResponse.launchOptions;
        }
        if ((i & 2) != 0) {
            str = casinoSessionResponse.gameLaunchUrl;
        }
        return casinoSessionResponse.copy(launchOptions, str);
    }

    public final LaunchOptions component1() {
        return this.launchOptions;
    }

    public final String component2() {
        return this.gameLaunchUrl;
    }

    public final CasinoSessionResponse copy(LaunchOptions launchOptions, String gameLaunchUrl) {
        Intrinsics.checkNotNullParameter(launchOptions, "launchOptions");
        Intrinsics.checkNotNullParameter(gameLaunchUrl, "gameLaunchUrl");
        return new CasinoSessionResponse(launchOptions, gameLaunchUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoSessionResponse) {
            CasinoSessionResponse casinoSessionResponse = (CasinoSessionResponse) obj;
            return Intrinsics.areEqual(this.launchOptions, casinoSessionResponse.launchOptions) && Intrinsics.areEqual(this.gameLaunchUrl, casinoSessionResponse.gameLaunchUrl);
        }
        return false;
    }

    public int hashCode() {
        return (this.launchOptions.hashCode() * 31) + this.gameLaunchUrl.hashCode();
    }

    public String toString() {
        LaunchOptions launchOptions = this.launchOptions;
        String str = this.gameLaunchUrl;
        return "CasinoSessionResponse(launchOptions=" + launchOptions + ", gameLaunchUrl=" + str + ")";
    }

    public CasinoSessionResponse(LaunchOptions launchOptions, String gameLaunchUrl) {
        Intrinsics.checkNotNullParameter(launchOptions, "launchOptions");
        Intrinsics.checkNotNullParameter(gameLaunchUrl, "gameLaunchUrl");
        this.launchOptions = launchOptions;
        this.gameLaunchUrl = gameLaunchUrl;
    }

    public final LaunchOptions getLaunchOptions() {
        return this.launchOptions;
    }

    public final String getGameLaunchUrl() {
        return this.gameLaunchUrl;
    }
}
