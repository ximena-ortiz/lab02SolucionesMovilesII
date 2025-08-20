package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.features.coupon.data.CouponRepository;
import com.softlabs.network.model.response.coupon.CouponDataModel;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CouponUseCase.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase$deleteCoupon$2", f = "CouponUseCase.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CouponUseCase$deleteCoupon$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $eventId;
    final /* synthetic */ Integer $eventType;
    int label;
    final /* synthetic */ CouponUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponUseCase$deleteCoupon$2(CouponUseCase couponUseCase, long j, Integer num, Continuation<? super CouponUseCase$deleteCoupon$2> continuation) {
        super(2, continuation);
        this.this$0 = couponUseCase;
        this.$eventId = j;
        this.$eventType = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CouponUseCase$deleteCoupon$2(this.this$0, this.$eventId, this.$eventType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CouponUseCase$deleteCoupon$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CouponRepository couponRepository;
        SocketDataStore socketDataStore;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            couponRepository = this.this$0.couponRepository;
            this.label = 1;
            obj = couponRepository.deleteCoupon(this.$eventId, this.$eventType.intValue(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Success) {
            socketDataStore = this.this$0.socketDataStore;
            socketDataStore.unsubscribeSportBookEvents(this.$eventId, this.$eventType.intValue());
            this.this$0.mapCoupon((CouponDataModel) ((ApiResult.Success) apiResult).getValue());
        } else if (apiResult instanceof ApiResult.Error) {
            this.this$0.isCriticalErrorFlow().setValue(((ApiResult.Error) apiResult).getMessage());
        }
        return Unit.INSTANCE;
    }
}
