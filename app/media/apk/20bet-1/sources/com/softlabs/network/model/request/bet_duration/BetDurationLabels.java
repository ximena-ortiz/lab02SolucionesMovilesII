package com.softlabs.network.model.request.bet_duration;

import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BetDurationModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/softlabs/network/model/request/bet_duration/BetDurationLabels;", "", "result", "", "country", "sport", "betType", Device.TYPE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBetType", "()Ljava/lang/String;", "getCountry", "getDevice", "getResult", "getSport", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetDurationLabels {
    private final String betType;
    private final String country;
    private final String device;
    private final String result;
    private final String sport;

    public static /* synthetic */ BetDurationLabels copy$default(BetDurationLabels betDurationLabels, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = betDurationLabels.result;
        }
        if ((i & 2) != 0) {
            str2 = betDurationLabels.country;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = betDurationLabels.sport;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = betDurationLabels.betType;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = betDurationLabels.device;
        }
        return betDurationLabels.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.result;
    }

    public final String component2() {
        return this.country;
    }

    public final String component3() {
        return this.sport;
    }

    public final String component4() {
        return this.betType;
    }

    public final String component5() {
        return this.device;
    }

    public final BetDurationLabels copy(String result, String country, String sport, String betType, String device) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(sport, "sport");
        Intrinsics.checkNotNullParameter(betType, "betType");
        Intrinsics.checkNotNullParameter(device, "device");
        return new BetDurationLabels(result, country, sport, betType, device);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetDurationLabels) {
            BetDurationLabels betDurationLabels = (BetDurationLabels) obj;
            return Intrinsics.areEqual(this.result, betDurationLabels.result) && Intrinsics.areEqual(this.country, betDurationLabels.country) && Intrinsics.areEqual(this.sport, betDurationLabels.sport) && Intrinsics.areEqual(this.betType, betDurationLabels.betType) && Intrinsics.areEqual(this.device, betDurationLabels.device);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.result.hashCode() * 31) + this.country.hashCode()) * 31) + this.sport.hashCode()) * 31) + this.betType.hashCode()) * 31) + this.device.hashCode();
    }

    public String toString() {
        String str = this.result;
        String str2 = this.country;
        String str3 = this.sport;
        String str4 = this.betType;
        String str5 = this.device;
        return "BetDurationLabels(result=" + str + ", country=" + str2 + ", sport=" + str3 + ", betType=" + str4 + ", device=" + str5 + ")";
    }

    public BetDurationLabels(String result, String country, String sport, String betType, String device) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(sport, "sport");
        Intrinsics.checkNotNullParameter(betType, "betType");
        Intrinsics.checkNotNullParameter(device, "device");
        this.result = result;
        this.country = country;
        this.sport = sport;
        this.betType = betType;
        this.device = device;
    }

    public /* synthetic */ BetDurationLabels(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? "Android application" : str5);
    }

    public final String getResult() {
        return this.result;
    }

    public final String getCountry() {
        return this.country;
    }

    public final String getSport() {
        return this.sport;
    }

    public final String getBetType() {
        return this.betType;
    }

    public final String getDevice() {
        return this.device;
    }
}
