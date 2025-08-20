package com.softlabs.bet20.architecture.core.sse.data;

import com.softlabs.bet20.architecture.core.sse.domain.ApiStatus;
import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
/* compiled from: WebSocketService.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/core/sse/data/WebSocketService;", "", "getApiStatus", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/bet20/architecture/core/sse/domain/ApiStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebSocketsToken", "Lretrofit2/Response;", "Lcom/softlabs/bet20/architecture/core/sse/data/TokenData;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface WebSocketService {
    @GET("status")
    Object getApiStatus(Continuation<? super BaseApiResponse<ApiStatus>> continuation);

    @GET("web-sockets/get-token")
    Object getWebSocketsToken(Continuation<? super Response<TokenData>> continuation);
}
