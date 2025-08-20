package com.softlabs.bet20.architecture.features.coupon.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CouponRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.coupon.data.CouponRepository", f = "CouponRepository.kt", i = {}, l = {23}, m = "clearCoupons", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CouponRepository$clearCoupons$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CouponRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponRepository$clearCoupons$1(CouponRepository couponRepository, Continuation<? super CouponRepository$clearCoupons$1> continuation) {
        super(continuation);
        this.this$0 = couponRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.clearCoupons(this);
    }
}
