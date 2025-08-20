package com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ComPointExchangeViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.comPointsExchange.presentation.ComPointExchangeViewModel", f = "ComPointExchangeViewModel.kt", i = {0}, l = {75}, m = "startExchange", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class ComPointExchangeViewModel$startExchange$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ComPointExchangeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComPointExchangeViewModel$startExchange$1(ComPointExchangeViewModel comPointExchangeViewModel, Continuation<? super ComPointExchangeViewModel$startExchange$1> continuation) {
        super(continuation);
        this.this$0 = comPointExchangeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object startExchange;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        startExchange = this.this$0.startExchange(0L, null, 0, null, this);
        return startExchange;
    }
}
