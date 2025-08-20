package com.softlabs.network.api.coupon;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.coupon.ComboBoost;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import com.softlabs.network.model.response.coupon.CouponDataModel;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.model.response.coupon.CouponShareRequestData;
import com.softlabs.network.model.response.coupon.ReplaceBySharedCoupon;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
/* compiled from: CouponApi.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0013\u001a\u00020\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0015J\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ!\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u001a\u001a\u00020\u001bH§@ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/api/coupon/CouponApi;", "Lcom/softlabs/network/Api;", "addCoupon", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponDataModel;", "ids", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "(Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCoupons", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCoupon", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateShareLink", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "couponShare", "Lcom/softlabs/network/model/response/coupon/CouponShareRequestData;", "(Lcom/softlabs/network/model/response/coupon/CouponShareRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getComboBoostStatus", "Lcom/softlabs/network/model/response/coupon/ComboBoost;", "getCoupon", "replaceByShared", "data", "Lcom/softlabs/network/model/response/coupon/ReplaceBySharedCoupon;", "(Lcom/softlabs/network/model/response/coupon/ReplaceBySharedCoupon;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface CouponApi extends Api {
    @Headers({"X-Requested-With:XMLHttpRequest"})
    @POST("v2/coupon/add")
    Object addCoupon(@Body CouponAddRequestData couponAddRequestData, Continuation<? super BaseApiResponse<CouponDataModel>> continuation);

    @GET("coupon/clear")
    Object clearCoupons(Continuation<? super BaseApiResponse<Object>> continuation);

    @GET("v3/coupon/del")
    Object deleteCoupon(@Query("eventId") long j, @Query("eventType") int i, Continuation<? super BaseApiResponse<CouponDataModel>> continuation);

    @POST("coupon/generate-share-link")
    Object generateShareLink(@Body CouponShareRequestData couponShareRequestData, Continuation<? super BaseApiResponse<CouponShareLink>> continuation);

    @GET("v2/coupon/combo-boost/status")
    Object getComboBoostStatus(Continuation<? super BaseApiResponse<ComboBoost>> continuation);

    @GET("v4/coupon/get")
    Object getCoupon(Continuation<? super BaseApiResponse<CouponDataModel>> continuation);

    @POST("coupon/replace-by-shared")
    Object replaceByShared(@Body ReplaceBySharedCoupon replaceBySharedCoupon, Continuation<? super BaseApiResponse<Object>> continuation);
}
