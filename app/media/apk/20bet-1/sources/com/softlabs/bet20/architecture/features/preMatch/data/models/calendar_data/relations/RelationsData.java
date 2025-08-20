package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.relations;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.network.model.response.preMatch.League;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: RelationsData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0002\u0010\nJ\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0003JK\u0010\u0012\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/RelationsData;", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/Sport;", "leagues", "Lcom/softlabs/network/model/response/preMatch/League;", "sportCategories", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/SportCategory;", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getLeagues", "()Ljava/util/Map;", "getSportCategories", "getSports", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RelationsData {
    public static final int $stable = 8;
    private final Map<String, League> leagues;
    private final Map<String, SportCategory> sportCategories;
    private final Map<String, Sport> sports;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RelationsData copy$default(RelationsData relationsData, Map map, Map map2, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = relationsData.sports;
        }
        if ((i & 2) != 0) {
            map2 = relationsData.leagues;
        }
        if ((i & 4) != 0) {
            map3 = relationsData.sportCategories;
        }
        return relationsData.copy(map, map2, map3);
    }

    public final Map<String, Sport> component1() {
        return this.sports;
    }

    public final Map<String, League> component2() {
        return this.leagues;
    }

    public final Map<String, SportCategory> component3() {
        return this.sportCategories;
    }

    public final RelationsData copy(Map<String, Sport> sports, Map<String, League> leagues, Map<String, SportCategory> sportCategories) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        return new RelationsData(sports, leagues, sportCategories);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RelationsData) {
            RelationsData relationsData = (RelationsData) obj;
            return Intrinsics.areEqual(this.sports, relationsData.sports) && Intrinsics.areEqual(this.leagues, relationsData.leagues) && Intrinsics.areEqual(this.sportCategories, relationsData.sportCategories);
        }
        return false;
    }

    public int hashCode() {
        return (((this.sports.hashCode() * 31) + this.leagues.hashCode()) * 31) + this.sportCategories.hashCode();
    }

    public String toString() {
        Map<String, Sport> map = this.sports;
        Map<String, League> map2 = this.leagues;
        Map<String, SportCategory> map3 = this.sportCategories;
        return "RelationsData(sports=" + map + ", leagues=" + map2 + ", sportCategories=" + map3 + ")";
    }

    public RelationsData(Map<String, Sport> sports, Map<String, League> leagues, Map<String, SportCategory> sportCategories) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        this.sports = sports;
        this.leagues = leagues;
        this.sportCategories = sportCategories;
    }

    public final Map<String, Sport> getSports() {
        return this.sports;
    }

    public final Map<String, League> getLeagues() {
        return this.leagues;
    }

    public final Map<String, SportCategory> getSportCategories() {
        return this.sportCategories;
    }
}
