package com.softlabs.network.api.bet_duration;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.bet_duration.BetDurationRequestModel;
import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
/* compiled from: BetDurationApi.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/network/api/bet_duration/BetDurationApi;", "Lcom/softlabs/network/Api;", "saveMetricToRemote", "Lcom/softlabs/network/model/response/BaseApiResponse;", "", "betDurationRequestModel", "Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;", "(Lcom/softlabs/network/model/request/bet_duration/BetDurationRequestModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BetDurationApi extends Api {
    @POST("v2/metrics")
    Object saveMetricToRemote(@Body BetDurationRequestModel betDurationRequestModel, Continuation<? super BaseApiResponse<Object>> continuation);
}
