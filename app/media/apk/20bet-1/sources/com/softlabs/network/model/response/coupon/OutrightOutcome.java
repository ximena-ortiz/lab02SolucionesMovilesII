package com.softlabs.network.model.response.coupon;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000f\u001a\u00020\r¢\u0006\u0002\u0010\u0010J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010'\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010(\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010)\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003Jt\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000f\u001a\u00020\rHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\rHÖ\u0001J\t\u00100\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0014R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00061"}, d2 = {"Lcom/softlabs/network/model/response/coupon/OutrightOutcome;", "", "isPlayer", "", "playerVendorId", "vendorOutcomeId", "", "outcomeId", "", FullLeagueRepositoryKt.RELATION_ODDS, "", "probabilities", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "team", "type", "(ZLjava/lang/Object;Ljava/lang/String;JLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Object;I)V", "getActive", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Z", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getOutcomeId", "()J", "getPlayerVendorId", "()Ljava/lang/Object;", "getProbabilities", "getTeam", "getType", "()I", "getVendorOutcomeId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(ZLjava/lang/Object;Ljava/lang/String;JLjava/lang/Float;Ljava/lang/Float;Ljava/lang/Integer;Ljava/lang/Object;I)Lcom/softlabs/network/model/response/coupon/OutrightOutcome;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightOutcome {
    private final Integer active;
    @SerializedName("player")
    private final boolean isPlayer;
    private final Float odds;
    @SerializedName("id")
    private final long outcomeId;
    private final Object playerVendorId;
    private final Float probabilities;
    private final Object team;
    private final int type;
    private final String vendorOutcomeId;

    public final boolean component1() {
        return this.isPlayer;
    }

    public final Object component2() {
        return this.playerVendorId;
    }

    public final String component3() {
        return this.vendorOutcomeId;
    }

    public final long component4() {
        return this.outcomeId;
    }

    public final Float component5() {
        return this.odds;
    }

    public final Float component6() {
        return this.probabilities;
    }

    public final Integer component7() {
        return this.active;
    }

    public final Object component8() {
        return this.team;
    }

    public final int component9() {
        return this.type;
    }

    public final OutrightOutcome copy(boolean z, Object obj, String str, long j, Float f, Float f2, Integer num, Object obj2, int i) {
        return new OutrightOutcome(z, obj, str, j, f, f2, num, obj2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightOutcome) {
            OutrightOutcome outrightOutcome = (OutrightOutcome) obj;
            return this.isPlayer == outrightOutcome.isPlayer && Intrinsics.areEqual(this.playerVendorId, outrightOutcome.playerVendorId) && Intrinsics.areEqual(this.vendorOutcomeId, outrightOutcome.vendorOutcomeId) && this.outcomeId == outrightOutcome.outcomeId && Intrinsics.areEqual((Object) this.odds, (Object) outrightOutcome.odds) && Intrinsics.areEqual((Object) this.probabilities, (Object) outrightOutcome.probabilities) && Intrinsics.areEqual(this.active, outrightOutcome.active) && Intrinsics.areEqual(this.team, outrightOutcome.team) && this.type == outrightOutcome.type;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    public int hashCode() {
        boolean z = this.isPlayer;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        Object obj = this.playerVendorId;
        int hashCode = (i + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.vendorOutcomeId;
        int hashCode2 = (((hashCode + (str == null ? 0 : str.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31;
        Float f = this.odds;
        int hashCode3 = (hashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.probabilities;
        int hashCode4 = (hashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.active;
        int hashCode5 = (hashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Object obj2 = this.team;
        return ((hashCode5 + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.type;
    }

    public String toString() {
        boolean z = this.isPlayer;
        Object obj = this.playerVendorId;
        String str = this.vendorOutcomeId;
        long j = this.outcomeId;
        Float f = this.odds;
        Float f2 = this.probabilities;
        Integer num = this.active;
        Object obj2 = this.team;
        int i = this.type;
        return "OutrightOutcome(isPlayer=" + z + ", playerVendorId=" + obj + ", vendorOutcomeId=" + str + ", outcomeId=" + j + ", odds=" + f + ", probabilities=" + f2 + ", active=" + num + ", team=" + obj2 + ", type=" + i + ")";
    }

    public OutrightOutcome(boolean z, Object obj, String str, long j, Float f, Float f2, Integer num, Object obj2, int i) {
        this.isPlayer = z;
        this.playerVendorId = obj;
        this.vendorOutcomeId = str;
        this.outcomeId = j;
        this.odds = f;
        this.probabilities = f2;
        this.active = num;
        this.team = obj2;
        this.type = i;
    }

    public /* synthetic */ OutrightOutcome(boolean z, Object obj, String str, long j, Float f, Float f2, Integer num, Object obj2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, obj, (i2 & 4) != 0 ? null : str, j, f, f2, num, obj2, i);
    }

    public final boolean isPlayer() {
        return this.isPlayer;
    }

    public final Object getPlayerVendorId() {
        return this.playerVendorId;
    }

    public final String getVendorOutcomeId() {
        return this.vendorOutcomeId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final Float getProbabilities() {
        return this.probabilities;
    }

    public final Integer getActive() {
        return this.active;
    }

    public final Object getTeam() {
        return this.team;
    }

    public final int getType() {
        return this.type;
    }
}
