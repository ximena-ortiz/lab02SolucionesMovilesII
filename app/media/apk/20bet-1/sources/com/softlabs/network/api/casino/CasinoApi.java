package com.softlabs.network.api.casino;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.Api;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.casino.CasinoCategory;
import com.softlabs.network.model.response.casino.CasinoGamesByCategoriesResponse;
import com.softlabs.network.model.response.casino.CasinoGamesResponse;
import com.softlabs.network.model.response.casino.CasinoProvider;
import com.softlabs.network.model.response.casino.CasinoSessionResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
/* compiled from: CasinoApi.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007JA\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010Jw\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ_\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\f2\u0010\b\u0003\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\t2\u0010\b\u0003\u0010 \u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tH§@ø\u0001\u0000¢\u0006\u0002\u0010!J5\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\t0\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\fH§@ø\u0001\u0000¢\u0006\u0002\u0010$\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/softlabs/network/api/casino/CasinoApi;", "Lcom/softlabs/network/Api;", "createGameSession", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/casino/CasinoSessionResponse;", "data", "Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;", "(Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategories", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "isTop", "", "sortType", "", "isLive", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGames", "Lcom/softlabs/network/model/response/casino/CasinoGamesResponse;", GlobalKt.ARG_TITLE, "providerId", "devId", "categoryId", "", "perPage", "isMobile", "page", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGamesByCategories", "Lcom/softlabs/network/model/response/casino/CasinoGamesByCategoriesResponse;", "perCategory", "categoriesIds", "categoriesDevIds", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProducers", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "(Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface CasinoApi extends Api {
    @Headers({"Accept: application/json"})
    @POST("casino/create-game-session")
    Object createGameSession(@Body CasinoSessionRequest casinoSessionRequest, Continuation<? super BaseApiResponse<CasinoSessionResponse>> continuation);

    @GET("v2/casino/category")
    Object getCategories(@Query("isTop") Integer num, @Query("sortType") String str, @Query("isLive") Integer num2, Continuation<? super BaseApiResponse<List<CasinoCategory>>> continuation);

    @GET("v3/casino/game")
    Object getGames(@Query("title") String str, @Query("producer_id") Integer num, @Query("dev_id") String str2, @Query("category_id") Long l, @Query("perPage") Integer num2, @Query("is_mobile") Integer num3, @Query("page") Integer num4, @Query("has_live") Integer num5, Continuation<? super BaseApiResponse<CasinoGamesResponse>> continuation);

    @GET("v2/casino/games-by-categories")
    Object getGamesByCategories(@Query("isMobile") Integer num, @Query("producer_id") Integer num2, @Query("perCategory") Integer num3, @Query("categoriesIds[]") List<Long> list, @Query("categoriesDevIds[]") List<String> list2, Continuation<? super BaseApiResponse<CasinoGamesByCategoriesResponse>> continuation);

    @GET("v2/casino/producer")
    Object getProducers(@Query("is_live") Integer num, @Query("is_mobile") Integer num2, Continuation<? super BaseApiResponse<List<CasinoProvider>>> continuation);

    /* compiled from: CasinoApi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getGames$default(CasinoApi casinoApi, String str, Integer num, String str2, Long l, Integer num2, Integer num3, Integer num4, Integer num5, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return casinoApi.getGames((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : num5, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGames");
        }

        public static /* synthetic */ Object getCategories$default(CasinoApi casinoApi, Integer num, String str, Integer num2, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                if ((i & 2) != 0) {
                    str = null;
                }
                if ((i & 4) != 0) {
                    num2 = null;
                }
                return casinoApi.getCategories(num, str, num2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCategories");
        }

        public static /* synthetic */ Object getProducers$default(CasinoApi casinoApi, Integer num, Integer num2, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    num = null;
                }
                if ((i & 2) != 0) {
                    num2 = null;
                }
                return casinoApi.getProducers(num, num2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getProducers");
        }

        public static /* synthetic */ Object getGamesByCategories$default(CasinoApi casinoApi, Integer num, Integer num2, Integer num3, List list, List list2, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return casinoApi.getGamesByCategories((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : num3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGamesByCategories");
        }
    }
}
