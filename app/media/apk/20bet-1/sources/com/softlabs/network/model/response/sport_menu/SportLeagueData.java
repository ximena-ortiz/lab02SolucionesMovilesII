package com.softlabs.network.model.response.sport_menu;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.network.model.response.common.SportWithCounts;
import com.softlabs.network.model.response.preMatch.League;
import com.softlabs.network.model.response.preMatch.SportCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportLeagueData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/response/sport_menu/SportLeagueData;", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "Lcom/softlabs/network/model/response/common/SportWithCounts;", "leagues", "Lcom/softlabs/network/model/response/preMatch/League;", "sportCategories", "Lcom/softlabs/network/model/response/preMatch/SportCategory;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getLeagues", "()Ljava/util/List;", "getSportCategories", "getSports", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportLeagueData {
    private final List<League> leagues;
    private final List<SportCategory> sportCategories;
    private final List<SportWithCounts> sports;

    public SportLeagueData() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportLeagueData copy$default(SportLeagueData sportLeagueData, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sportLeagueData.sports;
        }
        if ((i & 2) != 0) {
            list2 = sportLeagueData.leagues;
        }
        if ((i & 4) != 0) {
            list3 = sportLeagueData.sportCategories;
        }
        return sportLeagueData.copy(list, list2, list3);
    }

    public final List<SportWithCounts> component1() {
        return this.sports;
    }

    public final List<League> component2() {
        return this.leagues;
    }

    public final List<SportCategory> component3() {
        return this.sportCategories;
    }

    public final SportLeagueData copy(List<SportWithCounts> sports, List<League> leagues, List<SportCategory> sportCategories) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        return new SportLeagueData(sports, leagues, sportCategories);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportLeagueData) {
            SportLeagueData sportLeagueData = (SportLeagueData) obj;
            return Intrinsics.areEqual(this.sports, sportLeagueData.sports) && Intrinsics.areEqual(this.leagues, sportLeagueData.leagues) && Intrinsics.areEqual(this.sportCategories, sportLeagueData.sportCategories);
        }
        return false;
    }

    public int hashCode() {
        return (((this.sports.hashCode() * 31) + this.leagues.hashCode()) * 31) + this.sportCategories.hashCode();
    }

    public String toString() {
        List<SportWithCounts> list = this.sports;
        List<League> list2 = this.leagues;
        List<SportCategory> list3 = this.sportCategories;
        return "SportLeagueData(sports=" + list + ", leagues=" + list2 + ", sportCategories=" + list3 + ")";
    }

    public SportLeagueData(List<SportWithCounts> sports, List<League> leagues, List<SportCategory> sportCategories) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        this.sports = sports;
        this.leagues = leagues;
        this.sportCategories = sportCategories;
    }

    public /* synthetic */ SportLeagueData(List list, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3);
    }

    public final List<SportWithCounts> getSports() {
        return this.sports;
    }

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final List<SportCategory> getSportCategories() {
        return this.sportCategories;
    }
}
