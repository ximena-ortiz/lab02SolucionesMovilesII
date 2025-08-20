package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CasinoViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel", f = "CasinoViewModel.kt", i = {0, 0}, l = {48}, m = "getGamesByCategories", n = {"this", "mutableCategories"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class CasinoViewModel$getGamesByCategories$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CasinoViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoViewModel$getGamesByCategories$1(CasinoViewModel casinoViewModel, Continuation<? super CasinoViewModel$getGamesByCategories$1> continuation) {
        super(continuation);
        this.this$0 = casinoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object gamesByCategories;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        gamesByCategories = this.this$0.getGamesByCategories(null, this);
        return gamesByCategories;
    }
}
