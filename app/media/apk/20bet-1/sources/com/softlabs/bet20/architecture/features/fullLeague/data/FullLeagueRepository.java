package com.softlabs.bet20.architecture.features.fullLeague.data;

import com.softlabs.network.api.full_league.FullLeagueApi;
import com.softlabs.network.model.response.full_league.FullLeagueDataModel;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueRepository.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/data/FullLeagueRepository;", "", "api", "Lcom/softlabs/network/api/full_league/FullLeagueApi;", "(Lcom/softlabs/network/api/full_league/FullLeagueApi;)V", "relationListFull", "", "", "getOutright", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/full_league/FullLeagueDataModel;", "leagueId", "", "lang", "(JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullLeagueRepository {
    public static final int $stable = 8;
    private final FullLeagueApi api;
    private final List<String> relationListFull;

    public FullLeagueRepository(FullLeagueApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
        this.relationListFull = CollectionsKt.listOf((Object[]) new String[]{FullLeagueRepositoryKt.RELATION_MARKET_ORDERS, FullLeagueRepositoryKt.RELATION_ODDS, FullLeagueRepositoryKt.RELATION_SPORTS});
    }

    public final Object getOutright(long j, String str, Continuation<? super ApiResult<FullLeagueDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new FullLeagueRepository$getOutright$2(this, j, str, null), continuation, 3, null);
    }
}
