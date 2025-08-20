package com.softlabs.network.api.coupon;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.softlabs.network.Api;
import com.softlabs.network.model.request.bet.MakeBetRequestDataModel;
import com.softlabs.network.model.request.bet.MakeMultiBetRequestDataModel;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.ItemListResponse;
import com.softlabs.network.model.response.bet.MakeBetResponseDataModel;
import com.softlabs.network.model.response.coupon.CouponStatusData;
import com.softlabs.network.model.response.coupon.FreeBetDataModel;
import com.softlabs.network.model.response.risk_free_bet.RiskFreeBetItem;
import com.softlabs.network.model.response.sport_menu.Sports;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
/* compiled from: BetService.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u000b\u001a\u00020\fH§@ø\u0001\u0000¢\u0006\u0002\u0010\rJ5\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0003\u0010\u0010\u001a\u00020\u00112\b\b\u0003\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0018\u001a\u00020\u0019H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u001c\u001a\u00020\u001dH§@ø\u0001\u0000¢\u0006\u0002\u0010\u001e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001f"}, d2 = {"Lcom/softlabs/network/api/coupon/BetService;", "Lcom/softlabs/network/Api;", "getActiveFreeBets", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/ItemListResponse;", "Lcom/softlabs/network/model/response/coupon/FreeBetDataModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveRiskFreeBets", "Lcom/softlabs/network/model/response/risk_free_bet/RiskFreeBetItem;", "getCouponStatus", "Lcom/softlabs/network/model/response/coupon/CouponStatusData;", "couponId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSports", "Lcom/softlabs/network/model/response/sport_menu/Sports;", "status", "", TypedValues.CycleType.S_WAVE_PERIOD, "lang", "", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeBetMulti", "Lcom/softlabs/network/model/response/bet/MakeBetResponseDataModel;", "bets", "Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;", "(Lcom/softlabs/network/model/request/bet/MakeMultiBetRequestDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "makeBetSingle", "bet", "Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;", "(Lcom/softlabs/network/model/request/bet/MakeBetRequestDataModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BetService extends Api {
    @GET("v2/user/freebets/active-list")
    Object getActiveFreeBets(Continuation<? super BaseApiResponse<ItemListResponse<FreeBetDataModel>>> continuation);

    @GET("v2/user/riskfreebets/active-list")
    Object getActiveRiskFreeBets(Continuation<? super BaseApiResponse<ItemListResponse<RiskFreeBetItem>>> continuation);

    @GET("coupon/status/{couponId}")
    Object getCouponStatus(@Path("couponId") long j, Continuation<? super BaseApiResponse<CouponStatusData>> continuation);

    @GET("sport/list/{status}/{period}/{lang}")
    Object getSports(@Path("status") int i, @Path("period") int i2, @Path("lang") String str, Continuation<? super BaseApiResponse<Sports>> continuation);

    @Headers({"X-Requested-With:XMLHttpRequest"})
    @POST("bet/make-multi")
    Object makeBetMulti(@Body MakeMultiBetRequestDataModel makeMultiBetRequestDataModel, Continuation<? super BaseApiResponse<MakeBetResponseDataModel>> continuation);

    @Headers({"X-Requested-With:XMLHttpRequest"})
    @POST("bet/make-single")
    Object makeBetSingle(@Body MakeBetRequestDataModel makeBetRequestDataModel, Continuation<? super BaseApiResponse<MakeBetResponseDataModel>> continuation);

    /* compiled from: BetService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getSports$default(BetService betService, int i, int i2, String str, Continuation continuation, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = -1;
                }
                if ((i3 & 2) != 0) {
                    i2 = 0;
                }
                return betService.getSports(i, i2, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSports");
        }
    }
}
