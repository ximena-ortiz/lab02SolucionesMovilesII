package com.softlabs.bet20.architecture.features.my_bets.presentation;

import com.softlabs.bet20.architecture.features.my_bets.data.models.CashoutResult;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetStatus;
import com.softlabs.bet20.architecture.features.my_bets.domain.submitCashout.CashoutData;
import com.softlabs.bet20.architecture.features.my_bets.domain.submitCashout.SubmitCashoutUseCase;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetContract;
import com.softlabs.network.model.response.CurrentAmountData;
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
import kotlinx.coroutines.DelayKt;
import org.objectweb.asm.Opcodes;
import timber.log.Timber;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MultiBetComposeViewModel.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0010\u0002\n\u0000\u0010\u0001\u001a\u00020\u0000H\u008a@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1", f = "MultiBetComposeViewModel.kt", i = {}, l = {117, Opcodes.L2I}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MultiBetComposeViewModel$handleCashOut$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ MultiBetContract.MultiBetsData $multiBetsData;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MultiBetComposeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiBetComposeViewModel$handleCashOut$1(MultiBetComposeViewModel multiBetComposeViewModel, MultiBetContract.MultiBetsData multiBetsData, Continuation<? super MultiBetComposeViewModel$handleCashOut$1> continuation) {
        super(1, continuation);
        this.this$0 = multiBetComposeViewModel;
        this.$multiBetsData = multiBetsData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MultiBetComposeViewModel$handleCashOut$1(this.this$0, this.$multiBetsData, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((MultiBetComposeViewModel$handleCashOut$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object m7703constructorimpl;
        MultiBetComposeViewModel multiBetComposeViewModel;
        SubmitCashoutUseCase submitCashoutUseCase;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.Companion;
            m7703constructorimpl = Result.m7703constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MultiBetComposeViewModel multiBetComposeViewModel2 = this.this$0;
            MultiBetContract.MultiBetsData multiBetsData = this.$multiBetsData;
            Result.Companion companion2 = Result.Companion;
            multiBetComposeViewModel2.setState(new Function1<MultiBetContract.State, MultiBetContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public final MultiBetContract.State invoke(MultiBetContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return MultiBetContract.State.copy$default(setState, null, null, true, null, null, 27, null);
                }
            });
            Float cashOutAmount = multiBetsData.getCashOutAmount();
            float floatValue = cashOutAmount != null ? cashOutAmount.floatValue() : 0.0f;
            submitCashoutUseCase = multiBetComposeViewModel2.submitCashOutUseCase;
            CashoutData cashoutData = new CashoutData(multiBetsData.getBetId(), multiBetsData.getEventId(), multiBetsData.getEventType(), new CurrentAmountData(floatValue));
            this.label = 1;
            obj = submitCashoutUseCase.execute(cashoutData, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            if (i == 2) {
                multiBetComposeViewModel = (MultiBetComposeViewModel) this.L$1;
                ResultKt.throwOnFailure(obj);
                multiBetComposeViewModel.setEffect(new Function0<MultiBetContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$3$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final MultiBetContract.Effect invoke() {
                        return new MultiBetContract.Effect.ShowCashOutResult(new CashoutResult.Error(""));
                    }
                });
                multiBetComposeViewModel.setState(new Function1<MultiBetContract.State, MultiBetContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$3$2
                    @Override // kotlin.jvm.functions.Function1
                    public final MultiBetContract.State invoke(MultiBetContract.State setState) {
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        return MultiBetContract.State.copy$default(setState, null, null, false, null, null, 27, null);
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        m7703constructorimpl = Result.m7703constructorimpl((CashoutResult) obj);
        MultiBetComposeViewModel multiBetComposeViewModel3 = this.this$0;
        if (Result.m7710isSuccessimpl(m7703constructorimpl)) {
            final CashoutResult cashoutResult = (CashoutResult) m7703constructorimpl;
            if (cashoutResult instanceof CashoutResult.Successful) {
                multiBetComposeViewModel3.setState(new Function1<MultiBetContract.State, MultiBetContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final MultiBetContract.State invoke(MultiBetContract.State setState) {
                        Intrinsics.checkNotNullParameter(setState, "$this$setState");
                        return MultiBetContract.State.copy$default(setState, null, null, false, MyBetStatus.MY_BET_CASHOUTED, null, 23, null);
                    }
                });
            }
            multiBetComposeViewModel3.setEffect(new Function0<MultiBetContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$2$2
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final MultiBetContract.Effect invoke() {
                    return new MultiBetContract.Effect.ShowCashOutResult(CashoutResult.this);
                }
            });
            multiBetComposeViewModel3.setState(new Function1<MultiBetContract.State, MultiBetContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$2$3
                @Override // kotlin.jvm.functions.Function1
                public final MultiBetContract.State invoke(MultiBetContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return MultiBetContract.State.copy$default(setState, null, null, false, null, null, 27, null);
                }
            });
        }
        MultiBetComposeViewModel multiBetComposeViewModel4 = this.this$0;
        Throwable m7706exceptionOrNullimpl = Result.m7706exceptionOrNullimpl(m7703constructorimpl);
        if (m7706exceptionOrNullimpl != null) {
            Timber.Forest.e(m7706exceptionOrNullimpl);
            this.L$0 = m7703constructorimpl;
            this.L$1 = multiBetComposeViewModel4;
            this.label = 2;
            if (DelayKt.delay(200L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            multiBetComposeViewModel = multiBetComposeViewModel4;
            multiBetComposeViewModel.setEffect(new Function0<MultiBetContract.Effect>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$3$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final MultiBetContract.Effect invoke() {
                    return new MultiBetContract.Effect.ShowCashOutResult(new CashoutResult.Error(""));
                }
            });
            multiBetComposeViewModel.setState(new Function1<MultiBetContract.State, MultiBetContract.State>() { // from class: com.softlabs.bet20.architecture.features.my_bets.presentation.MultiBetComposeViewModel$handleCashOut$1$3$2
                @Override // kotlin.jvm.functions.Function1
                public final MultiBetContract.State invoke(MultiBetContract.State setState) {
                    Intrinsics.checkNotNullParameter(setState, "$this$setState");
                    return MultiBetContract.State.copy$default(setState, null, null, false, null, null, 27, null);
                }
            });
        }
        return Unit.INSTANCE;
    }
}
