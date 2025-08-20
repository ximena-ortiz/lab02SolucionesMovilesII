package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase", f = "BetUseCase.kt", i = {0}, l = {119}, m = "saveBetDurationToRemote", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class BetUseCase$saveBetDurationToRemote$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BetUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetUseCase$saveBetDurationToRemote$1(BetUseCase betUseCase, Continuation<? super BetUseCase$saveBetDurationToRemote$1> continuation) {
        super(continuation);
        this.this$0 = betUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.saveBetDurationToRemote(null, null, null, this);
    }
}
