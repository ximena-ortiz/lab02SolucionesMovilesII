package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastActiveLoadingState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadForecastActiveUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastActiveUseCaseImpl", f = "LoadForecastActiveUseCaseImpl.kt", i = {0, 0, 1, 1, 1}, l = {25, 33, 28, 51}, m = "execute", n = {"this", "input", "this", "input", "forecastActive"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class LoadForecastActiveUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadForecastActiveUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadForecastActiveUseCaseImpl$execute$1(LoadForecastActiveUseCaseImpl loadForecastActiveUseCaseImpl, Continuation<? super LoadForecastActiveUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadForecastActiveUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((ForecastActiveLoadingState) null, (Continuation<? super Unit>) this);
    }
}
