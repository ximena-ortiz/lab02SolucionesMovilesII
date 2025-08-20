package com.softlabs.bet20.architecture.features.userInfo.data;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.api.user_settings.UserSettingsApi;
import com.softlabs.network.model.error.ForbiddenErrorExtended;
import com.softlabs.network.model.request.user.SaveRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.userSettings.SaveUserInfoResponseDataModel;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
/* compiled from: UserInfoRepository.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0018\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "userSettingsApi", "Lcom/softlabs/network/api/user_settings/UserSettingsApi;", "(Lcom/softlabs/network/api/user_settings/UserSettingsApi;)V", "fetchUserRemotePreferences", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWithdrawalRequireFields", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "isUserCanWithdrawal", "", "saveUserInfo", "Lcom/softlabs/network/model/response/userSettings/SaveUserInfoResponseDataModel;", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "(Lcom/softlabs/network/model/request/user/SaveRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserOddFormat", "oddsFormat", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserRemotePreferences", "preferences", "(Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoRepositoryImpl implements UserInfoRepository {
    public static final int $stable = 8;
    private final UserSettingsApi userSettingsApi;

    public UserInfoRepositoryImpl(UserSettingsApi userSettingsApi) {
        Intrinsics.checkNotNullParameter(userSettingsApi, "userSettingsApi");
        this.userSettingsApi = userSettingsApi;
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object getWithdrawalRequireFields(Continuation<? super ApiResult<UserInfoModel>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new UserInfoRepositoryImpl$getWithdrawalRequireFields$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object isUserCanWithdrawal(Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(ForbiddenErrorExtended.class), new UserInfoRepositoryImpl$isUserCanWithdrawal$2(this, null), continuation, 1, null);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object saveUserInfo(SaveRequestBody saveRequestBody, Continuation<? super BaseApiResponse<SaveUserInfoResponseDataModel>> continuation) {
        return this.userSettingsApi.saveUserInfo(saveRequestBody, continuation);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object fetchUserRemotePreferences(Continuation<? super BaseApiResponse<UserRemotePreferences>> continuation) {
        return this.userSettingsApi.userPreferences(continuation);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object saveUserRemotePreferences(UserRemotePreferences userRemotePreferences, Continuation<? super BaseApiResponse<Object>> continuation) {
        return this.userSettingsApi.saveUserPreferences(Boxing.boxInt(userRemotePreferences.getOddsFormat().getId()), Boxing.boxInt(userRemotePreferences.getTimeFormat()), userRemotePreferences.getTimezone(), Boxing.boxInt(userRemotePreferences.getOddIndication()), Boxing.boxInt(userRemotePreferences.getDisplayBalance()), Boxing.boxInt(userRemotePreferences.getPhoneMarketingAllowed()), Boxing.boxInt(userRemotePreferences.getChangeLive()), Boxing.boxInt(userRemotePreferences.getEmailMarketingAllowed()), continuation);
    }

    @Override // com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository
    public Object saveUserOddFormat(int i, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new UserInfoRepositoryImpl$saveUserOddFormat$2(this, i, null), continuation, 3, null);
    }
}
