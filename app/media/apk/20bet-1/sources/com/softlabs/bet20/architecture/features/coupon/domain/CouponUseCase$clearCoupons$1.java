package com.softlabs.bet20.architecture.features.coupon.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CouponUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase", f = "CouponUseCase.kt", i = {0, 0, 0}, l = {255}, m = "clearCoupons", n = {"this", "cachedCoupon", "cachedLiteCoupon"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class CouponUseCase$clearCoupons$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CouponUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponUseCase$clearCoupons$1(CouponUseCase couponUseCase, Continuation<? super CouponUseCase$clearCoupons$1> continuation) {
        super(continuation);
        this.this$0 = couponUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearCoupons(this);
    }
}
