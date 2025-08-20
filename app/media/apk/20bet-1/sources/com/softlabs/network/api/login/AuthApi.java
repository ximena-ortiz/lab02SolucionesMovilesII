package com.softlabs.network.api.login;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.auth.CreatePinCodeRequest;
import com.softlabs.network.model.request.auth.LogoutRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.POST;
/* compiled from: AuthApi.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH§@ø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/network/api/login/AuthApi;", "Lcom/softlabs/network/Api;", "createPinCode", "Lcom/softlabs/network/model/response/BaseApiResponse;", "", SentryBaseEvent.JsonKeys.REQUEST, "Lcom/softlabs/network/model/request/auth/CreatePinCodeRequest;", "(Lcom/softlabs/network/model/request/auth/CreatePinCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "", "logoutRequest", "Lcom/softlabs/network/model/request/auth/LogoutRequest;", "(Lcom/softlabs/network/model/request/auth/LogoutRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface AuthApi extends Api {
    @POST("v2/user/create-auth-pincode")
    Object createPinCode(@Body CreatePinCodeRequest createPinCodeRequest, Continuation<? super BaseApiResponse<Object>> continuation);

    @POST("auth/logout")
    Object logout(@Body LogoutRequest logoutRequest, Continuation<? super BaseApiResponse<Unit>> continuation);
}
