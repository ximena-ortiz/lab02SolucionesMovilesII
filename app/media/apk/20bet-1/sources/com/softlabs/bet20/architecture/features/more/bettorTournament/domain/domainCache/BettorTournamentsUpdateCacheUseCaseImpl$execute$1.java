package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache;

import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: BettorTournamentsUpdateCacheUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheUseCaseImpl", f = "BettorTournamentsUpdateCacheUseCaseImpl.kt", i = {}, l = {15}, m = "execute", n = {}, s = {})
/* loaded from: classes6.dex */
public final class BettorTournamentsUpdateCacheUseCaseImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BettorTournamentsUpdateCacheUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BettorTournamentsUpdateCacheUseCaseImpl$execute$1(BettorTournamentsUpdateCacheUseCaseImpl bettorTournamentsUpdateCacheUseCaseImpl, Continuation<? super BettorTournamentsUpdateCacheUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = bettorTournamentsUpdateCacheUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((List<TournamentPresentationModel>) null, (Continuation<? super Unit>) this);
    }
}
