package com.softlabs.network.model.response.full_league;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.domain.enums.OutcomeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDataModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010%\u001a\u00020\fHÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003JZ\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006-"}, d2 = {"Lcom/softlabs/network/model/response/full_league/OutrightOutcome;", "", "vendorOutcomeId", "", "id", "", FullLeagueRepositoryKt.RELATION_ODDS, "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "team", "type", "Lcom/softlabs/core/domain/enums/OutcomeType;", "isBet", "", "(Ljava/lang/String;JLjava/lang/Float;ILjava/lang/Object;Lcom/softlabs/core/domain/enums/OutcomeType;Z)V", "getActive", "()I", "getId", "()J", "()Z", "setBet", "(Z)V", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getTeam", "()Ljava/lang/Object;", "getType", "()Lcom/softlabs/core/domain/enums/OutcomeType;", "getVendorOutcomeId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;JLjava/lang/Float;ILjava/lang/Object;Lcom/softlabs/core/domain/enums/OutcomeType;Z)Lcom/softlabs/network/model/response/full_league/OutrightOutcome;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightOutcome {
    private final int active;
    private final long id;
    private boolean isBet;
    private final Float odds;
    private final Object team;
    private final OutcomeType type;
    private final String vendorOutcomeId;

    public final String component1() {
        return this.vendorOutcomeId;
    }

    public final long component2() {
        return this.id;
    }

    public final Float component3() {
        return this.odds;
    }

    public final int component4() {
        return this.active;
    }

    public final Object component5() {
        return this.team;
    }

    public final OutcomeType component6() {
        return this.type;
    }

    public final boolean component7() {
        return this.isBet;
    }

    public final OutrightOutcome copy(String str, long j, Float f, int i, Object obj, OutcomeType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new OutrightOutcome(str, j, f, i, obj, type, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightOutcome) {
            OutrightOutcome outrightOutcome = (OutrightOutcome) obj;
            return Intrinsics.areEqual(this.vendorOutcomeId, outrightOutcome.vendorOutcomeId) && this.id == outrightOutcome.id && Intrinsics.areEqual((Object) this.odds, (Object) outrightOutcome.odds) && this.active == outrightOutcome.active && Intrinsics.areEqual(this.team, outrightOutcome.team) && this.type == outrightOutcome.type && this.isBet == outrightOutcome.isBet;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        String str = this.vendorOutcomeId;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.id)) * 31;
        Float f = this.odds;
        int hashCode2 = (((hashCode + (f == null ? 0 : f.hashCode())) * 31) + this.active) * 31;
        Object obj = this.team;
        int hashCode3 = (((hashCode2 + (obj != null ? obj.hashCode() : 0)) * 31) + this.type.hashCode()) * 31;
        boolean z = this.isBet;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode3 + i;
    }

    public String toString() {
        String str = this.vendorOutcomeId;
        long j = this.id;
        Float f = this.odds;
        int i = this.active;
        Object obj = this.team;
        OutcomeType outcomeType = this.type;
        boolean z = this.isBet;
        return "OutrightOutcome(vendorOutcomeId=" + str + ", id=" + j + ", odds=" + f + ", active=" + i + ", team=" + obj + ", type=" + outcomeType + ", isBet=" + z + ")";
    }

    public OutrightOutcome(String str, long j, Float f, int i, Object obj, OutcomeType type, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.vendorOutcomeId = str;
        this.id = j;
        this.odds = f;
        this.active = i;
        this.team = obj;
        this.type = type;
        this.isBet = z;
    }

    public /* synthetic */ OutrightOutcome(String str, long j, Float f, int i, Object obj, OutcomeType outcomeType, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, j, f, i, obj, outcomeType, (i2 & 64) != 0 ? false : z);
    }

    public final String getVendorOutcomeId() {
        return this.vendorOutcomeId;
    }

    public final long getId() {
        return this.id;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final int getActive() {
        return this.active;
    }

    public final Object getTeam() {
        return this.team;
    }

    public final OutcomeType getType() {
        return this.type;
    }

    public final boolean isBet() {
        return this.isBet;
    }

    public final void setBet(boolean z) {
        this.isBet = z;
    }
}
