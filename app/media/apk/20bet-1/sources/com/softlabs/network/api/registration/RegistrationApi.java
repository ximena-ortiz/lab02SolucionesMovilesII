package com.softlabs.network.api.registration;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.model.request.registration.ConfirmationVerificationData;
import com.softlabs.network.model.request.registration.RegistrationRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.configurations.ConfigRegistrationChild;
import com.softlabs.network.model.response.registration.ProvinceResponse;
import com.softlabs.network.model.response.registration.RegistrationResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
/* compiled from: RegistrationApi.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\fJC\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u00102\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0001\u0010\u0015\u001a\u00020\u0012H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J9\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0018\u001a\u00020\u00192\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0014H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/softlabs/network/api/registration/RegistrationApi;", "", "getConfigurations", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/configurations/ConfigRegistrationChild;", "provider", "", "fromGooglePlay", "", "(Ljava/lang/Integer;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProvinces", "Lcom/softlabs/network/model/response/registration/ProvinceResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/softlabs/network/model/response/registration/RegistrationResponse;", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;", "signature", "", "timestamp", "", "referer", "(Lcom/softlabs/network/model/request/registration/RegistrationRequestBody;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendVerificationCode", "sendVerificationData", "Lcom/softlabs/network/model/request/registration/ConfirmationVerificationData;", "(Lcom/softlabs/network/model/request/registration/ConfirmationVerificationData;Ljava/lang/String;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface RegistrationApi {
    @GET("v2/registration-configurations")
    Object getConfigurations(@Query("provider") Integer num, @Query("fromGooglePlay") boolean z, Continuation<? super BaseApiResponse<ConfigRegistrationChild>> continuation);

    @GET("data/provinces")
    Object getProvinces(Continuation<? super BaseApiResponse<ProvinceResponse>> continuation);

    @Headers({"Accept: application/json"})
    @POST("v2/registration")
    Object register(@Body RegistrationRequestBody registrationRequestBody, @Header("X-Signature") String str, @Header("X-Timestamp") Long l, @Header("Referer") String str2, Continuation<? super BaseApiResponse<RegistrationResponse>> continuation);

    @POST("v2/registration/confirmation-request")
    Object sendVerificationCode(@Body ConfirmationVerificationData confirmationVerificationData, @Header("X-Signature") String str, @Header("X-Timestamp") Long l, Continuation<? super BaseApiResponse<Object>> continuation);
}
