package com.softlabs.bet20.architecture.features.market.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MarketUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.market.domain.MarketUseCase", f = "MarketUseCase.kt", i = {0}, l = {Opcodes.D2F}, m = "getMarketGroupSorting", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class MarketUseCase$getMarketGroupSorting$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MarketUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarketUseCase$getMarketGroupSorting$1(MarketUseCase marketUseCase, Continuation<? super MarketUseCase$getMarketGroupSorting$1> continuation) {
        super(continuation);
        this.this$0 = marketUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object marketGroupSorting;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        marketGroupSorting = this.this$0.getMarketGroupSorting(this);
        return marketGroupSorting;
    }
}
