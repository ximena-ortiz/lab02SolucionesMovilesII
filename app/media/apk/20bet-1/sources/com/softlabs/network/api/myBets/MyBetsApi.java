package com.softlabs.network.api.myBets;

import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.CurrentAmountData;
import com.softlabs.network.model.response.GenerateShareLinkData;
import com.softlabs.network.model.response.MyBetsResponseDataModel;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: MyBetsApi.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007JU\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u00102\b\b\u0001\u0010\u0011\u001a\u00020\u0010H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J1\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u0019H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00150\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001cJ\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/api/myBets/MyBetsApi;", "Lcom/softlabs/network/Api;", "generateShareLink", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "generateShareLinkData", "Lcom/softlabs/network/model/response/GenerateShareLinkData;", "(Lcom/softlabs/network/model/response/GenerateShareLinkData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyBets", "Lcom/softlabs/network/model/response/MyBetsResponseDataModel;", "page", "", "from", "till", "limit", "status", "", "lang", "(Ljava/lang/Integer;IIILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitCashout", "Lretrofit2/Response;", "", MyBetsFragment.ARG_BET_ID, "", "currentAmount", "Lcom/softlabs/network/model/response/CurrentAmountData;", "(JLcom/softlabs/network/model/response/CurrentAmountData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeComboBoost", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeMyBetsCashouts", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface MyBetsApi extends Api {
    @POST("bet/generate-share-link")
    Object generateShareLink(@Body GenerateShareLinkData generateShareLinkData, Continuation<? super BaseApiResponse<CouponShareLink>> continuation);

    @GET("v2/bet/history")
    Object getMyBets(@Query("page") Integer num, @Query("from") int i, @Query("till") int i2, @Query("limit") int i3, @Query("status") String str, @Query("lang") String str2, Continuation<? super BaseApiResponse<MyBetsResponseDataModel>> continuation);

    @POST("bet/cashout/{betId}/submit")
    Object submitCashout(@Path("betId") long j, @Body CurrentAmountData currentAmountData, Continuation<? super Response<BaseApiResponse<Object>>> continuation);

    @POST("web-socket/subscribe/combo-boost")
    Object subscribeComboBoost(Continuation<? super BaseApiResponse<Object>> continuation);

    @POST("web-socket/subscribe/cashouts")
    Object subscribeMyBetsCashouts(Continuation<? super BaseApiResponse<Object>> continuation);
}
