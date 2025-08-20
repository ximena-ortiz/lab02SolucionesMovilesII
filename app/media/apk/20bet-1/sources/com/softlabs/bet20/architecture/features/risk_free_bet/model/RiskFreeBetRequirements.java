package com.softlabs.bet20.architecture.features.risk_free_bet.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RiskFreeBetRequirements.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003JI\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetRequirements;", "Ljava/io/Serializable;", "sportRequirements", "", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetSportRequirement;", "leagueRequirements", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetLeagueRequirement;", "eventRequirements", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetEventRequirement;", "betRequirements", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetBetRequirement;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBetRequirements", "()Ljava/util/List;", "getEventRequirements", "getLeagueRequirements", "getSportRequirements", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RiskFreeBetRequirements implements Serializable {
    public static final int $stable = 8;
    private final List<RiskFreeBetBetRequirement> betRequirements;
    private final List<RiskFreeBetEventRequirement> eventRequirements;
    private final List<RiskFreeBetLeagueRequirement> leagueRequirements;
    private final List<RiskFreeBetSportRequirement> sportRequirements;

    public RiskFreeBetRequirements() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RiskFreeBetRequirements copy$default(RiskFreeBetRequirements riskFreeBetRequirements, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            list = riskFreeBetRequirements.sportRequirements;
        }
        if ((i & 2) != 0) {
            list2 = riskFreeBetRequirements.leagueRequirements;
        }
        if ((i & 4) != 0) {
            list3 = riskFreeBetRequirements.eventRequirements;
        }
        if ((i & 8) != 0) {
            list4 = riskFreeBetRequirements.betRequirements;
        }
        return riskFreeBetRequirements.copy(list, list2, list3, list4);
    }

    public final List<RiskFreeBetSportRequirement> component1() {
        return this.sportRequirements;
    }

    public final List<RiskFreeBetLeagueRequirement> component2() {
        return this.leagueRequirements;
    }

    public final List<RiskFreeBetEventRequirement> component3() {
        return this.eventRequirements;
    }

    public final List<RiskFreeBetBetRequirement> component4() {
        return this.betRequirements;
    }

    public final RiskFreeBetRequirements copy(List<RiskFreeBetSportRequirement> sportRequirements, List<RiskFreeBetLeagueRequirement> leagueRequirements, List<RiskFreeBetEventRequirement> eventRequirements, List<RiskFreeBetBetRequirement> betRequirements) {
        Intrinsics.checkNotNullParameter(sportRequirements, "sportRequirements");
        Intrinsics.checkNotNullParameter(leagueRequirements, "leagueRequirements");
        Intrinsics.checkNotNullParameter(eventRequirements, "eventRequirements");
        Intrinsics.checkNotNullParameter(betRequirements, "betRequirements");
        return new RiskFreeBetRequirements(sportRequirements, leagueRequirements, eventRequirements, betRequirements);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RiskFreeBetRequirements) {
            RiskFreeBetRequirements riskFreeBetRequirements = (RiskFreeBetRequirements) obj;
            return Intrinsics.areEqual(this.sportRequirements, riskFreeBetRequirements.sportRequirements) && Intrinsics.areEqual(this.leagueRequirements, riskFreeBetRequirements.leagueRequirements) && Intrinsics.areEqual(this.eventRequirements, riskFreeBetRequirements.eventRequirements) && Intrinsics.areEqual(this.betRequirements, riskFreeBetRequirements.betRequirements);
        }
        return false;
    }

    public int hashCode() {
        return (((((this.sportRequirements.hashCode() * 31) + this.leagueRequirements.hashCode()) * 31) + this.eventRequirements.hashCode()) * 31) + this.betRequirements.hashCode();
    }

    public String toString() {
        List<RiskFreeBetSportRequirement> list = this.sportRequirements;
        List<RiskFreeBetLeagueRequirement> list2 = this.leagueRequirements;
        List<RiskFreeBetEventRequirement> list3 = this.eventRequirements;
        List<RiskFreeBetBetRequirement> list4 = this.betRequirements;
        return "RiskFreeBetRequirements(sportRequirements=" + list + ", leagueRequirements=" + list2 + ", eventRequirements=" + list3 + ", betRequirements=" + list4 + ")";
    }

    public RiskFreeBetRequirements(List<RiskFreeBetSportRequirement> sportRequirements, List<RiskFreeBetLeagueRequirement> leagueRequirements, List<RiskFreeBetEventRequirement> eventRequirements, List<RiskFreeBetBetRequirement> betRequirements) {
        Intrinsics.checkNotNullParameter(sportRequirements, "sportRequirements");
        Intrinsics.checkNotNullParameter(leagueRequirements, "leagueRequirements");
        Intrinsics.checkNotNullParameter(eventRequirements, "eventRequirements");
        Intrinsics.checkNotNullParameter(betRequirements, "betRequirements");
        this.sportRequirements = sportRequirements;
        this.leagueRequirements = leagueRequirements;
        this.eventRequirements = eventRequirements;
        this.betRequirements = betRequirements;
    }

    public /* synthetic */ RiskFreeBetRequirements(List list, List list2, List list3, List list4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? CollectionsKt.emptyList() : list4);
    }

    public final List<RiskFreeBetSportRequirement> getSportRequirements() {
        return this.sportRequirements;
    }

    public final List<RiskFreeBetLeagueRequirement> getLeagueRequirements() {
        return this.leagueRequirements;
    }

    public final List<RiskFreeBetEventRequirement> getEventRequirements() {
        return this.eventRequirements;
    }

    public final List<RiskFreeBetBetRequirement> getBetRequirements() {
        return this.betRequirements;
    }
}
