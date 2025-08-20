package com.softlabs.bet20.architecture.features.fullLeague.domain;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.domain.enums.OutcomeType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDomainModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010'\u001a\u00020\u000eHÆ\u0003JZ\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000eHÖ\u0001J\t\u0010-\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightBetDomainModel;", "", "id", "", "name", "", "type", "Lcom/softlabs/core/domain/enums/OutcomeType;", "marketSpecifiers", FullLeagueRepositoryKt.RELATION_ODDS, "", "diff", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(JLjava/lang/String;Lcom/softlabs/core/domain/enums/OutcomeType;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;I)V", "getActive", "()I", "getDiff", "()Ljava/lang/Boolean;", "setDiff", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getId", "()J", "getMarketSpecifiers", "()Ljava/lang/String;", "getName", "getOdds", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getType", "()Lcom/softlabs/core/domain/enums/OutcomeType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(JLjava/lang/String;Lcom/softlabs/core/domain/enums/OutcomeType;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;I)Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightBetDomainModel;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightBetDomainModel {
    public static final int $stable = 8;
    private final int active;
    private Boolean diff;
    private final long id;
    private final String marketSpecifiers;
    private final String name;
    private final Float odds;
    private final OutcomeType type;

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final OutcomeType component3() {
        return this.type;
    }

    public final String component4() {
        return this.marketSpecifiers;
    }

    public final Float component5() {
        return this.odds;
    }

    public final Boolean component6() {
        return this.diff;
    }

    public final int component7() {
        return this.active;
    }

    public final OutrightBetDomainModel copy(long j, String name, OutcomeType type, String str, Float f, Boolean bool, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new OutrightBetDomainModel(j, name, type, str, f, bool, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightBetDomainModel) {
            OutrightBetDomainModel outrightBetDomainModel = (OutrightBetDomainModel) obj;
            return this.id == outrightBetDomainModel.id && Intrinsics.areEqual(this.name, outrightBetDomainModel.name) && this.type == outrightBetDomainModel.type && Intrinsics.areEqual(this.marketSpecifiers, outrightBetDomainModel.marketSpecifiers) && Intrinsics.areEqual((Object) this.odds, (Object) outrightBetDomainModel.odds) && Intrinsics.areEqual(this.diff, outrightBetDomainModel.diff) && this.active == outrightBetDomainModel.active;
        }
        return false;
    }

    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31;
        String str = this.marketSpecifiers;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.odds;
        int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool = this.diff;
        return ((hashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.active;
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        OutcomeType outcomeType = this.type;
        String str2 = this.marketSpecifiers;
        Float f = this.odds;
        Boolean bool = this.diff;
        int i = this.active;
        return "OutrightBetDomainModel(id=" + j + ", name=" + str + ", type=" + outcomeType + ", marketSpecifiers=" + str2 + ", odds=" + f + ", diff=" + bool + ", active=" + i + ")";
    }

    public OutrightBetDomainModel(long j, String name, OutcomeType type, String str, Float f, Boolean bool, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = j;
        this.name = name;
        this.type = type;
        this.marketSpecifiers = str;
        this.odds = f;
        this.diff = bool;
        this.active = i;
    }

    public /* synthetic */ OutrightBetDomainModel(long j, String str, OutcomeType outcomeType, String str2, Float f, Boolean bool, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, outcomeType, (i2 & 8) != 0 ? null : str2, f, bool, i);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final OutcomeType getType() {
        return this.type;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final Float getOdds() {
        return this.odds;
    }

    public final Boolean getDiff() {
        return this.diff;
    }

    public final void setDiff(Boolean bool) {
        this.diff = bool;
    }

    public final int getActive() {
        return this.active;
    }
}
