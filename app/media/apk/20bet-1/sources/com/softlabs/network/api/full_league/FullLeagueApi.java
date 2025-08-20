package com.softlabs.network.api.full_league;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.full_league.FullLeagueDataModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* compiled from: FullLeagueApi.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J=\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0001\u0010\n\u001a\u00020\tH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/network/api/full_league/FullLeagueApi;", "Lcom/softlabs/network/Api;", "getOutright", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/full_league/FullLeagueDataModel;", "leagueId", "", "relations", "", "", "lang", "(JLjava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface FullLeagueApi extends Api {
    @GET("outright/list")
    Object getOutright(@Query("leagueId_eq") long j, @Query("relations[]") List<String> list, @Query("lang") String str, Continuation<? super BaseApiResponse<FullLeagueDataModel>> continuation);

    /* compiled from: FullLeagueApi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object getOutright$default(FullLeagueApi fullLeagueApi, long j, List list, String str, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                List<String> list2 = list;
                if ((i & 2) != 0) {
                    list2 = null;
                }
                return fullLeagueApi.getOutright(j, list2, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOutright");
        }
    }
}
