package com.softlabs.bet20.architecture.features.bet_share;

import com.softlabs.bet20.architecture.features.bet_share.BetShareContract;
import com.softlabs.network.model.response.coupon.CouponShareLink;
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
/* compiled from: BetShareViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2", f = "BetShareViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetShareViewModel$handleCopyOrShareClicked$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isCopy;
    int label;
    final /* synthetic */ BetShareViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetShareViewModel$handleCopyOrShareClicked$2(BetShareViewModel betShareViewModel, boolean z, Continuation<? super BetShareViewModel$handleCopyOrShareClicked$2> continuation) {
        super(1, continuation);
        this.this$0 = betShareViewModel;
        this.$isCopy = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new BetShareViewModel$handleCopyOrShareClicked$2(this.this$0, this.$isCopy, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((BetShareViewModel$handleCopyOrShareClicked$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BetShareViewModel betShareViewModel = this.this$0;
                Result.Companion companion = Result.Companion;
                this.label = 1;
                obj = betShareViewModel.getShareLink(this);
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
        BetShareViewModel betShareViewModel2 = this.this$0;
        final boolean z = this.$isCopy;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            final ApiResult apiResult = (ApiResult) m7703constructorimpl;
            betShareViewModel2.setState(new Function1<BetShareContract.State, BetShareContract.State>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2$2$1
                @Override // kotlin.jvm.functions.Function1
                public final BetShareContract.State invoke(BetShareContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return BetShareContract.State.copy$default(setState, null, false, 1, null);
                }
            });
            if (apiResult instanceof ApiResult.Success) {
                betShareViewModel2.setEffect(new Function0<BetShareContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2$2$2
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final BetShareContract.Effect invoke() {
                        if (z) {
                            return new BetShareContract.Effect.CopyCode(((CouponShareLink) ((ApiResult.Success) apiResult).getValue()).getCode());
                        }
                        return new BetShareContract.Effect.ShareLink(((CouponShareLink) ((ApiResult.Success) apiResult).getValue()).getLink());
                    }
                });
            } else if (apiResult instanceof ApiResult.Error) {
                betShareViewModel2.setEffect(new Function0<BetShareContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2$2$3
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final BetShareContract.Effect invoke() {
                        return new BetShareContract.Effect.Error(((ApiResult.Error) apiResult).getMessage());
                    }
                });
            }
        }
        BetShareViewModel betShareViewModel3 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
            betShareViewModel3.setState(new Function1<BetShareContract.State, BetShareContract.State>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2$3$1
                @Override // kotlin.jvm.functions.Function1
                public final BetShareContract.State invoke(BetShareContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return BetShareContract.State.copy$default(setState, null, false, 1, null);
                }
            });
            betShareViewModel3.setEffect(new Function0<BetShareContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.bet_share.BetShareViewModel$handleCopyOrShareClicked$2$3$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final BetShareContract.Effect invoke() {
                    return new BetShareContract.Effect.Error("");
                }
            });
        }
        return Unit.INSTANCE;
    }
}
