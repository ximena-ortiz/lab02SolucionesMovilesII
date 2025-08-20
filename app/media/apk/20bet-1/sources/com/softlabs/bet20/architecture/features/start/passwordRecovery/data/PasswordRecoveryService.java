package com.softlabs.bet20.architecture.features.start.passwordRecovery.data;

import com.softlabs.network.model.response.BaseApiResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Headers;
import retrofit2.http.POST;
/* compiled from: PasswordRecoveryService.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J5\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJE\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryService;", "", "checkToken", "Lcom/softlabs/network/model/response/BaseApiResponse;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "password", "passwordConfirm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendResetLink", "email", "phone", "type", "", "prefix", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PasswordRecoveryService {
    @FormUrlEncoded
    @POST("v2/user/password/checkToken")
    Object checkToken(@Field("token") String str, Continuation<? super BaseApiResponse<Object>> continuation);

    @FormUrlEncoded
    @POST("v2/user/password/change")
    Object resetPassword(@Field("token") String str, @Field("password") String str2, @Field("password_confirm") String str3, Continuation<? super BaseApiResponse<Object>> continuation);

    @FormUrlEncoded
    @Headers({"Accept: application/json"})
    @POST("v2/user/password/reset")
    Object sendResetLink(@Field("email") String str, @Field("phone") String str2, @Field("type") int i, @Field("prefix") String str3, Continuation<? super BaseApiResponse<Object>> continuation);

    /* compiled from: PasswordRecoveryService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object sendResetLink$default(PasswordRecoveryService passwordRecoveryService, String str, String str2, int i, String str3, Continuation continuation, int i2, Object obj) {
            if (obj == null) {
                return passwordRecoveryService.sendResetLink((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, i, (i2 & 8) != 0 ? null : str3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendResetLink");
        }
    }
}
