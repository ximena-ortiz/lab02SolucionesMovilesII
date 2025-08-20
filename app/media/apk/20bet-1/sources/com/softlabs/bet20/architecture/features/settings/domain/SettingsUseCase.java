package com.softlabs.bet20.architecture.features.settings.domain;

import com.fredporciuncula.flow.preferences.Preference;
import com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase;
import com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManager;
import com.softlabs.network.domain.provider.UserTokenManager;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.preferences.data.LoginType;
import com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
/* compiled from: SettingsUseCase.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u0017J\u0006\u0010\u001b\u001a\u00020\u0017J\u0006\u0010\u001c\u001a\u00020\u0017J\u0006\u0010\u001d\u001a\u00020\u0017J\u001b\u0010\u001e\u001a\u00020\u000e2\b\b\u0002\u0010\r\u001a\u00020\u0017H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u000e\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0017J\u0010\u0010\"\u001a\u00020\u00172\b\u0010#\u001a\u0004\u0018\u00010\u0012J\u000e\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0010J\u000e\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u0012J\u000e\u0010*\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u0012J\u000e\u0010,\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0012J\u000e\u0010.\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0017J\u000e\u0010/\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0017J\u000e\u00100\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00061"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "timerUseCase", "Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;", "userContactDataManager", "Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;", "gamblingTimerManager", "Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManager;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;Lcom/softlabs/userinfo/domain/user/domain/userContactData/UserContactDataManager;Lcom/softlabs/bet20/architecture/features/timer/gamblingTimer/GamblingTimerManager;)V", "clearCredentials", "", "getCredentials", "Lcom/softlabs/bet20/architecture/features/settings/domain/Credentials;", "getEnvironment", "", "getRecoveryEmail", "getRecoveryPhone", "getSavedLanguage", "havePin", "", "isAllowNotifications", "isBiometricEnabled", "isFastBetEnabled", "isFirstInput", "isSystemKeyboardEnabled", "isUserRemembered", "logOut", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveAllowNotifications", "value", "saveBiometricPasswordAndGetState", "secretPassword", "saveCredentials", "credentials", "saveEnvironment", "environment", "saveLanguage", Device.JsonKeys.LOCALE, "saveRecoveryEmail", "email", "saveRecoveryPhone", "phone", "setFastBetEnabled", "setFirstInput", "setSystemKeyboardEnabled", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsUseCase {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;
    private final GamblingTimerManager gamblingTimerManager;
    private final LobbyTimerUseCase timerUseCase;
    private final UserContactDataManager userContactDataManager;
    private final UserTokenManager userTokenManager;

    public SettingsUseCase(AppPrefs appPrefs, UserTokenManager userTokenManager, LobbyTimerUseCase timerUseCase, UserContactDataManager userContactDataManager, GamblingTimerManager gamblingTimerManager) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(timerUseCase, "timerUseCase");
        Intrinsics.checkNotNullParameter(userContactDataManager, "userContactDataManager");
        Intrinsics.checkNotNullParameter(gamblingTimerManager, "gamblingTimerManager");
        this.appPrefs = appPrefs;
        this.userTokenManager = userTokenManager;
        this.timerUseCase = timerUseCase;
        this.userContactDataManager = userContactDataManager;
        this.gamblingTimerManager = gamblingTimerManager;
    }

    public final void saveCredentials(Credentials credentials) {
        Intrinsics.checkNotNullParameter(credentials, "credentials");
        if (credentials.getPassword() != null) {
            this.appPrefs.getPassword().set(credentials.getPassword());
        }
        if (credentials.getEmail() != null) {
            this.appPrefs.getEmail().set(credentials.getEmail());
        }
        if (credentials.getPhone() != null) {
            this.appPrefs.getLoginPhone().set(credentials.getPhone());
        }
        if (credentials.getPrefix() != null) {
            this.appPrefs.getLoginPrefix().set(credentials.getPrefix());
        }
        Preference<Integer> loginType = this.appPrefs.getLoginType();
        Integer type = credentials.getType();
        loginType.set(Integer.valueOf(type != null ? type.intValue() : LoginType.TYPE_EMAIL.getLoginTypeId()));
    }

    private final void clearCredentials() {
        this.appPrefs.clearCredentials();
    }

    public final Credentials getCredentials() {
        return new Credentials(this.appPrefs.getEmail().get(), this.appPrefs.getPassword().get(), this.appPrefs.getLoginPhone().get(), this.appPrefs.getLoginPrefix().get(), Integer.valueOf(this.appPrefs.getLoginType().get().intValue()));
    }

    public final boolean isBiometricEnabled() {
        String str = this.appPrefs.getSecretPasswordBiometric().get();
        return !(str == null || str.length() == 0);
    }

    public final boolean saveBiometricPasswordAndGetState(String str) {
        this.appPrefs.getSecretPasswordBiometric().set(str);
        String str2 = str;
        return !(str2 == null || str2.length() == 0);
    }

    public final boolean havePin() {
        String str = this.appPrefs.getPrivateKey().get();
        return !(str == null || StringsKt.isBlank(str));
    }

    public final boolean isUserRemembered() {
        return this.appPrefs.getUserToken().get().length() > 0;
    }

    public final String getSavedLanguage() {
        return this.appPrefs.getSavedLanguage().get();
    }

    public final void saveLanguage(String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.appPrefs.getSavedLanguage().set(locale);
    }

    public final String getEnvironment() {
        return this.appPrefs.getEnvironment().get();
    }

    public final void saveEnvironment(String environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.appPrefs.getEnvironment().set(environment);
    }

    public final boolean isAllowNotifications() {
        return this.appPrefs.isActiveNotification().get().booleanValue();
    }

    public final void saveAllowNotifications(boolean z) {
        this.appPrefs.isActiveNotification().set(Boolean.valueOf(z));
    }

    public final String getRecoveryEmail() {
        return this.appPrefs.getRecoveryEmail().get();
    }

    public final void saveRecoveryEmail(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        this.appPrefs.getRecoveryEmail().set(email);
    }

    public final String getRecoveryPhone() {
        return this.appPrefs.getRecoveryPhone().get();
    }

    public final void saveRecoveryPhone(String phone) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        this.appPrefs.getRecoveryPhone().set(phone);
    }

    public final boolean isFastBetEnabled() {
        return this.appPrefs.isActiveFastBet().get().booleanValue();
    }

    public final void setFastBetEnabled(boolean z) {
        this.appPrefs.isActiveFastBet().set(Boolean.valueOf(z));
    }

    public final boolean isSystemKeyboardEnabled() {
        return this.appPrefs.isSystemKeyboardEnabled().get().booleanValue();
    }

    public final void setSystemKeyboardEnabled(boolean z) {
        this.appPrefs.isSystemKeyboardEnabled().set(Boolean.valueOf(z));
    }

    public final boolean isFirstInput() {
        return this.appPrefs.isFirstInput().get().booleanValue();
    }

    public final void setFirstInput(boolean z) {
        this.appPrefs.isFirstInput().set(Boolean.valueOf(z));
    }

    public static /* synthetic */ Object logOut$default(SettingsUseCase settingsUseCase, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return settingsUseCase.logOut(z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object logOut(boolean r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase$logOut$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase$logOut$1 r0 = (com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase$logOut$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase$logOut$1 r0 = new com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase$logOut$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            boolean r6 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase r0 = (com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L79
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            boolean r6 = r0.Z$0
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase r2 = (com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5d
        L45:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase r7 = r5.timerUseCase
            r7.resetTimer()
            com.softlabs.bet20.architecture.features.timer.gamblingTimer.GamblingTimerManager r7 = r5.gamblingTimerManager
            r0.L$0 = r5
            r0.Z$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.resetTimer(r0)
            if (r7 != r1) goto L5c
            return r1
        L5c:
            r2 = r5
        L5d:
            android.webkit.WebStorage r7 = android.webkit.WebStorage.getInstance()
            r7.deleteAllData()
            com.softlabs.network.domain.provider.UserTokenManager r7 = r2.userTokenManager
            r7.clearToken()
            com.softlabs.userinfo.domain.user.domain.userContactData.UserContactDataManager r7 = r2.userContactDataManager
            r0.L$0 = r2
            r0.Z$0 = r6
            r0.label = r3
            java.lang.Object r7 = r7.clear(r0)
            if (r7 != r1) goto L78
            return r1
        L78:
            r0 = r2
        L79:
            if (r6 == 0) goto L7e
            r0.clearCredentials()
        L7e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase.logOut(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
