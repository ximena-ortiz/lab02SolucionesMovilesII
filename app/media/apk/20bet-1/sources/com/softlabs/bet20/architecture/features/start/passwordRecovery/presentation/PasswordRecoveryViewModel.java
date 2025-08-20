package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import androidx.autofill.HintConstants;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.settings.domain.SettingsUseCase;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.CheckRecoveryTokenUseCase;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.PasswordRecoveryUseCase;
import com.softlabs.bet20.architecture.features.start.passwordRecovery.domain.SendResetLinkUseCase;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationResult;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.preferences.data.LoginType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Dispatchers;
/* compiled from: PasswordRecoveryViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u000e\u0010,\u001a\u00020-2\u0006\u0010&\u001a\u00020\u0010J\u000e\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0010J\b\u00101\u001a\u0004\u0018\u00010\u0018J\u0006\u00102\u001a\u00020\u0010J\u0006\u00103\u001a\u00020-J\u0006\u00104\u001a\u00020\u0010J\u0006\u00105\u001a\u00020/J\u0016\u00106\u001a\u00020/2\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0010J\u000e\u00109\u001a\u00020-2\u0006\u0010\u001d\u001a\u00020\u0010J\u000e\u0010:\u001a\u00020/2\u0006\u00100\u001a\u00020\u0010J&\u0010;\u001a\u00020-2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u00102\u0006\u0010=\u001a\u00020\u0018J\u000e\u0010>\u001a\u00020/2\u0006\u00100\u001a\u00020\u0010J\u0016\u0010?\u001a\u00020/2\u0006\u00107\u001a\u00020\u00102\u0006\u00108\u001a\u00020\u0010J\u0006\u0010@\u001a\u00020\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R'\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0012\"\u0004\b\u001f\u0010\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b!\u0010\u001aR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00100\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b$\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0012\"\u0004\b(\u0010\u0014R!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00100\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\u001c\u001a\u0004\b*\u0010\u001aR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/PasswordRecoveryViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "settingsUseCase", "Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;", "passwordRecoveryUseCase", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/PasswordRecoveryUseCase;", "loginConfigurationManager", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "validationsProvider", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "sendResetLinkUseCase", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/SendResetLinkUseCase;", "checkRecoveryTokenUseCase", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/CheckRecoveryTokenUseCase;", "(Lcom/softlabs/bet20/architecture/features/settings/domain/SettingsUseCase;Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/PasswordRecoveryUseCase;Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/SendResetLinkUseCase;Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/domain/CheckRecoveryTokenUseCase;)V", "email", "", "getEmail", "()Ljava/lang/String;", "setEmail", "(Ljava/lang/String;)V", "loginConfigLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "getLoginConfigLiveData", "()Landroidx/lifecycle/MutableLiveData;", "loginConfigLiveData$delegate", "Lkotlin/Lazy;", "password", "getPassword", "setPassword", "resetStatus", "getResetStatus", "resetStatus$delegate", "sendStatus", "getSendStatus", "sendStatus$delegate", "token", "getToken", "setToken", "tokenStatus", "getTokenStatus", "tokenStatus$delegate", "checkToken", "", "firstValidationPasswordChange", "", "input", "getLoginConfigurationModel", "getMail", "getOrLoadLoginConfig", "getPhone", "isUserRemembered", "repeatValidationPasswordChange", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "repeat", "resetPassword", "secondValidationPasswordChange", "sendRecoverLink", "phone", "loginConfigurationModel", "thirdValidationPasswordChange", "validatePassword", "validations", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PasswordRecoveryViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final CheckRecoveryTokenUseCase checkRecoveryTokenUseCase;
    private String email;
    private final Lazy loginConfigLiveData$delegate;
    private final LoginConfigurationManager loginConfigurationManager;
    private String password;
    private final PasswordRecoveryUseCase passwordRecoveryUseCase;
    private final Lazy resetStatus$delegate;
    private final SendResetLinkUseCase sendResetLinkUseCase;
    private final Lazy sendStatus$delegate;
    private final SettingsUseCase settingsUseCase;
    private String token;
    private final Lazy tokenStatus$delegate;
    private final ValidationsProvider validationsProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryViewModel(SettingsUseCase settingsUseCase, PasswordRecoveryUseCase passwordRecoveryUseCase, LoginConfigurationManager loginConfigurationManager, ValidationsProvider validationsProvider, SendResetLinkUseCase sendResetLinkUseCase, CheckRecoveryTokenUseCase checkRecoveryTokenUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(settingsUseCase, "settingsUseCase");
        Intrinsics.checkNotNullParameter(passwordRecoveryUseCase, "passwordRecoveryUseCase");
        Intrinsics.checkNotNullParameter(loginConfigurationManager, "loginConfigurationManager");
        Intrinsics.checkNotNullParameter(validationsProvider, "validationsProvider");
        Intrinsics.checkNotNullParameter(sendResetLinkUseCase, "sendResetLinkUseCase");
        Intrinsics.checkNotNullParameter(checkRecoveryTokenUseCase, "checkRecoveryTokenUseCase");
        this.settingsUseCase = settingsUseCase;
        this.passwordRecoveryUseCase = passwordRecoveryUseCase;
        this.loginConfigurationManager = loginConfigurationManager;
        this.validationsProvider = validationsProvider;
        this.sendResetLinkUseCase = sendResetLinkUseCase;
        this.checkRecoveryTokenUseCase = checkRecoveryTokenUseCase;
        this.tokenStatus$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$tokenStatus$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.sendStatus$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$sendStatus$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.resetStatus$delegate = LazyKt.lazy(new Function0<MutableLiveData<String>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$resetStatus$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<String> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.loginConfigLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends LoginConfigurationModel>>>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel$loginConfigLiveData$2
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: invoke */
            public final MutableLiveData<OperationStatus<? extends LoginConfigurationModel>> invoke2() {
                return new MutableLiveData<>();
            }
        });
        this.email = "";
        this.token = "";
        this.password = "";
        getOrLoadLoginConfig();
    }

    public final MutableLiveData<String> getTokenStatus() {
        return (MutableLiveData) this.tokenStatus$delegate.getValue();
    }

    public final MutableLiveData<String> getSendStatus() {
        return (MutableLiveData) this.sendStatus$delegate.getValue();
    }

    public final MutableLiveData<String> getResetStatus() {
        return (MutableLiveData) this.resetStatus$delegate.getValue();
    }

    public final MutableLiveData<OperationStatus<LoginConfigurationModel>> getLoginConfigLiveData() {
        return (MutableLiveData) this.loginConfigLiveData$delegate.getValue();
    }

    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    public final String getPassword() {
        return this.password;
    }

    public final void setPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.password = str;
    }

    public final ValidationsProvider validations() {
        return this.validationsProvider;
    }

    public final boolean isUserRemembered() {
        return this.settingsUseCase.isUserRemembered();
    }

    public final String getMail() {
        return this.settingsUseCase.getRecoveryEmail();
    }

    public final String getPhone() {
        return this.settingsUseCase.getRecoveryPhone();
    }

    public final boolean firstValidationPasswordChange(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.validationsProvider.firstPasswordConditionValid(input) instanceof ValidationResult.Success;
    }

    public final boolean secondValidationPasswordChange(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.validationsProvider.secondPasswordConditionValid(input) instanceof ValidationResult.Success;
    }

    public final boolean thirdValidationPasswordChange(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return this.validationsProvider.thirdPasswordConditionValid(input) instanceof ValidationResult.Success;
    }

    public final boolean repeatValidationPasswordChange(String newPassword, String repeat) {
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        return this.validationsProvider.fourthPasswordConditionValid(newPassword, repeat) instanceof ValidationResult.Success;
    }

    public final boolean validatePassword(String newPassword, String repeat) {
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        Intrinsics.checkNotNullParameter(repeat, "repeat");
        return this.validationsProvider.validatePasswords(newPassword, repeat) instanceof ValidationResult.Success;
    }

    public final LoginConfigurationModel getLoginConfigurationModel() {
        OperationStatus<LoginConfigurationModel> value = getLoginConfigLiveData().getValue();
        OperationStatus.Success success = value instanceof OperationStatus.Success ? (OperationStatus.Success) value : null;
        if (success != null) {
            return (LoginConfigurationModel) success.getData();
        }
        return null;
    }

    public final void getOrLoadLoginConfig() {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new PasswordRecoveryViewModel$getOrLoadLoginConfig$1(this, null), 3, null);
    }

    public static /* synthetic */ void sendRecoverLink$default(PasswordRecoveryViewModel passwordRecoveryViewModel, String str, String str2, LoginConfigurationModel loginConfigurationModel, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        passwordRecoveryViewModel.sendRecoverLink(str, str2, loginConfigurationModel);
    }

    public final void sendRecoverLink(String str, String str2, LoginConfigurationModel loginConfigurationModel) {
        Intrinsics.checkNotNullParameter(loginConfigurationModel, "loginConfigurationModel");
        List<Integer> loginTypes = loginConfigurationModel.getLoginTypes();
        boolean z = loginTypes != null && loginTypes.contains(Integer.valueOf(LoginType.TYPE_EMAIL.getLoginTypeId()));
        if (z) {
            String str3 = str != null ? str : "";
            this.email = str3;
            this.settingsUseCase.saveRecoveryEmail(str3);
        } else {
            this.settingsUseCase.saveRecoveryPhone(str2 != null ? str2 : "");
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new PasswordRecoveryViewModel$sendRecoverLink$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this)), null, new PasswordRecoveryViewModel$sendRecoverLink$1(this, z, str, str2, null), 2, null);
    }

    public final void resetPassword(String password) {
        Intrinsics.checkNotNullParameter(password, "password");
        this.password = password;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new PasswordRecoveryViewModel$resetPassword$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this)), null, new PasswordRecoveryViewModel$resetPassword$1(this, password, null), 2, null);
    }

    public final void checkToken(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.token = token;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(new PasswordRecoveryViewModel$checkToken$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this)), null, new PasswordRecoveryViewModel$checkToken$1(this, token, null), 2, null);
    }
}
