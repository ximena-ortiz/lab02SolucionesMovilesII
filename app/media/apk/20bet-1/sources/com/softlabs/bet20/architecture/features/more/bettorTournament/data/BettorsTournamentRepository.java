package com.softlabs.bet20.architecture.features.more.bettorTournament.data;

import com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import com.softlabs.network.model.response.bettorTournaments.TournamentParticipationInfoResponse;
import com.softlabs.network.retrofit.ApiResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: BettorsTournamentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u001f\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;", "", "changeTournamentsParticipationInfo", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;", "participationInfo", "(Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveTournaments", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTournamentsParticipationInfo", "", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BettorsTournamentRepository {
    Object changeTournamentsParticipationInfo(TournamentParticipationInfoRequest tournamentParticipationInfoRequest, Continuation<? super ApiResult<TournamentParticipationInfoRequest>> continuation);

    Object getActiveTournaments(Continuation<? super ApiResult<ActiveTournamentsResponse>> continuation);

    Object getTournamentsParticipationInfo(Continuation<? super ApiResult<? extends List<TournamentParticipationInfoResponse>>> continuation);
}
