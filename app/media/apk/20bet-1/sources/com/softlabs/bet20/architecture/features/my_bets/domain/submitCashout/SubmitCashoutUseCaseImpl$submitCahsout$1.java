package com.softlabs.bet20.architecture.features.my_bets.domain.submitCashout;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SubmitCashoutUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.domain.submitCashout.SubmitCashoutUseCaseImpl", f = "SubmitCashoutUseCase.kt", i = {0, 0, 0, 0}, l = {47}, m = "submitCahsout", n = {"this", MyBetsFragment.ARG_BET_ID, GlobalKt.ARG_EVENT_ID, "eventType"}, s = {"L$0", "J$0", "J$1", "I$0"})
/* loaded from: classes6.dex */
public final class SubmitCashoutUseCaseImpl$submitCahsout$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SubmitCashoutUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubmitCashoutUseCaseImpl$submitCahsout$1(SubmitCashoutUseCaseImpl submitCashoutUseCaseImpl, Continuation<? super SubmitCashoutUseCaseImpl$submitCahsout$1> continuation) {
        super(continuation);
        this.this$0 = submitCashoutUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object submitCahsout;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        submitCahsout = this.this$0.submitCahsout(0L, 0L, 0, null, this);
        return submitCahsout;
    }
}
