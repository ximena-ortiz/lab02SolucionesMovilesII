package com.softlabs.network.model.response.configurations;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigData.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigUser;", "", "responsibleGamingTools", "", "sport", "Lcom/softlabs/network/model/response/configurations/SportConfig;", "(ZLcom/softlabs/network/model/response/configurations/SportConfig;)V", "getResponsibleGamingTools", "()Z", "getSport", "()Lcom/softlabs/network/model/response/configurations/SportConfig;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigUser {
    private final boolean responsibleGamingTools;
    private final SportConfig sport;

    public static /* synthetic */ ConfigUser copy$default(ConfigUser configUser, boolean z, SportConfig sportConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            z = configUser.responsibleGamingTools;
        }
        if ((i & 2) != 0) {
            sportConfig = configUser.sport;
        }
        return configUser.copy(z, sportConfig);
    }

    public final boolean component1() {
        return this.responsibleGamingTools;
    }

    public final SportConfig component2() {
        return this.sport;
    }

    public final ConfigUser copy(boolean z, SportConfig sport) {
        Intrinsics.checkNotNullParameter(sport, "sport");
        return new ConfigUser(z, sport);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigUser) {
            ConfigUser configUser = (ConfigUser) obj;
            return this.responsibleGamingTools == configUser.responsibleGamingTools && Intrinsics.areEqual(this.sport, configUser.sport);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.responsibleGamingTools;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.sport.hashCode();
    }

    public String toString() {
        boolean z = this.responsibleGamingTools;
        SportConfig sportConfig = this.sport;
        return "ConfigUser(responsibleGamingTools=" + z + ", sport=" + sportConfig + ")";
    }

    public ConfigUser(boolean z, SportConfig sport) {
        Intrinsics.checkNotNullParameter(sport, "sport");
        this.responsibleGamingTools = z;
        this.sport = sport;
    }

    public final boolean getResponsibleGamingTools() {
        return this.responsibleGamingTools;
    }

    public final SportConfig getSport() {
        return this.sport;
    }
}
