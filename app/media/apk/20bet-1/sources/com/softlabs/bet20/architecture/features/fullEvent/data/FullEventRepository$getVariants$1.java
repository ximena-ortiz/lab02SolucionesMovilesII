package com.softlabs.bet20.architecture.features.fullEvent.data;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventRepository.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRepository", f = "FullEventRepository.kt", i = {0}, l = {46}, m = "getVariants", n = {"emptyListIsNotError$iv"}, s = {"I$0"})
/* loaded from: classes5.dex */
public final class FullEventRepository$getVariants$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullEventRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventRepository$getVariants$1(FullEventRepository fullEventRepository, Continuation<? super FullEventRepository$getVariants$1> continuation) {
        super(continuation);
        this.this$0 = fullEventRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getVariants(null, null, this);
    }
}
