package com.softlabs.network.api.user_settings;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.Api;
import com.softlabs.network.model.request.user.SaveRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.userSettings.SaveUserInfoResponseDataModel;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;
/* compiled from: UserSettingsApi.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\r\u001a\u00020\u000eH§@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJw\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00122\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0012H§@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/api/user_settings/UserSettingsApi;", "Lcom/softlabs/network/Api;", "getPaySession", "Lcom/softlabs/network/model/response/BaseApiResponse;", "", "method", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWithdrawalRequiredFields", "Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserInfo", "Lcom/softlabs/network/model/response/userSettings/SaveUserInfoResponseDataModel;", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "(Lcom/softlabs/network/model/request/user/SaveRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserPreferences", "oddsFormat", "", "timeFormat", Device.JsonKeys.TIMEZONE, "oddIndication", "displayBalance", "phone", "changeLive", "email", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userPreferences", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserSettingsApi extends Api {
    @POST("user/pay-session")
    Object getPaySession(@Query("method") String str, Continuation<? super BaseApiResponse<Object>> continuation);

    @GET("v2/user-info-configuration")
    Object getWithdrawalRequiredFields(Continuation<? super BaseApiResponse<UserInfoModel>> continuation);

    @Headers({"Accept: application/json"})
    @POST("v2/user/details/save")
    Object saveUserInfo(@Body SaveRequestBody saveRequestBody, Continuation<? super BaseApiResponse<SaveUserInfoResponseDataModel>> continuation);

    @FormUrlEncoded
    @POST("user/preferences/save")
    Object saveUserPreferences(@Field("odds_format") Integer num, @Field("time_format") Integer num2, @Field("timezone") String str, @Field("odd_indication") Integer num3, @Field("display_balance") Integer num4, @Field("phone_marketing_allowed") Integer num5, @Field("changeLive") Integer num6, @Field("email_marketing_allowed") Integer num7, Continuation<? super BaseApiResponse<Object>> continuation);

    @GET("user/preferences/get")
    Object userPreferences(Continuation<? super BaseApiResponse<UserRemotePreferences>> continuation);

    /* compiled from: UserSettingsApi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getPaySession$default(UserSettingsApi userSettingsApi, String str, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    str = "withdrawal";
                }
                return userSettingsApi.getPaySession(str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPaySession");
        }

        public static /* synthetic */ Object saveUserPreferences$default(UserSettingsApi userSettingsApi, Integer num, Integer num2, String str, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                return userSettingsApi.saveUserPreferences((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num3, (i & 16) != 0 ? null : num4, (i & 32) != 0 ? null : num5, (i & 64) != 0 ? null : num6, (i & 128) != 0 ? null : num7, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveUserPreferences");
        }
    }
}
