package com.softlabs.network.model.response.configurations;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigData.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/configurations/SportConfig;", "", "betSharingEnabled", "", "racing", "Lcom/softlabs/network/model/response/configurations/RacingConfig;", "(ZLcom/softlabs/network/model/response/configurations/RacingConfig;)V", "getBetSharingEnabled", "()Z", "getRacing", "()Lcom/softlabs/network/model/response/configurations/RacingConfig;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportConfig {
    private final boolean betSharingEnabled;
    private final RacingConfig racing;

    public static /* synthetic */ SportConfig copy$default(SportConfig sportConfig, boolean z, RacingConfig racingConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sportConfig.betSharingEnabled;
        }
        if ((i & 2) != 0) {
            racingConfig = sportConfig.racing;
        }
        return sportConfig.copy(z, racingConfig);
    }

    public final boolean component1() {
        return this.betSharingEnabled;
    }

    public final RacingConfig component2() {
        return this.racing;
    }

    public final SportConfig copy(boolean z, RacingConfig racing) {
        Intrinsics.checkNotNullParameter(racing, "racing");
        return new SportConfig(z, racing);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportConfig) {
            SportConfig sportConfig = (SportConfig) obj;
            return this.betSharingEnabled == sportConfig.betSharingEnabled && Intrinsics.areEqual(this.racing, sportConfig.racing);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.betSharingEnabled;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.racing.hashCode();
    }

    public String toString() {
        boolean z = this.betSharingEnabled;
        RacingConfig racingConfig = this.racing;
        return "SportConfig(betSharingEnabled=" + z + ", racing=" + racingConfig + ")";
    }

    public SportConfig(boolean z, RacingConfig racing) {
        Intrinsics.checkNotNullParameter(racing, "racing");
        this.betSharingEnabled = z;
        this.racing = racing;
    }

    public final boolean getBetSharingEnabled() {
        return this.betSharingEnabled;
    }

    public final RacingConfig getRacing() {
        return this.racing;
    }
}
