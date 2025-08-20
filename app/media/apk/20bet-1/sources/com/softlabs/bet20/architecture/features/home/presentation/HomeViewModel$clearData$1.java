package com.softlabs.bet20.architecture.features.home.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: HomeViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel", f = "HomeViewModel.kt", i = {0, 0}, l = {138}, m = "clearData", n = {"this", "onClearedUserData"}, s = {"L$0", "L$1"})
/* loaded from: classes5.dex */
public final class HomeViewModel$clearData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomeViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$clearData$1(HomeViewModel homeViewModel, Continuation<? super HomeViewModel$clearData$1> continuation) {
        super(continuation);
        this.this$0 = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object clearData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        clearData = this.this$0.clearData(null, this);
        return clearData;
    }
}
