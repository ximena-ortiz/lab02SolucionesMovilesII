package com.softlabs.bet20.architecture.features.betslip.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BetViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.presentation.BetViewModel", f = "BetViewModel.kt", i = {0, 0, 1, 1, 1}, l = {349, 350}, m = "mapFreeBet", n = {"this", "$this$mapFreeBet", "this", "$this$mapFreeBet", "userBalanceWithBonusBalance"}, s = {"L$0", "L$1", "L$0", "L$1", "F$0"})
/* loaded from: classes5.dex */
public final class BetViewModel$mapFreeBet$1 extends ContinuationImpl {
    float F$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetViewModel$mapFreeBet$1(BetViewModel betViewModel, Continuation<? super BetViewModel$mapFreeBet$1> continuation) {
        super(continuation);
        this.this$0 = betViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mapFreeBet;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        mapFreeBet = this.this$0.mapFreeBet(null, this);
        return mapFreeBet;
    }
}
