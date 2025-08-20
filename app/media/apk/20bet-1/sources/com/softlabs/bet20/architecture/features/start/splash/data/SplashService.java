package com.softlabs.bet20.architecture.features.start.splash.data;

import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.architecture.core.network.BaseResponse;
import com.softlabs.bet20.model.UpdateAppResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
/* compiled from: SplashService.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH§@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/data/SplashService;", "", "confirmToken", "Lcom/softlabs/bet20/architecture/core/network/BaseResponse;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getVersionUpdate", "Lretrofit2/Response;", "Lcom/softlabs/bet20/model/UpdateAppResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SplashService {
    @POST("user/confirm/{token}")
    Object confirmToken(@Path("token") String str, Continuation<? super BaseResponse<Object>> continuation);

    @GET(BuildConfig.VERSION_UPDATE_URL)
    Object getVersionUpdate(Continuation<? super Response<UpdateAppResponse>> continuation);
}
