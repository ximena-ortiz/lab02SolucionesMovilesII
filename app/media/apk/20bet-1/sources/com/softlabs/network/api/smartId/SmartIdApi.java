package com.softlabs.network.api.smartId;

import com.softlabs.network.model.request.smartId.AuthBySmartIdRequestBody;
import com.softlabs.network.model.request.smartId.GetSmartIdDataRequestBody;
import com.softlabs.network.model.request.smartId.SmartIdSessionRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.model.response.smartId.SmartIdDataResponse;
import com.softlabs.network.model.response.smartId.SmartIdSessionResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
/* compiled from: SmartIdApi.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\nH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000eH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/network/api/smartId/SmartIdApi;", "", "authBySmartId", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "requestBody", "Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;", "(Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSmartIdData", "Lcom/softlabs/network/model/response/smartId/SmartIdDataResponse;", "Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;", "(Lcom/softlabs/network/model/request/smartId/GetSmartIdDataRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSmartIdSession", "Lcom/softlabs/network/model/response/smartId/SmartIdSessionResponse;", "Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;", "(Lcom/softlabs/network/model/request/smartId/SmartIdSessionRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SmartIdApi {
    @POST("auth/smart-id")
    Object authBySmartId(@Body AuthBySmartIdRequestBody authBySmartIdRequestBody, Continuation<? super BaseApiResponse<AuthResponse>> continuation);

    @POST("id-auth/smart-id-auth")
    Object getSmartIdData(@Body GetSmartIdDataRequestBody getSmartIdDataRequestBody, Continuation<? super BaseApiResponse<SmartIdDataResponse>> continuation);

    @POST("id-auth/get-smart-id-session")
    Object getSmartIdSession(@Body SmartIdSessionRequestBody smartIdSessionRequestBody, Continuation<? super BaseApiResponse<SmartIdSessionResponse>> continuation);
}
