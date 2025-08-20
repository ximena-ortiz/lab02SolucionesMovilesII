package com.softlabs.bet20.model.common;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.network.model.response.preMatch.League;
import com.softlabs.network.model.response.preMatch.SportCategory;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LeagueData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/model/common/LeagueData;", "", "()V", "leagues", "", "Lcom/softlabs/network/model/response/preMatch/League;", "getLeagues", "()Ljava/util/List;", "setLeagues", "(Ljava/util/List;)V", "sportCategories", "Lcom/softlabs/network/model/response/preMatch/SportCategory;", "getSportCategories", "setSportCategories", FullLeagueRepositoryKt.RELATION_SPORTS, "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "getSports", "setSports", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LeagueData {
    public static final int $stable = 8;
    private List<League> leagues = CollectionsKt.emptyList();
    private List<Sport> sports = CollectionsKt.emptyList();
    private List<SportCategory> sportCategories = CollectionsKt.emptyList();

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final void setLeagues(List<League> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.leagues = list;
    }

    public final List<Sport> getSports() {
        return this.sports;
    }

    public final void setSports(List<Sport> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sports = list;
    }

    public final List<SportCategory> getSportCategories() {
        return this.sportCategories;
    }

    public final void setSportCategories(List<SportCategory> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sportCategories = list;
    }
}
