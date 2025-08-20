package com.softlabs.bet20.architecture.features.start.passwordRecovery.data;

import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: PasswordRecoveryRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\b\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\f\u001a\u00020\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryRepository;", "", "checkToken", "Lcom/softlabs/network/retrofit/ApiResult;", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "resetPasswordRequest", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/ResetPasswordRequest;", "(Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/ResetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendResetLink", "resendLinkRequest", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/SendResetLinkRequest;", "(Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/SendResetLinkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PasswordRecoveryRepository {
    Object checkToken(String str, Continuation<? super ApiResult<? extends Object>> continuation);

    Object resetPassword(ResetPasswordRequest resetPasswordRequest, Continuation<? super ApiResult<? extends Object>> continuation);

    Object sendResetLink(SendResetLinkRequest sendResetLinkRequest, Continuation<? super ApiResult<? extends Object>> continuation);
}
