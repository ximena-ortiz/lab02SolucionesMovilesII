package com.softlabs.network.model.response.configurations;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.core.domain.enums.OddsFormatType;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ConfigSportsbook.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001BY\u00120\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ1\u0010\u0017\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u000bHÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\rHÆ\u0003J]\u0010\u001b\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R9\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/softlabs/network/model/response/configurations/ConfigSportsbook;", "", "fastAmounts", "Ljava/util/HashMap;", "", "", "", "Lkotlin/collections/HashMap;", FirebaseAnalytics.Param.COUPON, "Lcom/softlabs/network/model/response/configurations/ConfigCoupon;", "broadCastsEnabled", "", "oddsFormat", "Lcom/softlabs/core/domain/enums/OddsFormatType;", "(Ljava/util/HashMap;Lcom/softlabs/network/model/response/configurations/ConfigCoupon;ZLcom/softlabs/core/domain/enums/OddsFormatType;)V", "getBroadCastsEnabled", "()Z", "getCoupon", "()Lcom/softlabs/network/model/response/configurations/ConfigCoupon;", "getFastAmounts", "()Ljava/util/HashMap;", "getOddsFormat", "()Lcom/softlabs/core/domain/enums/OddsFormatType;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ConfigSportsbook {
    private final boolean broadCastsEnabled;
    private final ConfigCoupon coupon;
    private final HashMap<String, List<Integer>> fastAmounts;
    private final OddsFormatType oddsFormat;

    public ConfigSportsbook() {
        this(null, null, false, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConfigSportsbook copy$default(ConfigSportsbook configSportsbook, HashMap hashMap, ConfigCoupon configCoupon, boolean z, OddsFormatType oddsFormatType, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = configSportsbook.fastAmounts;
        }
        if ((i & 2) != 0) {
            configCoupon = configSportsbook.coupon;
        }
        if ((i & 4) != 0) {
            z = configSportsbook.broadCastsEnabled;
        }
        if ((i & 8) != 0) {
            oddsFormatType = configSportsbook.oddsFormat;
        }
        return configSportsbook.copy(hashMap, configCoupon, z, oddsFormatType);
    }

    public final HashMap<String, List<Integer>> component1() {
        return this.fastAmounts;
    }

    public final ConfigCoupon component2() {
        return this.coupon;
    }

    public final boolean component3() {
        return this.broadCastsEnabled;
    }

    public final OddsFormatType component4() {
        return this.oddsFormat;
    }

    public final ConfigSportsbook copy(HashMap<String, List<Integer>> fastAmounts, ConfigCoupon configCoupon, boolean z, OddsFormatType oddsFormatType) {
        Intrinsics.checkNotNullParameter(fastAmounts, "fastAmounts");
        return new ConfigSportsbook(fastAmounts, configCoupon, z, oddsFormatType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConfigSportsbook) {
            ConfigSportsbook configSportsbook = (ConfigSportsbook) obj;
            return Intrinsics.areEqual(this.fastAmounts, configSportsbook.fastAmounts) && Intrinsics.areEqual(this.coupon, configSportsbook.coupon) && this.broadCastsEnabled == configSportsbook.broadCastsEnabled && this.oddsFormat == configSportsbook.oddsFormat;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.fastAmounts.hashCode() * 31;
        ConfigCoupon configCoupon = this.coupon;
        int hashCode2 = (hashCode + (configCoupon == null ? 0 : configCoupon.hashCode())) * 31;
        boolean z = this.broadCastsEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode2 + i) * 31;
        OddsFormatType oddsFormatType = this.oddsFormat;
        return i2 + (oddsFormatType != null ? oddsFormatType.hashCode() : 0);
    }

    public String toString() {
        HashMap<String, List<Integer>> hashMap = this.fastAmounts;
        ConfigCoupon configCoupon = this.coupon;
        boolean z = this.broadCastsEnabled;
        OddsFormatType oddsFormatType = this.oddsFormat;
        return "ConfigSportsbook(fastAmounts=" + hashMap + ", coupon=" + configCoupon + ", broadCastsEnabled=" + z + ", oddsFormat=" + oddsFormatType + ")";
    }

    public ConfigSportsbook(HashMap<String, List<Integer>> fastAmounts, ConfigCoupon configCoupon, boolean z, OddsFormatType oddsFormatType) {
        Intrinsics.checkNotNullParameter(fastAmounts, "fastAmounts");
        this.fastAmounts = fastAmounts;
        this.coupon = configCoupon;
        this.broadCastsEnabled = z;
        this.oddsFormat = oddsFormatType;
    }

    public /* synthetic */ ConfigSportsbook(HashMap hashMap, ConfigCoupon configCoupon, boolean z, OddsFormatType oddsFormatType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new HashMap() : hashMap, (i & 2) != 0 ? null : configCoupon, (i & 4) != 0 ? true : z, (i & 8) != 0 ? null : oddsFormatType);
    }

    public final HashMap<String, List<Integer>> getFastAmounts() {
        return this.fastAmounts;
    }

    public final ConfigCoupon getCoupon() {
        return this.coupon;
    }

    public final boolean getBroadCastsEnabled() {
        return this.broadCastsEnabled;
    }

    public final OddsFormatType getOddsFormat() {
        return this.oddsFormat;
    }
}
