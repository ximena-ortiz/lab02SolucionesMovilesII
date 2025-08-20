package com.softlabs.bet20.architecture.features.start.verification.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.model.request.verification.VerificationRequest;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: SendVerificationRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J'\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/verification/data/SendVerificationRepository;", "", "sendVerificationCode", "Lcom/softlabs/network/retrofit/ApiResult;", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "", "verificationRequest", "Lcom/softlabs/network/model/request/verification/VerificationRequest;", "(ILcom/softlabs/network/model/request/verification/VerificationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SendVerificationRepository {
    Object sendVerificationCode(int i, VerificationRequest verificationRequest, Continuation<? super ApiResult<? extends Object>> continuation);
}
