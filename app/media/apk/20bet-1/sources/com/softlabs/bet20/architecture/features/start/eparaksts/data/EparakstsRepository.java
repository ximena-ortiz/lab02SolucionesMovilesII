package com.softlabs.bet20.architecture.features.start.eparaksts.data;

import com.softlabs.network.model.request.eparaksts.EparakstsAuthRequest;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.model.response.eparaksts.EparakstsIdentityResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: EparakstsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u00032\u0006\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/eparaksts/data/EparakstsRepository;", "", "loadEparakstsIdentity", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/eparaksts/EparakstsIdentityResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEparakstsAuth", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "eparakstsAuthRequest", "Lcom/softlabs/network/model/request/eparaksts/EparakstsAuthRequest;", "(Lcom/softlabs/network/model/request/eparaksts/EparakstsAuthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface EparakstsRepository {
    Object loadEparakstsIdentity(Continuation<? super ApiResult<EparakstsIdentityResponse>> continuation);

    Object sendEparakstsAuth(EparakstsAuthRequest eparakstsAuthRequest, Continuation<? super ApiResult<AuthResponse>> continuation);
}
