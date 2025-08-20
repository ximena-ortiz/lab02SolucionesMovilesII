package com.softlabs.bet20.architecture.features.betslip.presentation.share_code;

import com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeContract;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CouponByShareCodeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2", f = "CouponByShareCodeViewModel.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class CouponByShareCodeViewModel$handleVerifyCode$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CouponByShareCodeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponByShareCodeViewModel$handleVerifyCode$2(CouponByShareCodeViewModel couponByShareCodeViewModel, Continuation<? super CouponByShareCodeViewModel$handleVerifyCode$2> continuation) {
        super(1, continuation);
        this.this$0 = couponByShareCodeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new CouponByShareCodeViewModel$handleVerifyCode$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((CouponByShareCodeViewModel$handleVerifyCode$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        CouponUseCase couponUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CouponByShareCodeViewModel couponByShareCodeViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                String code = couponByShareCodeViewModel.getViewState().getValue().getCode();
                this.label = 1;
                obj = couponByShareCodeViewModel.replaceByShared(code, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
                ResultKt.throwOnFailure(obj);
            }
            m7703constructorimpl = Result.m7703constructorimpl((ApiResult) obj);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        CouponByShareCodeViewModel couponByShareCodeViewModel2 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            final ApiResult apiResult = (ApiResult) m7703constructorimpl;
            couponByShareCodeViewModel2.setState(new Function1<CouponByShareCodeContract.State, CouponByShareCodeContract.State>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$2$1
                @Override // kotlin.jvm.functions.Function1
                public final CouponByShareCodeContract.State invoke(CouponByShareCodeContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return CouponByShareCodeContract.State.copy$default(setState, null, false, false, null, 13, null);
                }
            });
            if (apiResult instanceof ApiResult.Success) {
                couponUseCase = couponByShareCodeViewModel2.couponUseCase;
                CouponUseCase.getCoupon$default(couponUseCase, null, 1, null);
                couponByShareCodeViewModel2.setEffect(new Function0<CouponByShareCodeContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$2$2
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final CouponByShareCodeContract.Effect invoke() {
                        return CouponByShareCodeContract.Effect.Success.INSTANCE;
                    }
                });
            } else if (apiResult instanceof ApiResult.Error) {
                couponByShareCodeViewModel2.setState(new Function1<CouponByShareCodeContract.State, CouponByShareCodeContract.State>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$2$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final CouponByShareCodeContract.State invoke(CouponByShareCodeContract.State setState) {
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        return CouponByShareCodeContract.State.copy$default(setState, null, false, true, ((ApiResult.Error) apiResult).getMessage(), 3, null);
                    }
                });
                couponByShareCodeViewModel2.setEffect(new Function0<CouponByShareCodeContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$2$4
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final CouponByShareCodeContract.Effect invoke() {
                        return new CouponByShareCodeContract.Effect.Error(((ApiResult.Error) apiResult).getMessage());
                    }
                });
            }
        }
        CouponByShareCodeViewModel couponByShareCodeViewModel3 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            couponByShareCodeViewModel3.setState(new Function1<CouponByShareCodeContract.State, CouponByShareCodeContract.State>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$3$1
                @Override // kotlin.jvm.functions.Function1
                public final CouponByShareCodeContract.State invoke(CouponByShareCodeContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return CouponByShareCodeContract.State.copy$default(setState, null, false, false, null, 13, null);
                }
            });
            couponByShareCodeViewModel3.setEffect(new Function0<CouponByShareCodeContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.betslip.presentation.share_code.CouponByShareCodeViewModel$handleVerifyCode$2$3$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final CouponByShareCodeContract.Effect invoke() {
                    return new CouponByShareCodeContract.Effect.Error("");
                }
            });
            Timber.Forest.e(m7706exceptionOrNullimpl);
        }
        return Unit.INSTANCE;
    }
}
