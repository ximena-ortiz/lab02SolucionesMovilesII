package com.softlabs.bet20.architecture.features.start.eparaksts.data;

import com.softlabs.network.api.eparaksts.EparakstsApi;
import com.softlabs.network.model.request.eparaksts.EparakstsAuthRequest;
import com.softlabs.network.model.response.auth.AuthResponse;
import com.softlabs.network.model.response.eparaksts.EparakstsIdentityResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EparakstsRepositoryImpl.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/eparaksts/data/EparakstsRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/start/eparaksts/data/EparakstsRepository;", "api", "Lcom/softlabs/network/api/eparaksts/EparakstsApi;", "(Lcom/softlabs/network/api/eparaksts/EparakstsApi;)V", "loadEparakstsIdentity", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/eparaksts/EparakstsIdentityResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendEparakstsAuth", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "eparakstsAuthRequest", "Lcom/softlabs/network/model/request/eparaksts/EparakstsAuthRequest;", "(Lcom/softlabs/network/model/request/eparaksts/EparakstsAuthRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EparakstsRepositoryImpl implements EparakstsRepository {
    public static final int $stable = 8;
    private final EparakstsApi api;

    public EparakstsRepositoryImpl(EparakstsApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.start.eparaksts.data.EparakstsRepository
    public Object loadEparakstsIdentity(Continuation<? super ApiResult<EparakstsIdentityResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new EparakstsRepositoryImpl$loadEparakstsIdentity$2(this, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.start.eparaksts.data.EparakstsRepository
    public Object sendEparakstsAuth(EparakstsAuthRequest eparakstsAuthRequest, Continuation<? super ApiResult<AuthResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new EparakstsRepositoryImpl$sendEparakstsAuth$2(this, eparakstsAuthRequest, null), continuation, 3, null);
    }
}
