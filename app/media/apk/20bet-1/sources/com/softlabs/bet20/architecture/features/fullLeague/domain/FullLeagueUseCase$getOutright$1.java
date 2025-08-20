package com.softlabs.bet20.architecture.features.fullLeague.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullLeagueUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueUseCase", f = "FullLeagueUseCase.kt", i = {0, 0}, l = {34}, m = "getOutright", n = {"this", "leagueId"}, s = {"L$0", "J$0"})
/* loaded from: classes5.dex */
public final class FullLeagueUseCase$getOutright$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullLeagueUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueUseCase$getOutright$1(FullLeagueUseCase fullLeagueUseCase, Continuation<? super FullLeagueUseCase$getOutright$1> continuation) {
        super(continuation);
        this.this$0 = fullLeagueUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getOutright(0L, this);
    }
}
