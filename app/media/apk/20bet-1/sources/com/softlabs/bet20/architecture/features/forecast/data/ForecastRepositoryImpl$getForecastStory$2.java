package com.softlabs.bet20.architecture.features.forecast.data;

import com.softlabs.network.api.forecast.ForecastApi;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
/* compiled from: ForecastRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/forecast/forecastHistory/ForecastHistory;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.forecast.data.ForecastRepositoryImpl$getForecastStory$2", f = "ForecastRepositoryImpl.kt", i = {}, l = {28}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class ForecastRepositoryImpl$getForecastStory$2 extends SuspendLambda implements Function1<Continuation<? super BaseApiResponse<ForecastHistory>>, Object> {
    int label;
    final /* synthetic */ ForecastRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastRepositoryImpl$getForecastStory$2(ForecastRepositoryImpl forecastRepositoryImpl, Continuation<? super ForecastRepositoryImpl$getForecastStory$2> continuation) {
        super(1, continuation);
        this.this$0 = forecastRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ForecastRepositoryImpl$getForecastStory$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseApiResponse<ForecastHistory>> continuation) {
        return ((ForecastRepositoryImpl$getForecastStory$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ForecastApi forecastApi;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            forecastApi = this.this$0.forecastApi;
            this.label = 1;
            obj = forecastApi.getForecastStory(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
