package com.softlabs.bet20.architecture.features.userInfo.data;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.network.model.request.user.SaveRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.userSettings.SaveUserInfoResponseDataModel;
import com.softlabs.network.model.response.userSettings.UserInfoModel;
import com.softlabs.network.model.response.userSettings.UserRemotePreferences;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: UserInfoRepository.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\u0006\u0010\f\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u0011H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0014\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "", "fetchUserRemotePreferences", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWithdrawalRequireFields", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/userSettings/UserInfoModel;", "isUserCanWithdrawal", "saveUserInfo", "Lcom/softlabs/network/model/response/userSettings/SaveUserInfoResponseDataModel;", TtmlNode.TAG_BODY, "Lcom/softlabs/network/model/request/user/SaveRequestBody;", "(Lcom/softlabs/network/model/request/user/SaveRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserOddFormat", "oddsFormat", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveUserRemotePreferences", "preferences", "(Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserInfoRepository {
    Object fetchUserRemotePreferences(Continuation<? super BaseApiResponse<UserRemotePreferences>> continuation);

    Object getWithdrawalRequireFields(Continuation<? super ApiResult<UserInfoModel>> continuation);

    Object isUserCanWithdrawal(Continuation<? super ApiResult<? extends Object>> continuation);

    Object saveUserInfo(SaveRequestBody saveRequestBody, Continuation<? super BaseApiResponse<SaveUserInfoResponseDataModel>> continuation);

    Object saveUserOddFormat(int i, Continuation<? super ApiResult<? extends Object>> continuation);

    Object saveUserRemotePreferences(UserRemotePreferences userRemotePreferences, Continuation<? super BaseApiResponse<Object>> continuation);
}
