package com.softlabs.bet20.architecture.features.settings.domain;

import com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository;
import com.softlabs.preferences.AppPrefs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadUserRemotePreferencesUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/domain/LoadUserRemotePreferencesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/settings/domain/LoadUserRemotePreferencesUseCase;", "userInfoRepository", "Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/bet20/architecture/features/userInfo/data/UserInfoRepository;Lcom/softlabs/preferences/AppPrefs;)V", "execute", "Lcom/softlabs/network/model/response/userSettings/UserRemotePreferences;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadUserRemotePreferencesUseCaseImpl implements LoadUserRemotePreferencesUseCase {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final UserInfoRepository userInfoRepository;

    public LoadUserRemotePreferencesUseCaseImpl(UserInfoRepository userInfoRepository, AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(userInfoRepository, "userInfoRepository");
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.userInfoRepository = userInfoRepository;
        this.appPrefs = appPrefs;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r4, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.userSettings.UserRemotePreferences> r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl$execute$1
            if (r4 == 0) goto L14
            r4 = r5
            com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl$execute$1 r4 = (com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl$execute$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r5 = r4.label
            int r5 = r5 - r1
            r4.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl$execute$1 r4 = new com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl$execute$1
            r4.<init>(r3, r5)
        L19:
            java.lang.Object r5 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            java.lang.Object r4 = r4.L$0
            com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl r4 = (com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.userInfo.data.UserInfoRepository r5 = r3.userInfoRepository
            r4.L$0 = r3
            r4.label = r2
            java.lang.Object r5 = r5.fetchUserRemotePreferences(r4)
            if (r5 != r0) goto L46
            return r0
        L46:
            r4 = r3
        L47:
            com.softlabs.network.model.response.BaseApiResponse r5 = (com.softlabs.network.model.response.BaseApiResponse) r5
            java.lang.Object r5 = r5.getData()
            com.softlabs.network.model.response.userSettings.UserRemotePreferences r5 = (com.softlabs.network.model.response.userSettings.UserRemotePreferences) r5
            com.softlabs.preferences.AppPrefs r4 = r4.appPrefs
            com.fredporciuncula.flow.preferences.Preference r4 = r4.getOddsFormat()
            if (r5 == 0) goto L5d
            com.softlabs.core.domain.enums.OddsFormatType r0 = r5.getOddsFormat()
            if (r0 != 0) goto L5f
        L5d:
            com.softlabs.core.domain.enums.OddsFormatType r0 = com.softlabs.core.domain.enums.OddsFormatType.ODDS_FORMAT_DECIMAL
        L5f:
            r4.set(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.domain.LoadUserRemotePreferencesUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
