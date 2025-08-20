package com.softlabs.network.model.response.configurations;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigData.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u0002\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/response/configurations/RacingConfig;", "", "isRacingEnabled", "", "latrobetSessionApiUrl", "", "companyName", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "getCompanyName", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLatrobetSessionApiUrl", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/softlabs/network/model/response/configurations/RacingConfig;", "equals", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RacingConfig {
    private final String companyName;
    @SerializedName("racingEnabled")
    private final Boolean isRacingEnabled;
    private final String latrobetSessionApiUrl;

    public RacingConfig() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ RacingConfig copy$default(RacingConfig racingConfig, Boolean bool, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = racingConfig.isRacingEnabled;
        }
        if ((i & 2) != 0) {
            str = racingConfig.latrobetSessionApiUrl;
        }
        if ((i & 4) != 0) {
            str2 = racingConfig.companyName;
        }
        return racingConfig.copy(bool, str, str2);
    }

    public final Boolean component1() {
        return this.isRacingEnabled;
    }

    public final String component2() {
        return this.latrobetSessionApiUrl;
    }

    public final String component3() {
        return this.companyName;
    }

    public final RacingConfig copy(Boolean bool, String str, String str2) {
        return new RacingConfig(bool, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RacingConfig) {
            RacingConfig racingConfig = (RacingConfig) obj;
            return Intrinsics.areEqual(this.isRacingEnabled, racingConfig.isRacingEnabled) && Intrinsics.areEqual(this.latrobetSessionApiUrl, racingConfig.latrobetSessionApiUrl) && Intrinsics.areEqual(this.companyName, racingConfig.companyName);
        }
        return false;
    }

    public int hashCode() {
        Boolean bool = this.isRacingEnabled;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.latrobetSessionApiUrl;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.companyName;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        Boolean bool = this.isRacingEnabled;
        String str = this.latrobetSessionApiUrl;
        String str2 = this.companyName;
        return "RacingConfig(isRacingEnabled=" + bool + ", latrobetSessionApiUrl=" + str + ", companyName=" + str2 + ")";
    }

    public RacingConfig(Boolean bool, String str, String str2) {
        this.isRacingEnabled = bool;
        this.latrobetSessionApiUrl = str;
        this.companyName = str2;
    }

    public /* synthetic */ RacingConfig(Boolean bool, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : bool, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }

    public final Boolean isRacingEnabled() {
        return this.isRacingEnabled;
    }

    public final String getLatrobetSessionApiUrl() {
        return this.latrobetSessionApiUrl;
    }

    public final String getCompanyName() {
        return this.companyName;
    }
}
