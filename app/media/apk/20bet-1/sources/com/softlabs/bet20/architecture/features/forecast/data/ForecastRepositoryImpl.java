package com.softlabs.bet20.architecture.features.forecast.data;

import com.softlabs.network.api.forecast.ForecastApi;
import com.softlabs.network.model.error.ForbiddenErrorExtended;
import com.softlabs.network.model.request.forecast.make_forecast.MakeForecastRequest;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
/* compiled from: ForecastRepositoryImpl.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;", "forecastApi", "Lcom/softlabs/network/api/forecast/ForecastApi;", "(Lcom/softlabs/network/api/forecast/ForecastApi;)V", "getForecastActive", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForecastStory", "Lcom/softlabs/network/model/response/forecast/forecastHistory/ForecastHistory;", "makeForecast", "makeForecastRequest", "Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;", "(Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastRepositoryImpl implements ForecastRepository {
    public static final int $stable = 8;
    private final ForecastApi forecastApi;

    public ForecastRepositoryImpl(ForecastApi forecastApi) {
        Intrinsics.checkNotNullParameter(forecastApi, "forecastApi");
        this.forecastApi = forecastApi;
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository
    public Object getForecastActive(Continuation<? super ApiResult<ForecastActive>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new ForecastRepositoryImpl$getForecastActive$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository
    public Object getForecastStory(Continuation<? super ApiResult<ForecastHistory>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new ForecastRepositoryImpl$getForecastStory$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository
    public Object makeForecast(MakeForecastRequest makeForecastRequest, Continuation<? super ApiResult<ForecastActive>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(ForbiddenErrorExtended.class), new ForecastRepositoryImpl$makeForecast$2(this, makeForecastRequest, null), continuation, 1, null);
    }
}
