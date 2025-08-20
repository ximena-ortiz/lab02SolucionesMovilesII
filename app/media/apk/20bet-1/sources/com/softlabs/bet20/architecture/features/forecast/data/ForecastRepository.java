package com.softlabs.bet20.architecture.features.forecast.data;

import com.softlabs.network.model.request.forecast.make_forecast.MakeForecastRequest;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: ForecastRepositoryImpl.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\nH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;", "", "getForecastActive", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForecastStory", "Lcom/softlabs/network/model/response/forecast/forecastHistory/ForecastHistory;", "makeForecast", "makeForecastRequest", "Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;", "(Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ForecastRepository {
    Object getForecastActive(Continuation<? super ApiResult<ForecastActive>> continuation);

    Object getForecastStory(Continuation<? super ApiResult<ForecastHistory>> continuation);

    Object makeForecast(MakeForecastRequest makeForecastRequest, Continuation<? super ApiResult<ForecastActive>> continuation);
}
