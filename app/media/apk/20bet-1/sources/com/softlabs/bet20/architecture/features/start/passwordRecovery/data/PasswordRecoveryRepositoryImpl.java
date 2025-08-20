package com.softlabs.bet20.architecture.features.start.passwordRecovery.data;

import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PasswordRecoveryRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryRepositoryImpl;", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryRepository;", "passwordRecoveryService", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryService;", "(Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/PasswordRecoveryService;)V", "checkToken", "Lcom/softlabs/network/retrofit/ApiResult;", "", "token", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "resetPasswordRequest", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/ResetPasswordRequest;", "(Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/ResetPasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendResetLink", "resendLinkRequest", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/SendResetLinkRequest;", "(Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/data/SendResetLinkRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PasswordRecoveryRepositoryImpl implements PasswordRecoveryRepository {
    public static final int $stable = 8;
    private final PasswordRecoveryService passwordRecoveryService;

    public PasswordRecoveryRepositoryImpl(PasswordRecoveryService passwordRecoveryService) {
        Intrinsics.checkNotNullParameter(passwordRecoveryService, "passwordRecoveryService");
        this.passwordRecoveryService = passwordRecoveryService;
    }

    @Override // com.softlabs.bet20.architecture.features.start.passwordRecovery.data.PasswordRecoveryRepository
    public Object resetPassword(ResetPasswordRequest resetPasswordRequest, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new PasswordRecoveryRepositoryImpl$resetPassword$2(this, resetPasswordRequest, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.start.passwordRecovery.data.PasswordRecoveryRepository
    public Object checkToken(String str, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new PasswordRecoveryRepositoryImpl$checkToken$2(this, str, null), continuation, 3, null);
    }

    @Override // com.softlabs.bet20.architecture.features.start.passwordRecovery.data.PasswordRecoveryRepository
    public Object sendResetLink(SendResetLinkRequest sendResetLinkRequest, Continuation<? super ApiResult<? extends Object>> continuation) {
        return UtilsKt.handleRequest$default(false, null, new PasswordRecoveryRepositoryImpl$sendResetLink$2(this, sendResetLinkRequest, null), continuation, 3, null);
    }
}
