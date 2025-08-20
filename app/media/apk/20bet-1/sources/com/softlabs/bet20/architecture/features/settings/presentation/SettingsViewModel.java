package com.softlabs.bet20.architecture.features.settings.presentation;

import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.secure.domain.usecase.SaveSecretByBiometricUseCase;
import com.softlabs.userinfo.domain.user.domain.userHasPassword.UserHasPasswordManager;
import io.sentry.Session;
import javax.crypto.Cipher;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
/* compiled from: SettingsViewModel.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\r\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\u0006\u0010\u001b\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u0011J\u0006\u0010\u000f\u001a\u00020\u0019J\u0006\u0010\u001d\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\u0011J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0011J\u0010\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010$J\u001e\u0010%\u001a\u00020\u00192\b\u0010&\u001a\u0004\u0018\u00010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020 0)J\u000e\u0010*\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0011J\u000e\u0010+\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0011J\u0006\u0010,\u001a\u00020\u0019J\u0019\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0011H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010/R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u000f\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0012R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00060"}, d2 = {"Lcom/softlabs/bet20/architecture/features/settings/presentation/SettingsViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "isFastBetEnabledUseCase", "Lcom/softlabs/bet20/architecture/features/settings/presentation/IsFastBetEnabledUseCase;", "setFastBetEnabledUseCase", "Lcom/softlabs/bet20/architecture/features/settings/presentation/SetFastBetEnabledUseCase;", "userHasPasswordManager", "Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManager;", "saveSecretByBiometricUseCase", "Lcom/softlabs/secure/domain/usecase/SaveSecretByBiometricUseCase;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;Lcom/softlabs/bet20/architecture/features/settings/presentation/IsFastBetEnabledUseCase;Lcom/softlabs/bet20/architecture/features/settings/presentation/SetFastBetEnabledUseCase;Lcom/softlabs/userinfo/domain/user/domain/userHasPassword/UserHasPasswordManager;Lcom/softlabs/secure/domain/usecase/SaveSecretByBiometricUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "isFastBetEnabled", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "isFastBetEnabled$delegate", "Lkotlin/Lazy;", "userHasPassword", "getUserHasPassword", "userHasPassword$delegate", Session.JsonKeys.INIT, "Lkotlinx/coroutines/Job;", "init$app_bet20com_productionRelease", "isAllowNotifications", "isBiometricEnabled", "isFirstInput", "isSystemKeyboardEnabled", "saveAllowNotifications", "", "value", "saveBiometricPassword", "secretPassword", "", "saveSecretByBiometric", "cipher", "Ljavax/crypto/Cipher;", "onError", "Lkotlin/Function0;", "setFirstInput", "setSystemKeyboardEnabled", "toggleFastBetEnabled", "updateIsFastBetEnabled", "isEnabled", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final AppDispatchers dispatchers;
    private final Lazy isFastBetEnabled$delegate;
    private final IsFastBetEnabledUseCase isFastBetEnabledUseCase;
    private final SaveSecretByBiometricUseCase saveSecretByBiometricUseCase;
    private final SetFastBetEnabledUseCase setFastBetEnabledUseCase;
    private final SettingsUseCase settingsUseCase;
    private final Lazy userHasPassword$delegate;
    private final UserHasPasswordManager userHasPasswordManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(SettingsUseCase settingsUseCase, IsFastBetEnabledUseCase isFastBetEnabledUseCase, SetFastBetEnabledUseCase setFastBetEnabledUseCase, UserHasPasswordManager userHasPasswordManager, SaveSecretByBiometricUseCase saveSecretByBiometricUseCase, AppDispatchers dispatchers) {
        super(dispatchers);
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        Intrinsics.checkNotNullParameter(isFastBetEnabledUseCase, "isFastBetEnabledUseCase");
        Intrinsics.checkNotNullParameter(setFastBetEnabledUseCase, "setFastBetEnabledUseCase");
        Intrinsics.checkNotNullParameter(userHasPasswordManager, "userHasPasswordManager");
        Intrinsics.checkNotNullParameter(saveSecretByBiometricUseCase, "saveSecretByBiometricUseCase");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.settingsUseCase = settingsUseCase;
        this.isFastBetEnabledUseCase = isFastBetEnabledUseCase;
        this.setFastBetEnabledUseCase = setFastBetEnabledUseCase;
        this.userHasPasswordManager = userHasPasswordManager;
        this.saveSecretByBiometricUseCase = saveSecretByBiometricUseCase;
        this.dispatchers = dispatchers;
        this.isFastBetEnabled$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel$isFastBetEnabled$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.userHasPassword$delegate = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.softlabs.bet20.architecture.features.settings.presentation.SettingsViewModel$userHasPassword$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        init$app_bet20com_productionRelease();
    }

    public final MutableLiveData<Boolean> isFastBetEnabled() {
        return (MutableLiveData) this.isFastBetEnabled$delegate.getValue();
    }

    public final MutableLiveData<Boolean> getUserHasPassword() {
        return (MutableLiveData) this.userHasPassword$delegate.getValue();
    }

    public final Job init$app_bet20com_productionRelease() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), this.dispatchers.getIo(), null, new SettingsViewModel$init$1(this, null), 2, null);
        return launch$default;
    }

    /* renamed from: isFastBetEnabled  reason: collision with other method in class */
    public final Job m7052isFastBetEnabled() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), this.dispatchers.getIo(), null, new SettingsViewModel$isFastBetEnabled$4(this, null), 2, null);
        return launch$default;
    }

    public final Job toggleFastBetEnabled() {
        Job launch$default;
        launch$default = BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), this.dispatchers.getIo(), null, new SettingsViewModel$toggleFastBetEnabled$1(this, null), 2, null);
        return launch$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateIsFastBetEnabled(boolean z, Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(this.dispatchers.getMain(), new SettingsViewModel$updateIsFastBetEnabled$2(this, z, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    public final Job saveSecretByBiometric(Cipher cipher, Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(onError, "onError");
        return io(this, this.dispatchers.getIo(), new SettingsViewModel$saveSecretByBiometric$1(this, cipher, onError, null));
    }

    public final boolean saveBiometricPassword(String str) {
        return this.settingsUseCase.saveBiometricPasswordAndGetState(str);
    }

    public final boolean isBiometricEnabled() {
        return this.settingsUseCase.isBiometricEnabled();
    }

    public final boolean isAllowNotifications() {
        return this.settingsUseCase.isAllowNotifications();
    }

    public final void saveAllowNotifications(boolean z) {
        this.settingsUseCase.saveAllowNotifications(z);
    }

    public final boolean isSystemKeyboardEnabled() {
        return this.settingsUseCase.isSystemKeyboardEnabled();
    }

    public final void setSystemKeyboardEnabled(boolean z) {
        this.settingsUseCase.setSystemKeyboardEnabled(z);
    }

    public final boolean isFirstInput() {
        return this.settingsUseCase.isFirstInput();
    }

    public final void setFirstInput(boolean z) {
        this.settingsUseCase.setFirstInput(z);
    }
}
