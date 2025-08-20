package com.softlabs.bet20.architecture.features.my_bets.presentation;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.softlabs.bet20.architecture.features.my_bets.presentation.models.AmountStatus;
import com.softlabs.core.extensions.NumberKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MyBetViews.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetViewsKt$CashOutWithShareButton$1$1$1", f = "MyBetViews.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MyBetViewsKt$CashOutWithShareButton$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<AmountStatus> $amountStatus$delegate;
    final /* synthetic */ MutableState<Float> $prevCashOutAmount$delegate;
    final /* synthetic */ State<Float> $updatedCashOutAmount;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyBetViewsKt$CashOutWithShareButton$1$1$1(State<Float> state, MutableState<AmountStatus> mutableState, MutableState<Float> mutableState2, Continuation<? super MyBetViewsKt$CashOutWithShareButton$1$1$1> continuation) {
        super(2, continuation);
        this.$updatedCashOutAmount = state;
        this.$amountStatus$delegate = mutableState;
        this.$prevCashOutAmount$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyBetViewsKt$CashOutWithShareButton$1$1$1(this.$updatedCashOutAmount, this.$amountStatus$delegate, this.$prevCashOutAmount$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MyBetViewsKt$CashOutWithShareButton$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Float CashOutWithShareButton$lambda$20$lambda$13;
        AmountStatus amountStatus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$amountStatus$delegate.setValue(AmountStatus.NEW_MORE);
            float orZero = NumberKt.orZero(this.$updatedCashOutAmount.getValue());
            CashOutWithShareButton$lambda$20$lambda$13 = MyBetViewsKt.CashOutWithShareButton$lambda$20$lambda$13(this.$prevCashOutAmount$delegate);
            float orZero2 = NumberKt.orZero(CashOutWithShareButton$lambda$20$lambda$13);
            MutableState<AmountStatus> mutableState = this.$amountStatus$delegate;
            if (orZero > orZero2) {
                amountStatus = AmountStatus.NEW_MORE;
            } else if (orZero < orZero2) {
                amountStatus = AmountStatus.OLD_MORE;
            } else {
                amountStatus = AmountStatus.USUAL;
            }
            mutableState.setValue(amountStatus);
            this.$prevCashOutAmount$delegate.setValue(this.$updatedCashOutAmount.getValue());
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        this.$amountStatus$delegate.setValue(AmountStatus.USUAL);
        return Unit.INSTANCE;
    }
}
