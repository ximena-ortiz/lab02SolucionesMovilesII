package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetRiskFreeBetsUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl", f = "GetRiskFreeBetsUseCase.kt", i = {0, 1, 1, 2, 2, 2}, l = {27, 29, 32}, m = "execute", n = {"this", "this", "result", "this", "result", FullLeagueRepositoryKt.RELATION_SPORTS}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class GetRiskFreeBetsUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetRiskFreeBetsUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRiskFreeBetsUseCaseImpl$execute$1(GetRiskFreeBetsUseCaseImpl getRiskFreeBetsUseCaseImpl, Continuation<? super GetRiskFreeBetsUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getRiskFreeBetsUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((Unit) null, (Continuation<? super List<BetUseCase.Stakes.BonusStake>>) this);
    }
}
