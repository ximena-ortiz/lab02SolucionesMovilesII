package com.softlabs.bet20.architecture.features.changePassword.presentation;

import androidx.autofill.HintConstants;
import androidx.lifecycle.MutableLiveData;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.features.changePassword.domain.ChangePasswordUseCase;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationResult;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationsProvider;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
/* compiled from: ChangePasswordViewModel.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0015\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0017J\u0016\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0017J\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0017J\u0016\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017R'\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/changePassword/presentation/ChangePasswordViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "validationsProvider", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;", "changePasswordUseCase", "Lcom/softlabs/bet20/architecture/features/changePassword/domain/ChangePasswordUseCase;", "(Lcom/softlabs/bet20/architecture/features/start/registration/presentation/ValidationsProvider;Lcom/softlabs/bet20/architecture/features/changePassword/domain/ChangePasswordUseCase;)V", "changePasswordStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/softlabs/core/domain/OperationStatus;", "", "getChangePasswordStateLiveData", "()Landroidx/lifecycle/MutableLiveData;", "changePasswordStateLiveData$delegate", "Lkotlin/Lazy;", "hasPassword", "", "getHasPassword", "()Z", "setHasPassword", "(Z)V", GlobalKt.ARG_CHANGE_PASSWORD, "currentPassword", "", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "firstValidationPasswordChange", "input", "repeatValidationPasswordChange", "repeat", "secondValidationPasswordChange", "thirdValidationPasswordChange", "validatePassword", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ChangePasswordViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final Lazy changePasswordStateLiveData$delegate;
    private final ChangePasswordUseCase changePasswordUseCase;
    private boolean hasPassword;
    private final ValidationsProvider validationsProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangePasswordViewModel(ValidationsProvider validationsProvider, ChangePasswordUseCase changePasswordUseCase) {
        super(null, 1, null);
        Intrinsics.checkNotNullParameter(validationsProvider, "validationsProvider");
        Intrinsics.checkNotNullParameter(changePasswordUseCase, "changePasswordUseCase");
        this.validationsProvider = validationsProvider;
        this.changePasswordUseCase = changePasswordUseCase;
        this.hasPassword = true;
        this.changePasswordStateLiveData$delegate = LazyKt.lazy(new Function0<MutableLiveData<OperationStatus<? extends Unit>>>() { // from class: com.softlabs.bet20.architecture.features.changePassword.presentation.ChangePasswordViewModel$special$$inlined$lazyLiveData$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<OperationStatus<? extends Unit>> invoke() {
                return new MutableLiveData<>();
            }
        });
    }

    public final boolean getHasPassword() {
        return this.hasPassword;
    }

    public final void setHasPassword(boolean z) {
        this.hasPassword = z;
    }

    public final MutableLiveData<OperationStatus<Unit>> getChangePasswordStateLiveData() {
        return (MutableLiveData) this.changePasswordStateLiveData$delegate.getValue();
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

    public final void changePassword(String str, String newPassword) {
        Intrinsics.checkNotNullParameter(newPassword, "newPassword");
        getChangePasswordStateLiveData().postValue(OperationStatus.Loading.INSTANCE);
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), Dispatchers.getIO().plus(getDefaultExceptionHandler()), null, new ChangePasswordViewModel$changePassword$1(this, newPassword, str, null), 2, null);
    }
}
