package com.softlabs.bet20.architecture.features.market.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MarketUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.market.domain.MarketUseCase", f = "MarketUseCase.kt", i = {0}, l = {91}, m = "getMarketSortingOrder", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class MarketUseCase$getMarketSortingOrder$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MarketUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketUseCase$getMarketSortingOrder$1(MarketUseCase marketUseCase, Continuation<? super MarketUseCase$getMarketSortingOrder$1> continuation) {
        super(continuation);
        this.this$0 = marketUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getMarketSortingOrder(this);
    }
}
