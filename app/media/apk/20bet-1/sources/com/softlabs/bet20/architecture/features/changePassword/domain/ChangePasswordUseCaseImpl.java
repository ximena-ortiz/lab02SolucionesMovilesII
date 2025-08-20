package com.softlabs.bet20.architecture.features.changePassword.domain;

import androidx.autofill.HintConstants;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.changePassword.data.ChangePasswordRepository;
import com.softlabs.bet20.architecture.features.settings.domain.Credentials;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.network.model.request.changePassword.ChangePasswordRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChangePasswordUseCaseImpl.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/changePassword/domain/ChangePasswordUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/changePassword/domain/ChangePasswordUseCase;", "changePasswordRepository", "Lcom/softlabs/bet20/architecture/features/changePassword/data/ChangePasswordRepository;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "(Lcom/softlabs/bet20/architecture/features/changePassword/data/ChangePasswordRepository;Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "", "input", "Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;", "(Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshCredentials", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangePasswordUseCaseImpl implements ChangePasswordUseCase {
    public static final int $stable = 8;
    private final ChangePasswordRepository changePasswordRepository;
    private final ResourceProvider resourceProvider;
    private final SettingsUseCase settingsUseCase;
    private final UserTokenManager userTokenManager;

    public ChangePasswordUseCaseImpl(ChangePasswordRepository changePasswordRepository, UserTokenManager userTokenManager, SettingsUseCase settingsUseCase, ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(changePasswordRepository, "changePasswordRepository");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.changePasswordRepository = changePasswordRepository;
        this.userTokenManager = userTokenManager;
        this.settingsUseCase = settingsUseCase;
        this.resourceProvider = resourceProvider;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(ChangePasswordRequest changePasswordRequest, Continuation<? super OperationStatus<? extends Unit>> continuation) {
        return execute2(changePasswordRequest, (Continuation<? super OperationStatus<Unit>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.network.model.request.changePassword.ChangePasswordRequest r5, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<kotlin.Unit>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.L$1
            com.softlabs.network.model.request.changePassword.ChangePasswordRequest r5 = (com.softlabs.network.model.request.changePassword.ChangePasswordRequest) r5
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl r0 = (com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4d
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.changePassword.data.ChangePasswordRepository r6 = r4.changePasswordRepository
            r0.L$0 = r4
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r6.changePassword(r5, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            r0 = r4
        L4d:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto L7b
            java.lang.String r5 = r5.getPassword()
            r0.refreshCredentials(r5)
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r5 = r6.getValue()
            com.softlabs.network.model.response.changePassword.ChangePasswordResponse r5 = (com.softlabs.network.model.response.changePassword.ChangePasswordResponse) r5
            java.lang.String r5 = r5.getToken()
            com.softlabs.network.domain.provider.UserTokenManager r6 = r0.userTokenManager
            com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider r0 = r0.resourceProvider
            android.content.Context r0 = r0.getContext()
            com.softlabs.bet20.architecture.core.common.workers.StartRefreshWorkerKt.startRefreshWorker(r5, r6, r0)
            com.softlabs.core.domain.OperationStatus$Success r5 = new com.softlabs.core.domain.OperationStatus$Success
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            r5.<init>(r6)
            com.softlabs.core.domain.OperationStatus r5 = (com.softlabs.core.domain.OperationStatus) r5
            goto L8c
        L7b:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L8d
            com.softlabs.core.domain.OperationStatus$Error r5 = new com.softlabs.core.domain.OperationStatus$Error
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r6)
            com.softlabs.core.domain.OperationStatus r5 = (com.softlabs.core.domain.OperationStatus) r5
        L8c:
            return r5
        L8d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCaseImpl.execute2(com.softlabs.network.model.request.changePassword.ChangePasswordRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void refreshCredentials(String str) {
        this.settingsUseCase.saveCredentials(new Credentials(null, str, null, null, null, 29, null));
    }
}
