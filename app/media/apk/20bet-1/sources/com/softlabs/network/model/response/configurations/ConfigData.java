package com.softlabs.network.model.response.configurations;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigData.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigData;", "", "casino", "Lcom/softlabs/network/model/response/configurations/ConfigCasino;", "sportsbook", "Lcom/softlabs/network/model/response/configurations/ConfigSportsbook;", "config", "Lcom/softlabs/network/model/response/configurations/ConfigUser;", "(Lcom/softlabs/network/model/response/configurations/ConfigCasino;Lcom/softlabs/network/model/response/configurations/ConfigSportsbook;Lcom/softlabs/network/model/response/configurations/ConfigUser;)V", "getCasino", "()Lcom/softlabs/network/model/response/configurations/ConfigCasino;", "getConfig", "()Lcom/softlabs/network/model/response/configurations/ConfigUser;", "getSportsbook", "()Lcom/softlabs/network/model/response/configurations/ConfigSportsbook;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigData {
    private final ConfigCasino casino;
    private final ConfigUser config;
    private final ConfigSportsbook sportsbook;

    public static /* synthetic */ ConfigData copy$default(ConfigData configData, ConfigCasino configCasino, ConfigSportsbook configSportsbook, ConfigUser configUser, int i, Object obj) {
        if ((i & 1) != 0) {
            configCasino = configData.casino;
        }
        if ((i & 2) != 0) {
            configSportsbook = configData.sportsbook;
        }
        if ((i & 4) != 0) {
            configUser = configData.config;
        }
        return configData.copy(configCasino, configSportsbook, configUser);
    }

    public final ConfigCasino component1() {
        return this.casino;
    }

    public final ConfigSportsbook component2() {
        return this.sportsbook;
    }

    public final ConfigUser component3() {
        return this.config;
    }

    public final ConfigData copy(ConfigCasino configCasino, ConfigSportsbook configSportsbook, ConfigUser configUser) {
        return new ConfigData(configCasino, configSportsbook, configUser);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigData) {
            ConfigData configData = (ConfigData) obj;
            return Intrinsics.areEqual(this.casino, configData.casino) && Intrinsics.areEqual(this.sportsbook, configData.sportsbook) && Intrinsics.areEqual(this.config, configData.config);
        }
        return false;
    }

    public int hashCode() {
        ConfigCasino configCasino = this.casino;
        int hashCode = (configCasino == null ? 0 : configCasino.hashCode()) * 31;
        ConfigSportsbook configSportsbook = this.sportsbook;
        int hashCode2 = (hashCode + (configSportsbook == null ? 0 : configSportsbook.hashCode())) * 31;
        ConfigUser configUser = this.config;
        return hashCode2 + (configUser != null ? configUser.hashCode() : 0);
    }

    public String toString() {
        ConfigCasino configCasino = this.casino;
        ConfigSportsbook configSportsbook = this.sportsbook;
        ConfigUser configUser = this.config;
        return "ConfigData(casino=" + configCasino + ", sportsbook=" + configSportsbook + ", config=" + configUser + ")";
    }

    public ConfigData(ConfigCasino configCasino, ConfigSportsbook configSportsbook, ConfigUser configUser) {
        this.casino = configCasino;
        this.sportsbook = configSportsbook;
        this.config = configUser;
    }

    public final ConfigCasino getCasino() {
        return this.casino;
    }

    public final ConfigSportsbook getSportsbook() {
        return this.sportsbook;
    }

    public final ConfigUser getConfig() {
        return this.config;
    }
}
