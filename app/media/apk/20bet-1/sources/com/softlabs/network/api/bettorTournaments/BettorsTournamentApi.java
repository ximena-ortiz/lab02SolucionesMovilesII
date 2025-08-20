package com.softlabs.network.api.bettorTournaments;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import com.softlabs.network.model.response.bettorTournaments.TournamentParticipationInfoResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
/* compiled from: BettorsTournamentApi.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ1\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u00032\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/api/bettorTournaments/BettorsTournamentApi;", "Lcom/softlabs/network/Api;", "changeTournamentsParticipationInfo", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;", "participationInfo", "(Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveTournaments", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTournamentsParticipationInfo", "", "Lcom/softlabs/network/model/response/bettorTournaments/TournamentParticipationInfoResponse;", "tournamentIds", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BettorsTournamentApi extends Api {
    @POST("tournaments/bet-tournament/change-participation-status")
    Object changeTournamentsParticipationInfo(@Body TournamentParticipationInfoRequest tournamentParticipationInfoRequest, Continuation<? super BaseApiResponse<TournamentParticipationInfoRequest>> continuation);

    @GET("tournaments/bet-tournament/get-active?fields[]=tournaments&fields[]=leaderboards&fields[]=authorizedUsers")
    Object getActiveTournaments(Continuation<? super BaseApiResponse<ActiveTournamentsResponse>> continuation);

    @GET("tournaments/bet-tournament/participation-info")
    Object getTournamentsParticipationInfo(@Query("tournamentIds[]") List<Integer> list, Continuation<? super BaseApiResponse<List<TournamentParticipationInfoResponse>>> continuation);

    /* compiled from: BettorsTournamentApi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getTournamentsParticipationInfo$default(BettorsTournamentApi bettorsTournamentApi, List list, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    list = null;
                }
                return bettorsTournamentApi.getTournamentsParticipationInfo(list, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTournamentsParticipationInfo");
        }
    }
}
