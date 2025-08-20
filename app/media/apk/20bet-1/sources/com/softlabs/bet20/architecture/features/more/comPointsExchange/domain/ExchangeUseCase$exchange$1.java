package com.softlabs.bet20.architecture.features.more.comPointsExchange.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ExchangeUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.more.comPointsExchange.domain.ExchangeUseCase", f = "ExchangeUseCase.kt", i = {}, l = {15}, m = "exchange", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ExchangeUseCase$exchange$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ExchangeUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExchangeUseCase$exchange$1(ExchangeUseCase exchangeUseCase, Continuation<? super ExchangeUseCase$exchange$1> continuation) {
        super(continuation);
        this.this$0 = exchangeUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.exchange(0L, null, null, 0, this);
    }
}
