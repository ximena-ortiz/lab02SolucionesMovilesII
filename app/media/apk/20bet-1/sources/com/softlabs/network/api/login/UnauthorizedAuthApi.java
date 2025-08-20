package com.softlabs.network.api.login;

import com.softlabs.network.Api;
import com.softlabs.network.model.request.auth.AuthBySignatureRequest;
import com.softlabs.network.model.request.auth.CheckPinCodeRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.model.response.auth.CheckPinCodeResponse;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
/* compiled from: UnauthorizedAuthApi.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0081\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0017H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/api/login/UnauthorizedAuthApi;", "Lcom/softlabs/network/Api;", "auth", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "password", "", "email", "firebaseToken", "gpsAdId", "phone", "confirmationCode", "prefix", "type", "", "referer", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authBySignature", SentryBaseEvent.JsonKeys.REQUEST, "Lcom/softlabs/network/model/request/auth/AuthBySignatureRequest;", "(Lcom/softlabs/network/model/request/auth/AuthBySignatureRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkPinCode", "Lcom/softlabs/network/model/response/auth/CheckPinCodeResponse;", "Lcom/softlabs/network/model/request/auth/CheckPinCodeRequest;", "(Lcom/softlabs/network/model/request/auth/CheckPinCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UnauthorizedAuthApi extends Api {
    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("auth")
    Object auth(@Field("password") String str, @Field("email") String str2, @Field("firebaseToken") String str3, @Field("gpsAdId") String str4, @Field("phone") String str5, @Field("confirmationCode") String str6, @Field("prefix") String str7, @Field("type") Integer num, @Header("Referer") String str8, Continuation<? super BaseApiResponse<AuthResponse>> continuation);

    @POST("auth/login/signature")
    Object authBySignature(@Body AuthBySignatureRequest authBySignatureRequest, Continuation<? super BaseApiResponse<AuthResponse>> continuation);

    @POST("v2/user/check-auth-pincode")
    Object checkPinCode(@Body CheckPinCodeRequest checkPinCodeRequest, Continuation<? super BaseApiResponse<CheckPinCodeResponse>> continuation);
}
