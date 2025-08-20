package com.softlabs.bet20.architecture.features.coupon.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.api.coupon.CouponApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import com.softlabs.network.model.response.coupon.CouponDataModel;
import com.softlabs.network.model.response.coupon.CouponShareLink;
import com.softlabs.network.model.response.coupon.CouponShareRequestData;
import com.softlabs.network.model.response.coupon.ReplaceBySharedCoupon;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponRepository.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0011\u0010\u000b\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ'\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00062\u0006\u0010\b\u001a\u00020\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001dR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/data/CouponRepository;", "", "api", "Lcom/softlabs/network/api/coupon/CouponApi;", "(Lcom/softlabs/network/api/coupon/CouponApi;)V", "addCoupon", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/coupon/CouponDataModel;", "data", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "(Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearCoupons", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCoupon", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(JILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateShareLink", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/coupon/CouponShareLink;", "couponShare", "Lcom/softlabs/network/model/response/coupon/CouponShareRequestData;", "(Lcom/softlabs/network/model/response/coupon/CouponShareRequestData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoupon", "replaceByShared", "Lcom/softlabs/network/model/response/coupon/ReplaceBySharedCoupon;", "(Lcom/softlabs/network/model/response/coupon/ReplaceBySharedCoupon;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CouponRepository {
    public static final int $stable = 8;
    private final CouponApi api;

    public CouponRepository(CouponApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    public final Object getCoupon(Continuation<? super ApiResult<CouponDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new CouponRepository$getCoupon$2(this, null), continuation, 3, null);
    }

    public final Object replaceByShared(ReplaceBySharedCoupon replaceBySharedCoupon, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new CouponRepository$replaceByShared$2(this, replaceBySharedCoupon, null), continuation, 3, null);
    }

    public final Object deleteCoupon(long j, int i, Continuation<? super ApiResult<CouponDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new CouponRepository$deleteCoupon$2(this, j, i, null), continuation, 3, null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(2:3|(8:5|6|7|(1:(1:10)(2:22|23))(3:24|25|(1:27))|11|(1:13)(3:17|18|(1:20))|14|15))|29|6|7|(0)(0)|11|(0)(0)|14|15) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a A[Catch: Exception -> 0x0053, TRY_LEAVE, TryCatch #0 {Exception -> 0x0053, blocks: (B:11:0x0027, B:19:0x0041, B:22:0x004a, B:16:0x0036), top: B:29:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object clearCoupons(kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.coupon.data.CouponRepository$clearCoupons$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.coupon.data.CouponRepository$clearCoupons$1 r0 = (com.softlabs.bet20.architecture.features.coupon.data.CouponRepository$clearCoupons$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.coupon.data.CouponRepository$clearCoupons$1 r0 = new com.softlabs.bet20.architecture.features.coupon.data.CouponRepository$clearCoupons$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2b
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L53
            goto L41
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.network.api.coupon.CouponApi r6 = r5.api     // Catch: java.lang.Exception -> L53
            r0.label = r4     // Catch: java.lang.Exception -> L53
            java.lang.Object r6 = r6.clearCoupons(r0)     // Catch: java.lang.Exception -> L53
            if (r6 != r1) goto L41
            return r1
        L41:
            com.softlabs.network.model.response.BaseApiResponse r6 = (com.softlabs.network.model.response.BaseApiResponse) r6     // Catch: java.lang.Exception -> L53
            java.lang.Integer r6 = r6.getCode()     // Catch: java.lang.Exception -> L53
            if (r6 != 0) goto L4a
            goto L53
        L4a:
            int r6 = r6.intValue()     // Catch: java.lang.Exception -> L53
            r0 = 200(0xc8, float:2.8E-43)
            if (r6 != r0) goto L53
            r3 = r4
        L53:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.coupon.data.CouponRepository.clearCoupons(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object addCoupon(CouponAddRequestData couponAddRequestData, Continuation<? super ApiResult<CouponDataModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new CouponRepository$addCoupon$2(this, couponAddRequestData, null), continuation, 3, null);
    }

    public final Object generateShareLink(CouponShareRequestData couponShareRequestData, Continuation<? super BaseApiResponse<CouponShareLink>> continuation) {
        return this.api.generateShareLink(couponShareRequestData, continuation);
    }
}
