package com.softlabs.network.api.forecast;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.forecast.make_forecast.MakeForecastRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
/* compiled from: ForecastApi.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\t\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/network/api/forecast/ForecastApi;", "Lcom/softlabs/network/Api;", "getForecast", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastActive;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getForecastStory", "Lcom/softlabs/network/model/response/forecast/forecastHistory/ForecastHistory;", "makeForecast", "makeForecastRequest", "Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;", "(Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ForecastApi extends Api {
    @GET("forecast/get")
    Object getForecast(Continuation<? super BaseApiResponse<ForecastActive>> continuation);

    @Headers({"Accept: application/json", "Content-Type: application/json"})
    @GET("forecast/get-by-user")
    Object getForecastStory(Continuation<? super BaseApiResponse<ForecastHistory>> continuation);

    @Headers({"Content-Type: application/json"})
    @POST("v2/forecast/make")
    Object makeForecast(@Body MakeForecastRequest makeForecastRequest, Continuation<? super BaseApiResponse<ForecastActive>> continuation);
}
