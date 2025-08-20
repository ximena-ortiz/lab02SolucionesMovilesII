package com.softlabs.network.api.bet_limits;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.bet_limits.BetLimitConfigurations;
import com.softlabs.network.model.response.bet_limits.BetLimitPeriods;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
/* compiled from: BetLimitConfigurationsApi.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/network/api/bet_limits/BetLimitsApi;", "Lcom/softlabs/network/Api;", "loadBetLimitConfigurations", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/bet_limits/BetLimitConfigurations;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadBetLimitPeriods", "Lcom/softlabs/network/model/response/bet_limits/BetLimitPeriods;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BetLimitsApi extends Api {
    @GET("v2/limit-configurations")
    Object loadBetLimitConfigurations(Continuation<? super BaseApiResponse<BetLimitConfigurations>> continuation);

    @GET("v2/user/limits/periods")
    Object loadBetLimitPeriods(Continuation<? super BaseApiResponse<BetLimitPeriods>> continuation);
}
