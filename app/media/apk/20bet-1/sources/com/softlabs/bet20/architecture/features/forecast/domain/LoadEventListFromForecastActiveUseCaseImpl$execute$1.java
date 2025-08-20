package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadEventListFromForecastActiveUseCaseImpl.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.domain.LoadEventListFromForecastActiveUseCaseImpl", f = "LoadEventListFromForecastActiveUseCaseImpl.kt", i = {0, 0, 0}, l = {50}, m = "execute", n = {"this", "input", "forecastEventDomainState"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class LoadEventListFromForecastActiveUseCaseImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadEventListFromForecastActiveUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadEventListFromForecastActiveUseCaseImpl$execute$1(LoadEventListFromForecastActiveUseCaseImpl loadEventListFromForecastActiveUseCaseImpl, Continuation<? super LoadEventListFromForecastActiveUseCaseImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loadEventListFromForecastActiveUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.execute((ForecastActive) null, (Continuation<? super EventState>) this);
    }
}
