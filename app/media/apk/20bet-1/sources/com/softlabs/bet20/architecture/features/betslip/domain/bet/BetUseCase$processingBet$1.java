package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase", f = "BetUseCase.kt", i = {}, l = {315}, m = "processingBet", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetUseCase$processingBet$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$processingBet$1(BetUseCase betUseCase, Continuation<? super BetUseCase$processingBet$1> continuation) {
        super(continuation);
        this.this$0 = betUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object processingBet;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        processingBet = this.this$0.processingBet(null, this);
        return processingBet;
    }
}
