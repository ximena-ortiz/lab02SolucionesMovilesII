package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FullLeagueViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueViewModel", f = "FullLeagueViewModel.kt", i = {}, l = {258}, m = "getUserDisableStatusCodeManager", n = {}, s = {})
/* loaded from: classes5.dex */
public final class FullLeagueViewModel$getUserDisableStatusCodeManager$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FullLeagueViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullLeagueViewModel$getUserDisableStatusCodeManager$1(FullLeagueViewModel fullLeagueViewModel, Continuation<? super FullLeagueViewModel$getUserDisableStatusCodeManager$1> continuation) {
        super(continuation);
        this.this$0 = fullLeagueViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getUserDisableStatusCodeManager(this);
    }
}
