package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel", f = "FullEventViewModel.kt", i = {0, 0, 0, 0}, l = {154}, m = "map", n = {"this", "fullEventDomainModel", "couponDomainModel", "isApiStatusEnabled"}, s = {"L$0", "L$1", "L$2", "Z$0"})
/* loaded from: classes5.dex */
public final class FullEventViewModel$map$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullEventViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventViewModel$map$1(FullEventViewModel fullEventViewModel, Continuation<? super FullEventViewModel$map$1> continuation) {
        super(continuation);
        this.this$0 = fullEventViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.map(null, null, false, this);
    }
}
