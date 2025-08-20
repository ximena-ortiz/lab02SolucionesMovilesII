package com.softlabs.network.api.verification;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.Api;
import com.softlabs.network.model.request.verification.VerificationRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;
/* compiled from: VerificationApi.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/network/api/verification/VerificationApi;", "Lcom/softlabs/network/Api;", "sendVerificationCode", "Lcom/softlabs/network/model/response/BaseApiResponse;", "", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/verification/VerificationRequest;", "(ILcom/softlabs/network/model/request/verification/VerificationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface VerificationApi extends Api {
    @Headers({"Accept: application/json"})
    @POST("v2/user/confirmation/{verificationAuthType}")
    Object sendVerificationCode(@Path("verificationAuthType") int i, @Body VerificationRequest verificationRequest, Continuation<? super BaseApiResponse<Object>> continuation);
}
