package com.softlabs.network.model.response;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.network.model.response.common.Sport;
import com.softlabs.network.model.response.coupon.SeasonItem;
import com.softlabs.network.model.response.coupon.StageItem;
import com.softlabs.network.model.response.events.Competitor;
import com.softlabs.network.model.response.events.Event;
import com.softlabs.network.model.response.events.Player;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.model.response.preMatch.League;
import com.softlabs.network.model.response.preMatch.SportCategory;
import com.softlabs.network.model.response.sport_status.SportStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0003\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0003¢\u0006\u0002\u0010\u0019J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0003HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\u000f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\f0\u0003HÆ\u0003J\u000f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003HÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003HÆ\u0003J¿\u0001\u00101\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00032\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0003HÆ\u0001J\u0013\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u000206HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0019\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0019\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001b¨\u00069"}, d2 = {"Lcom/softlabs/network/model/response/MyBetsDataModel;", "", "events", "", "Lcom/softlabs/network/model/response/events/Event;", "bets", "Lcom/softlabs/network/model/response/MyBetDataModel;", "results", "Lcom/softlabs/network/model/response/sport_status/SportStatus;", "competitors", "Lcom/softlabs/network/model/response/events/Competitor;", "leagues", "Lcom/softlabs/network/model/response/preMatch/League;", "players", "Lcom/softlabs/network/model/response/events/Player;", "variants", "Lcom/softlabs/network/model/response/market/MarketDescription;", "sportCategories", "Lcom/softlabs/network/model/response/preMatch/SportCategory;", "seasons", "Lcom/softlabs/network/model/response/coupon/SeasonItem;", "stages", "Lcom/softlabs/network/model/response/coupon/StageItem;", FullLeagueRepositoryKt.RELATION_SPORTS, "Lcom/softlabs/network/model/response/common/Sport;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBets", "()Ljava/util/List;", "getCompetitors", "getEvents", "getLeagues", "getPlayers", "getResults", "getSeasons", "getSportCategories", "getSports", "getStages", "getVariants", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsDataModel {
    private final List<MyBetDataModel> bets;
    private final List<Competitor> competitors;
    private final List<Event> events;
    private final List<League> leagues;
    private final List<Player> players;
    private final List<SportStatus> results;
    private final List<SeasonItem> seasons;
    private final List<SportCategory> sportCategories;
    private final List<Sport> sports;
    private final List<StageItem> stages;
    private final List<MarketDescription> variants;

    public final List<Event> component1() {
        return this.events;
    }

    public final List<StageItem> component10() {
        return this.stages;
    }

    public final List<Sport> component11() {
        return this.sports;
    }

    public final List<MyBetDataModel> component2() {
        return this.bets;
    }

    public final List<SportStatus> component3() {
        return this.results;
    }

    public final List<Competitor> component4() {
        return this.competitors;
    }

    public final List<League> component5() {
        return this.leagues;
    }

    public final List<Player> component6() {
        return this.players;
    }

    public final List<MarketDescription> component7() {
        return this.variants;
    }

    public final List<SportCategory> component8() {
        return this.sportCategories;
    }

    public final List<SeasonItem> component9() {
        return this.seasons;
    }

    public final MyBetsDataModel copy(List<Event> events, List<MyBetDataModel> bets, List<SportStatus> results, List<Competitor> competitors, List<League> leagues, List<Player> players, List<MarketDescription> variants, List<SportCategory> sportCategories, List<SeasonItem> list, List<StageItem> list2, List<Sport> list3) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(competitors, "competitors");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        return new MyBetsDataModel(events, bets, results, competitors, leagues, players, variants, sportCategories, list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsDataModel) {
            MyBetsDataModel myBetsDataModel = (MyBetsDataModel) obj;
            return Intrinsics.areEqual(this.events, myBetsDataModel.events) && Intrinsics.areEqual(this.bets, myBetsDataModel.bets) && Intrinsics.areEqual(this.results, myBetsDataModel.results) && Intrinsics.areEqual(this.competitors, myBetsDataModel.competitors) && Intrinsics.areEqual(this.leagues, myBetsDataModel.leagues) && Intrinsics.areEqual(this.players, myBetsDataModel.players) && Intrinsics.areEqual(this.variants, myBetsDataModel.variants) && Intrinsics.areEqual(this.sportCategories, myBetsDataModel.sportCategories) && Intrinsics.areEqual(this.seasons, myBetsDataModel.seasons) && Intrinsics.areEqual(this.stages, myBetsDataModel.stages) && Intrinsics.areEqual(this.sports, myBetsDataModel.sports);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((this.events.hashCode() * 31) + this.bets.hashCode()) * 31) + this.results.hashCode()) * 31) + this.competitors.hashCode()) * 31) + this.leagues.hashCode()) * 31) + this.players.hashCode()) * 31) + this.variants.hashCode()) * 31) + this.sportCategories.hashCode()) * 31;
        List<SeasonItem> list = this.seasons;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<StageItem> list2 = this.stages;
        int hashCode3 = (hashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Sport> list3 = this.sports;
        return hashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        List<Event> list = this.events;
        List<MyBetDataModel> list2 = this.bets;
        List<SportStatus> list3 = this.results;
        List<Competitor> list4 = this.competitors;
        List<League> list5 = this.leagues;
        List<Player> list6 = this.players;
        List<MarketDescription> list7 = this.variants;
        List<SportCategory> list8 = this.sportCategories;
        List<SeasonItem> list9 = this.seasons;
        List<StageItem> list10 = this.stages;
        List<Sport> list11 = this.sports;
        return "MyBetsDataModel(events=" + list + ", bets=" + list2 + ", results=" + list3 + ", competitors=" + list4 + ", leagues=" + list5 + ", players=" + list6 + ", variants=" + list7 + ", sportCategories=" + list8 + ", seasons=" + list9 + ", stages=" + list10 + ", sports=" + list11 + ")";
    }

    public MyBetsDataModel(List<Event> events, List<MyBetDataModel> bets, List<SportStatus> results, List<Competitor> competitors, List<League> leagues, List<Player> players, List<MarketDescription> variants, List<SportCategory> sportCategories, List<SeasonItem> list, List<StageItem> list2, List<Sport> list3) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(bets, "bets");
        Intrinsics.checkNotNullParameter(results, "results");
        Intrinsics.checkNotNullParameter(competitors, "competitors");
        Intrinsics.checkNotNullParameter(leagues, "leagues");
        Intrinsics.checkNotNullParameter(players, "players");
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(sportCategories, "sportCategories");
        this.events = events;
        this.bets = bets;
        this.results = results;
        this.competitors = competitors;
        this.leagues = leagues;
        this.players = players;
        this.variants = variants;
        this.sportCategories = sportCategories;
        this.seasons = list;
        this.stages = list2;
        this.sports = list3;
    }

    public final List<Event> getEvents() {
        return this.events;
    }

    public final List<MyBetDataModel> getBets() {
        return this.bets;
    }

    public final List<SportStatus> getResults() {
        return this.results;
    }

    public final List<Competitor> getCompetitors() {
        return this.competitors;
    }

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final List<Player> getPlayers() {
        return this.players;
    }

    public /* synthetic */ MyBetsDataModel(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, list3, list4, list5, list6, (i & 64) != 0 ? CollectionsKt.emptyList() : list7, list8, list9, list10, list11);
    }

    public final List<MarketDescription> getVariants() {
        return this.variants;
    }

    public final List<SportCategory> getSportCategories() {
        return this.sportCategories;
    }

    public final List<SeasonItem> getSeasons() {
        return this.seasons;
    }

    public final List<StageItem> getStages() {
        return this.stages;
    }

    public final List<Sport> getSports() {
        return this.sports;
    }
}
