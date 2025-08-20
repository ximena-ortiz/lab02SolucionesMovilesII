package com.softlabs.bet20.architecture.features.changePassword.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.api.changePassword.ChangePasswordApi;
import com.softlabs.network.model.request.changePassword.ChangePasswordRequest;
import com.softlabs.network.model.response.changePassword.ChangePasswordResponse;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChangePasswordRepositoryImpl.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/changePassword/data/ChangePasswordRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/changePassword/data/ChangePasswordRepository;", "api", "Lcom/softlabs/network/api/changePassword/ChangePasswordApi;", "(Lcom/softlabs/network/api/changePassword/ChangePasswordApi;)V", GlobalKt.ARG_CHANGE_PASSWORD, "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/changePassword/ChangePasswordResponse;", "changePasswordRequest", "Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;", "(Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangePasswordRepositoryImpl implements ChangePasswordRepository {
    public static final int $stable = 8;
    private final ChangePasswordApi api;

    public ChangePasswordRepositoryImpl(ChangePasswordApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.changePassword.data.ChangePasswordRepository
    public Object changePassword(ChangePasswordRequest changePasswordRequest, Continuation<? super ApiResult<ChangePasswordResponse>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new ChangePasswordRepositoryImpl$changePassword$2(this, changePasswordRequest, null), continuation, 2, null);
    }
}
