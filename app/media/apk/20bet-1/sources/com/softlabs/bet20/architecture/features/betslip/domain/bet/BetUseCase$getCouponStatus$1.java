package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase", f = "BetUseCase.kt", i = {0}, l = {GlobalKt.NOT_FOUND}, m = "getCouponStatus", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class BetUseCase$getCouponStatus$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$getCouponStatus$1(BetUseCase betUseCase, Continuation<? super BetUseCase$getCouponStatus$1> continuation) {
        super(continuation);
        this.this$0 = betUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object couponStatus;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        couponStatus = this.this$0.getCouponStatus(0L, this);
        return couponStatus;
    }
}
