package com.softlabs.bet20.architecture.features.betslip.data.bet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository", f = "BetRepository.kt", i = {}, l = {27}, m = "makeBetSingle", n = {}, s = {})
/* loaded from: classes5.dex */
public final class BetRepository$makeBetSingle$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BetRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetRepository$makeBetSingle$1(BetRepository betRepository, Continuation<? super BetRepository$makeBetSingle$1> continuation) {
        super(continuation);
        this.this$0 = betRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.makeBetSingle(null, this);
    }
}
