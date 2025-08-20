package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CouponUseCase.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase$subscribeOnEvent$sportStatusJob$1", f = "CouponUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CouponUseCase$subscribeOnEvent$sportStatusJob$1 extends SuspendLambda implements Function2<SportStatusChangedPayload, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $eventType;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CouponUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponUseCase$subscribeOnEvent$sportStatusJob$1(CouponUseCase couponUseCase, int i, Continuation<? super CouponUseCase$subscribeOnEvent$sportStatusJob$1> continuation) {
        super(2, continuation);
        this.this$0 = couponUseCase;
        this.$eventType = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CouponUseCase$subscribeOnEvent$sportStatusJob$1 couponUseCase$subscribeOnEvent$sportStatusJob$1 = new CouponUseCase$subscribeOnEvent$sportStatusJob$1(this.this$0, this.$eventType, continuation);
        couponUseCase$subscribeOnEvent$sportStatusJob$1.L$0 = obj;
        return couponUseCase$subscribeOnEvent$sportStatusJob$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(SportStatusChangedPayload sportStatusChangedPayload, Continuation<? super Unit> continuation) {
        return ((CouponUseCase$subscribeOnEvent$sportStatusJob$1) create(sportStatusChangedPayload, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BetInCouponDomainModule outcomeById;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            outcomeById = this.this$0.getOutcomeById(((SportStatusChangedPayload) this.L$0).getEventId(), this.$eventType);
            if (outcomeById != null) {
                CouponUseCase.getCoupon$default(this.this$0, null, 1, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
