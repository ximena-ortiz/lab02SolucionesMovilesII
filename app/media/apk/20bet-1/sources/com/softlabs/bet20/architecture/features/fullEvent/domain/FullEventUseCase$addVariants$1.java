package com.softlabs.bet20.architecture.features.fullEvent.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.domain.FullEventUseCase", f = "FullEventUseCase.kt", i = {0, 0}, l = {112}, m = "addVariants", n = {"this", "markets"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class FullEventUseCase$addVariants$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullEventUseCase this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventUseCase$addVariants$1(FullEventUseCase fullEventUseCase, Continuation<? super FullEventUseCase$addVariants$1> continuation) {
        super(continuation);
        this.this$0 = fullEventUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object addVariants;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        addVariants = this.this$0.addVariants(null, this);
        return addVariants;
    }
}
