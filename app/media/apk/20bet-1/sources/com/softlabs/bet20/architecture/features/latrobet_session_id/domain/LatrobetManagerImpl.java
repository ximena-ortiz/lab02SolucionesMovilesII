package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.domain.userConfiguration.UserConfigurationManager;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LatrobetManager.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0011\u0010\r\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0010\u001a\u00020\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u0011\u0010\u0011\u001a\u00020\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LatrobetManagerImpl;", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LatrobetManager;", "loadLatrobetSessionIdUseCase", "Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LoadLatrobetSessionIdUseCase;", "languageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "userConfigurationManager", "Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "(Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LoadLatrobetSessionIdUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;)V", "createLatrobetUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSessionId", "isRacingEnabled", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LatrobetManagerImpl implements LatrobetManager {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final AppLanguageManager languageManager;
    private final LoadLatrobetSessionIdUseCase loadLatrobetSessionIdUseCase;
    private final UserAlreadyLoggedInManager userAlreadyLoggedInManager;
    private final UserConfigurationManager userConfigurationManager;

    public LatrobetManagerImpl(LoadLatrobetSessionIdUseCase loadLatrobetSessionIdUseCase, AppLanguageManager languageManager, UserConfigurationManager userConfigurationManager, AppPrefs appPrefs, UserAlreadyLoggedInManager userAlreadyLoggedInManager) {
        Intrinsics.checkNotNullParameter(loadLatrobetSessionIdUseCase, "loadLatrobetSessionIdUseCase");
        Intrinsics.checkNotNullParameter(languageManager, "languageManager");
        Intrinsics.checkNotNullParameter(userConfigurationManager, "userConfigurationManager");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        this.loadLatrobetSessionIdUseCase = loadLatrobetSessionIdUseCase;
        this.languageManager = languageManager;
        this.userConfigurationManager = userConfigurationManager;
        this.appPrefs = appPrefs;
        this.userAlreadyLoggedInManager = userAlreadyLoggedInManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ca  */
    @Override // com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object createLatrobetUrl(kotlin.coroutines.Continuation<? super java.lang.String> r14) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl.createLatrobetUrl(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isRacingEnabled(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$isRacingEnabled$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$isRacingEnabled$1 r0 = (com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$isRacingEnabled$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$isRacingEnabled$1 r0 = new com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$isRacingEnabled$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.domain.userConfiguration.UserConfigurationManager r5 = r4.userConfigurationManager
            r0.label = r3
            java.lang.Object r5 = r5.getUserConfiguration(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r5 = (com.softlabs.database.entities.userConfiguration.UserConfigurationEntity) r5
            boolean r5 = r5.isRacingEnabled()
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl.isRacingEnabled(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getSessionId(kotlin.coroutines.Continuation<? super java.lang.String> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$getSessionId$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$getSessionId$1 r0 = (com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$getSessionId$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$getSessionId$1 r0 = new com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl$getSessionId$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LoadLatrobetSessionIdUseCase r5 = r4.loadLatrobetSessionIdUseCase
            com.softlabs.core.domain.UseCase r5 = (com.softlabs.core.domain.UseCase) r5
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r0.label = r3
            java.lang.Object r5 = r5.execute(r2, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            com.softlabs.core.domain.OperationStatus r5 = (com.softlabs.core.domain.OperationStatus) r5
            boolean r0 = r5 instanceof com.softlabs.core.domain.OperationStatus.Success
            if (r0 == 0) goto L53
            com.softlabs.core.domain.OperationStatus$Success r5 = (com.softlabs.core.domain.OperationStatus.Success) r5
            java.lang.Object r5 = r5.getData()
            java.lang.String r5 = (java.lang.String) r5
            goto L55
        L53:
            java.lang.String r5 = ""
        L55:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.latrobet_session_id.domain.LatrobetManagerImpl.getSessionId(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
