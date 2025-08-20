package com.softlabs.bet20.architecture.features.start.login.domain;

import com.softlabs.domain.userConfiguration.UserConfigurationManager;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadDefaultOddFormatUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/domain/LoadDefaultOddFormatUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/start/login/domain/LoadDefaultOddFormatUseCase;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "userConfigurationManager", "Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/domain/userConfiguration/UserConfigurationManager;)V", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadDefaultOddFormatUseCaseImpl implements LoadDefaultOddFormatUseCase {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final UserConfigurationManager userConfigurationManager;

    public LoadDefaultOddFormatUseCaseImpl(AppPrefs appPrefs, UserConfigurationManager userConfigurationManager) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(userConfigurationManager, "userConfigurationManager");
        this.appPrefs = appPrefs;
        this.userConfigurationManager = userConfigurationManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r6 = r7 instanceof com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl$execute$1
            if (r6 == 0) goto L14
            r6 = r7
            com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl$execute$1 r6 = (com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl$execute$1) r6
            int r0 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r7 = r6.label
            int r7 = r7 - r1
            r6.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl$execute$1 r6 = new com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl$execute$1
            r6.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r0 = r6.L$1
            com.softlabs.core.domain.enums.OddsFormatType$Companion r0 = (com.softlabs.core.domain.enums.OddsFormatType.Companion) r0
            java.lang.Object r6 = r6.L$0
            com.fredporciuncula.flow.preferences.Preference r6 = (com.fredporciuncula.flow.preferences.Preference) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L58
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.preferences.AppPrefs r7 = r5.appPrefs
            com.fredporciuncula.flow.preferences.Preference r7 = r7.getOddsFormat()
            com.softlabs.core.domain.enums.OddsFormatType$Companion r1 = com.softlabs.core.domain.enums.OddsFormatType.Companion
            com.softlabs.domain.userConfiguration.UserConfigurationManager r3 = r5.userConfigurationManager
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r2
            java.lang.Object r6 = r3.getUserConfiguration(r6)
            if (r6 != r0) goto L54
            return r0
        L54:
            r0 = r1
            r4 = r7
            r7 = r6
            r6 = r4
        L58:
            com.softlabs.database.entities.userConfiguration.UserConfigurationEntity r7 = (com.softlabs.database.entities.userConfiguration.UserConfigurationEntity) r7
            int r7 = r7.getOddsFormatTypeId()
            r1 = 2
            r2 = 0
            com.softlabs.core.domain.enums.OddsFormatType r7 = com.softlabs.core.domain.enums.OddsFormatType.Companion.findById$default(r0, r7, r2, r1, r2)
            r6.set(r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.login.domain.LoadDefaultOddFormatUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
