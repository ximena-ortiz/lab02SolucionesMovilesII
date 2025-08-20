package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: GetCasinoPopularGamesUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl", f = "GetCasinoPopularGamesUseCase.kt", i = {0}, l = {18, 30}, m = "execute", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class GetCasinoPopularGamesUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetCasinoPopularGamesUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCasinoPopularGamesUseCaseImpl$execute$1(GetCasinoPopularGamesUseCaseImpl getCasinoPopularGamesUseCaseImpl, Continuation<? super GetCasinoPopularGamesUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = getCasinoPopularGamesUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((String) null, (Continuation<? super List<CasinoGame>>) this);
    }
}
