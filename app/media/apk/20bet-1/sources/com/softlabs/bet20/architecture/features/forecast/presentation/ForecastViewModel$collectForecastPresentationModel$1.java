package com.softlabs.bet20.architecture.features.forecast.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastViewModel.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel", f = "ForecastViewModel.kt", i = {0}, l = {73, 74}, m = "collectForecastPresentationModel", n = {"this"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class ForecastViewModel$collectForecastPresentationModel$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ForecastViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastViewModel$collectForecastPresentationModel$1(ForecastViewModel forecastViewModel, Continuation<? super ForecastViewModel$collectForecastPresentationModel$1> continuation) {
        super(continuation);
        this.this$0 = forecastViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object collectForecastPresentationModel;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        collectForecastPresentationModel = this.this$0.collectForecastPresentationModel(this);
        return collectForecastPresentationModel;
    }
}
