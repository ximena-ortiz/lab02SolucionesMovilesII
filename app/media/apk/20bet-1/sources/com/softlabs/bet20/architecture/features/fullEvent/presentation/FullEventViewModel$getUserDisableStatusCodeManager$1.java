package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullEventViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel", f = "FullEventViewModel.kt", i = {}, l = {322}, m = "getUserDisableStatusCodeManager", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullEventViewModel$getUserDisableStatusCodeManager$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullEventViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullEventViewModel$getUserDisableStatusCodeManager$1(FullEventViewModel fullEventViewModel, Continuation<? super FullEventViewModel$getUserDisableStatusCodeManager$1> continuation) {
        super(continuation);
        this.this$0 = fullEventViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object userDisableStatusCodeManager;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        userDisableStatusCodeManager = this.this$0.getUserDisableStatusCodeManager(this);
        return userDisableStatusCodeManager;
    }
}
