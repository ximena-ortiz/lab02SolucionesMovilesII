package com.softlabs.bet20.architecture.features.more.bettorTournament.data;

import com.softlabs.network.api.bettorTournaments.BettorsTournamentApi;
import com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import com.softlabs.network.model.response.bettorTournaments.TournamentParticipationInfoResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BettorsTournamentRepositoryImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u001f\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;", "api", "Lcom/softlabs/network/api/bettorTournaments/BettorsTournamentApi;", "(Lcom/softlabs/network/api/bettorTournaments/BettorsTournamentApi;)V", "changeTournamentsParticipationInfo", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;", "participationInfo", "(Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveTournaments", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTournamentsParticipationInfo", "", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettorsTournamentRepositoryImpl implements BettorsTournamentRepository {
    public static final int $stable = 8;
    private final BettorsTournamentApi api;

    public BettorsTournamentRepositoryImpl(BettorsTournamentApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository
    public Object getActiveTournaments(Continuation<? super ApiResult<ActiveTournamentsResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BettorsTournamentRepositoryImpl$getActiveTournaments$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository
    public Object getTournamentsParticipationInfo(Continuation<? super ApiResult<? extends List<TournamentParticipationInfoResponse>>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BettorsTournamentRepositoryImpl$getTournamentsParticipationInfo$2(this, null), continuation, 2, null);
    }

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository
    public Object changeTournamentsParticipationInfo(TournamentParticipationInfoRequest tournamentParticipationInfoRequest, Continuation<? super ApiResult<TournamentParticipationInfoRequest>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new BettorsTournamentRepositoryImpl$changeTournamentsParticipationInfo$2(this, tournamentParticipationInfoRequest, null), continuation, 3, null);
    }
}
