package com.softlabs.bet20.architecture.features.start.verification.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.api.verification.VerificationApi;
import com.softlabs.network.model.request.verification.VerificationRequest;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendVerificationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/verification/data/SendVerificationRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/start/verification/data/SendVerificationRepository;", "api", "Lcom/softlabs/network/api/verification/VerificationApi;", "(Lcom/softlabs/network/api/verification/VerificationApi;)V", "sendVerificationCode", "Lcom/softlabs/network/retrofit/ApiResult;", "", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "", "verificationRequest", "Lcom/softlabs/network/model/request/verification/VerificationRequest;", "(ILcom/softlabs/network/model/request/verification/VerificationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SendVerificationRepositoryImpl implements SendVerificationRepository {
    public static final int $stable = 8;
    private final VerificationApi api;

    public SendVerificationRepositoryImpl(VerificationApi api) {
        Intrinsics.checkNotNullParameter(api, "api");
        this.api = api;
    }

    @Override // com.softlabs.bet20.architecture.features.start.verification.data.SendVerificationRepository
    public Object sendVerificationCode(int i, VerificationRequest verificationRequest, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new SendVerificationRepositoryImpl$sendVerificationCode$2(this, i, verificationRequest, null), continuation, 3, null);
    }
}
