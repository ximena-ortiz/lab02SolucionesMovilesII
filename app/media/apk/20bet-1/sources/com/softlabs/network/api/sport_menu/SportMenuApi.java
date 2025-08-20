package com.softlabs.network.api.sport_menu;

import com.softlabs.network.Api;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.sport_menu.SportLeagueData;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.http.GET;
import retrofit2.http.Path;
/* compiled from: SportMenuApi.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/network/api/sport_menu/SportMenuApi;", "Lcom/softlabs/network/Api;", "getSportMenuLine", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/sport_menu/SportLeagueData;", "lang", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportMenuLive", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SportMenuApi extends Api {
    @GET("v3/menu/line/{lang}")
    Object getSportMenuLine(@Path("lang") String str, Continuation<? super BaseApiResponse<SportLeagueData>> continuation);

    @GET("v2/menu/live/{lang}")
    Object getSportMenuLive(@Path("lang") String str, Continuation<? super BaseApiResponse<SportLeagueData>> continuation);
}
