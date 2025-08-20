package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRiskFreeBetsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl", f = "GetRiskFreeBetsUseCase.kt", i = {}, l = {54}, m = "loadSports", n = {}, s = {})
/* loaded from: classes5.dex */
public final class GetRiskFreeBetsUseCaseImpl$loadSports$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRiskFreeBetsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRiskFreeBetsUseCaseImpl$loadSports$1(GetRiskFreeBetsUseCaseImpl getRiskFreeBetsUseCaseImpl, Continuation<? super GetRiskFreeBetsUseCaseImpl$loadSports$1> continuation) {
        super(continuation);
        this.this$0 = getRiskFreeBetsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loadSports;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loadSports = this.this$0.loadSports(this);
        return loadSports;
    }
}
