package com.softlabs.network.api.userinfo;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.exchange.ExchangeResponseModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
/* compiled from: ExchangeApi.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J?\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/network/api/userinfo/ExchangeApi;", "Lcom/softlabs/network/Api;", "exchange", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;", TtmlNode.TAG_BODY, "userId", "", "type", "", "amount", "", "(Lcom/softlabs/network/model/response/exchange/ExchangeResponseModel;JLjava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ExchangeApi extends Api {
    @POST("v2/user/{userId}/comp-points/exchange/")
    Object exchange(@Body ExchangeResponseModel exchangeResponseModel, @Path("userId") long j, @Query("type") String str, @Query("amount") int i, Continuation<? super BaseApiResponse<ExchangeResponseModel>> continuation);
}
