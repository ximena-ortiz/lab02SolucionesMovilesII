package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRiskFreeBetsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl", f = "GetRiskFreeBetsUseCase.kt", i = {0}, l = {72}, m = "loadEvents", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class GetRiskFreeBetsUseCaseImpl$loadEvents$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRiskFreeBetsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRiskFreeBetsUseCaseImpl$loadEvents$1(GetRiskFreeBetsUseCaseImpl getRiskFreeBetsUseCaseImpl, Continuation<? super GetRiskFreeBetsUseCaseImpl$loadEvents$1> continuation) {
        super(continuation);
        this.this$0 = getRiskFreeBetsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadEvents;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadEvents = this.this$0.loadEvents(null, this);
        return loadEvents;
    }
}
