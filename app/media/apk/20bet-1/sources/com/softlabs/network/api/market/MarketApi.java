package com.softlabs.network.api.market;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.model.response.market.MarketGroupSortingData;
import com.softlabs.network.model.response.market.MatchStatusData;
import com.softlabs.network.model.response.market.Rows;
import com.softlabs.network.model.response.market.SseMarketData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
/* compiled from: MarketApi.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\bJ!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/network/api/market/MarketApi;", "Lcom/softlabs/network/Api;", "getMarketDescription", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/market/MarketDescription;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMarketGroupSorting", "Lcom/softlabs/network/model/response/market/MarketGroupSortingData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMarketSortingOrder", "Lcom/softlabs/network/model/response/market/Rows;", "getMatchStatuses", "Lcom/softlabs/network/model/response/market/MatchStatusData;", "getOutcomesDescription", "Lcom/softlabs/network/model/response/market/SseMarketData;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface MarketApi extends Api {
    @GET("market-descriptions/get-all-markets/{lang}")
    Object getMarketDescription(@Path("lang") String str, Continuation<? super BaseApiResponse<ItemListResponse<MarketDescription>>> continuation);

    @GET("market-group-sorting/get-all")
    Object getMarketGroupSorting(Continuation<? super BaseApiResponse<MarketGroupSortingData>> continuation);

    @GET("market-group-sorting/get-all-ordered")
    Object getMarketSortingOrder(Continuation<? super BaseApiResponse<Rows>> continuation);

    @GET("match-statuses/get-all/{lang}")
    Object getMatchStatuses(@Path("lang") String str, Continuation<? super BaseApiResponse<MatchStatusData>> continuation);

    @GET("market-descriptions/get-all-outcomes/{lang}")
    Object getOutcomesDescription(@Path("lang") String str, Continuation<? super BaseApiResponse<SseMarketData>> continuation);
}
