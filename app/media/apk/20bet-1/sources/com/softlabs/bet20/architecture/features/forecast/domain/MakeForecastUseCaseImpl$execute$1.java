package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MakeForecastUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.domain.MakeForecastUseCaseImpl", f = "MakeForecastUseCaseImpl.kt", i = {0, 1, 1}, l = {28, 39, 36}, m = "execute", n = {"this", "this", "forecastActive"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes5.dex */
public final class MakeForecastUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MakeForecastUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MakeForecastUseCaseImpl$execute$1(MakeForecastUseCaseImpl makeForecastUseCaseImpl, Continuation<? super MakeForecastUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = makeForecastUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute2((ForecastPresentationModel) null, (Continuation<? super OperationStatus<Unit>>) this);
    }
}
