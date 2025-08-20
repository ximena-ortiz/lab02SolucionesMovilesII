package com.softlabs.network.api.userinfo;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.common.Countries;
import com.softlabs.network.model.response.userInfo.GetInfo;
import com.softlabs.network.model.response.userInfo.IPData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* compiled from: UserInfoApi.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/network/api/userinfo/UserInfoApi;", "Lcom/softlabs/network/Api;", "loadCountries", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/common/Countries;", "type", "", "(Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadIpData", "Lcom/softlabs/network/model/response/userInfo/IPData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadUserInfo", "Lcom/softlabs/network/model/response/userInfo/GetInfo;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface UserInfoApi extends Api {
    @GET("data/get-countries")
    Object loadCountries(@Query("mobile") Boolean bool, Continuation<? super BaseApiResponse<Countries>> continuation);

    @GET("v2/ip-data")
    Object loadIpData(Continuation<? super BaseApiResponse<IPData>> continuation);

    @GET("v2/user/get-info")
    Object loadUserInfo(Continuation<? super BaseApiResponse<GetInfo>> continuation);

    /* compiled from: UserInfoApi.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object loadCountries$default(UserInfoApi userInfoApi, Boolean bool, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    bool = true;
                }
                return userInfoApi.loadCountries(bool, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadCountries");
        }
    }
}
