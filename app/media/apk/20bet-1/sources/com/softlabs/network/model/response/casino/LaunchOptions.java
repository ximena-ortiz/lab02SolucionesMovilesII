package com.softlabs.network.model.response.casino;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoSessionResponse.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/model/response/casino/LaunchOptions;", "", "gameUrl", "", "strategy", "(Ljava/lang/String;Ljava/lang/String;)V", "getGameUrl", "()Ljava/lang/String;", "getStrategy", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LaunchOptions {
    @SerializedName("game_url")
    private final String gameUrl;
    private final String strategy;

    public static /* synthetic */ LaunchOptions copy$default(LaunchOptions launchOptions, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = launchOptions.gameUrl;
        }
        if ((i & 2) != 0) {
            str2 = launchOptions.strategy;
        }
        return launchOptions.copy(str, str2);
    }

    public final String component1() {
        return this.gameUrl;
    }

    public final String component2() {
        return this.strategy;
    }

    public final LaunchOptions copy(String gameUrl, String strategy) {
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new LaunchOptions(gameUrl, strategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LaunchOptions) {
            LaunchOptions launchOptions = (LaunchOptions) obj;
            return Intrinsics.areEqual(this.gameUrl, launchOptions.gameUrl) && Intrinsics.areEqual(this.strategy, launchOptions.strategy);
        }
        return false;
    }

    public int hashCode() {
        return (this.gameUrl.hashCode() * 31) + this.strategy.hashCode();
    }

    public String toString() {
        String str = this.gameUrl;
        String str2 = this.strategy;
        return "LaunchOptions(gameUrl=" + str + ", strategy=" + str2 + ")";
    }

    public LaunchOptions(String gameUrl, String strategy) {
        Intrinsics.checkNotNullParameter(gameUrl, "gameUrl");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.gameUrl = gameUrl;
        this.strategy = strategy;
    }

    public final String getGameUrl() {
        return this.gameUrl;
    }

    public final String getStrategy() {
        return this.strategy;
    }
}
