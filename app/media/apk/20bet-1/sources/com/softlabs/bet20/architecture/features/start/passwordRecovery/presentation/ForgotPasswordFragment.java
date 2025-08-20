package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import androidx.autofill.HintConstants;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.bet20.architecture.features.configuration.map.MapLoginConfigurationKt;
import com.softlabs.bet20.architecture.features.start.registration.data.models.PhoneData;
import com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationInputFieldView;
import com.softlabs.bet20.architecture.features.start.registration.presentation.ValidationResult;
import com.softlabs.bet20.architecture.features.start.registration.presentation.epoxy.models.PhoneSectionModel;
import com.softlabs.bet20.databinding.FragmentForgotBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.preferences.data.LoginType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: ForgotPasswordFragment.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020!H\u0002J\u0018\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u001fH\u0002J\b\u0010*\u001a\u00020\u001fH\u0002J\u001a\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0018\u00100\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020!2\u0006\u0010%\u001a\u00020!H\u0002J\u001a\u00101\u001a\u00020\u001f2\b\u00102\u001a\u0004\u0018\u00010!2\u0006\u00103\u001a\u000204H\u0002J\u0010\u00105\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0003J\b\u00106\u001a\u00020\u001fH\u0002J\u0010\u00107\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0003J\u0012\u00108\u001a\u00020\u001f2\b\u0010'\u001a\u0004\u0018\u00010(H\u0002J\u0010\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020;H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\b\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001b\u0010\u001c¨\u0006<"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/ForgotPasswordFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "getAppPrefs", "()Lcom/softlabs/preferences/AppPrefs;", "appPrefs$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentForgotBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentForgotBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/PasswordRecoveryViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/PasswordRecoveryViewModel;", "viewModel$delegate", "checkIfTokenValid", "", "recoveryToken", "", "checkNew", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "checkRepeat", "repeatPassword", "checkTokenExistence", "loginConfigurationModel", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "initObservers", "initializeActionBar", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "setResetBtnStateForPassword", "setRestoreBtnStateForEmail", "input", "isEmail", "", "setUpConfirmationSent", "setUpPasswordView", "setUpRestoreView", "showLinkExpired", "updateActionBarTitle", "titleRes", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForgotPasswordFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ForgotPasswordFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentForgotBinding;", 0))};
    public static final int $stable = 8;
    private final Lazy appPrefs$delegate;
    private final ViewBindingProperty binding$delegate;
    private final Lazy navigationUtil$delegate;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy viewModel$delegate;

    public ForgotPasswordFragment() {
        super(R.layout.fragment_forgot);
        final ForgotPasswordFragment forgotPasswordFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(forgotPasswordFragment, new Function1<ForgotPasswordFragment, FragmentForgotBinding>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentForgotBinding invoke(ForgotPasswordFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentForgotBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PasswordRecoveryViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.PasswordRecoveryViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PasswordRecoveryViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function02 = function0;
                Function0 function03 = r4;
                Function0 function04 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function02.invoke()).getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PasswordRecoveryViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final ForgotPasswordFragment forgotPasswordFragment2 = this;
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(ForgotPasswordFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = forgotPasswordFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = forgotPasswordFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        this.appPrefs$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AppPrefs>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.preferences.AppPrefs, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AppPrefs invoke() {
                ComponentCallbacks componentCallbacks = forgotPasswordFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppPrefs.class), r2, r3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentForgotBinding getBinding() {
        return (FragmentForgotBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PasswordRecoveryViewModel getViewModel() {
        return (PasswordRecoveryViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    private final AppPrefs getAppPrefs() {
        return (AppPrefs) this.appPrefs$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initObservers();
        initializeActionBar();
        getBinding().progressBar.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkTokenExistence(LoginConfigurationModel loginConfigurationModel) {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(GlobalKt.ARG_RECOVERY_TOKEN) : null;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            arguments2.clear();
        }
        String str = string;
        if (str == null || str.length() == 0) {
            setUpRestoreView(loginConfigurationModel);
        } else {
            checkIfTokenValid(string);
        }
    }

    private final void initObservers() {
        getViewModel().getLoginConfigLiveData().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new ForgotPasswordFragment$initObservers$1(this)));
        Flow onEach = FlowKt.onEach(getViewModel().getErrorMessageFlow(), new ForgotPasswordFragment$initObservers$2(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
        getViewModel().getSendStatus().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                FragmentForgotBinding binding;
                PasswordRecoveryViewModel viewModel;
                binding = ForgotPasswordFragment.this.getBinding();
                binding.restoreBtn.endAnimation();
                ForgotPasswordFragment forgotPasswordFragment = ForgotPasswordFragment.this;
                viewModel = forgotPasswordFragment.getViewModel();
                LoginConfigurationModel loginConfigurationModel = viewModel.getLoginConfigurationModel();
                if (loginConfigurationModel == null) {
                    loginConfigurationModel = new LoginConfigurationModel(null, null, null, null, 15, null);
                }
                forgotPasswordFragment.setUpConfirmationSent(loginConfigurationModel);
            }
        }));
        getViewModel().getTokenStatus().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ForgotPasswordFragment.this.setUpPasswordView();
            }
        }));
        getViewModel().getResetStatus().observe(getViewLifecycleOwner(), new ForgotPasswordFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$initObservers$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                NavigationUtil navigationUtil;
                PasswordRecoveryViewModel viewModel;
                PasswordRecoveryViewModel viewModel2;
                PasswordRecoveryViewModel viewModel3;
                navigationUtil = ForgotPasswordFragment.this.getNavigationUtil();
                viewModel = ForgotPasswordFragment.this.getViewModel();
                String password = viewModel.getPassword();
                viewModel2 = ForgotPasswordFragment.this.getViewModel();
                String mail = viewModel2.getMail();
                viewModel3 = ForgotPasswordFragment.this.getViewModel();
                NavigationUtil.navigateToLogin$default(navigationUtil, password, mail, viewModel3.getPhone(), null, null, null, 56, null);
            }
        }));
    }

    private final void checkIfTokenValid(String str) {
        getBinding().restoreView.setVisibility(8);
        getBinding().messageSentView.setVisibility(8);
        getBinding().passwordView.setVisibility(8);
        getBinding().progressBar.setVisibility(0);
        getViewModel().checkToken(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLinkExpired(final LoginConfigurationModel loginConfigurationModel) {
        updateActionBarTitle(R.string.forgot_title);
        getBinding().linkExpiredView.setData(new PlaceHolderModel(PlaceHoldersUIData.LINK_EXPIRED_PLACEHOLDER, null, Integer.valueOf((int) R.string.tryAgain), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$showLinkExpired$model$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentForgotBinding binding;
                binding = ForgotPasswordFragment.this.getBinding();
                binding.linkExpiredView.setVisibility(8);
                LoginConfigurationModel loginConfigurationModel2 = loginConfigurationModel;
                if (loginConfigurationModel2 != null) {
                    ForgotPasswordFragment.this.setUpRestoreView(loginConfigurationModel2);
                }
            }
        }, null, null, 50, null));
        getBinding().progressBar.setVisibility(8);
        getBinding().linkExpiredView.setVisibility(0);
    }

    private final void updateActionBarTitle(int i) {
        CustomActionBar customActionBar = getBinding().actionBar;
        String obj = getResources().getText(i).toString();
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : true, obj, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$updateActionBarTitle$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                NavigationUtil navigationUtil;
                NavigationUtil navigationUtil2;
                userAlreadyLoggedInManager = ForgotPasswordFragment.this.getUserAlreadyLoggedInManager();
                if (userAlreadyLoggedInManager.isAuth()) {
                    navigationUtil2 = ForgotPasswordFragment.this.getNavigationUtil();
                    NavigationUtil.navigateToPin$default(navigationUtil2, null, null, null, null, null, 31, null);
                    return;
                }
                navigationUtil = ForgotPasswordFragment.this.getNavigationUtil();
                NavigationUtil.navigateToLogin$default(navigationUtil, null, null, null, null, null, null, 63, null);
            }
        }, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }

    private final void initializeActionBar() {
        updateActionBarTitle(R.string.forgot_title);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpPasswordView() {
        updateActionBarTitle(R.string.resetYourPassword);
        getBinding().restoreView.setVisibility(8);
        getBinding().progressBar.setVisibility(8);
        getBinding().passwordView.setVisibility(0);
        getBinding().resetBtn.setText(R.string.reset);
        getBinding().resetBtn.setDisabled();
        getBinding().resetBtn.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPasswordFragment.setUpPasswordView$lambda$0(ForgotPasswordFragment.this, view);
            }
        });
        TextInputEditText repeatPasswordEditText = getBinding().repeatPasswordEditText;
        Intrinsics.checkNotNullExpressionValue(repeatPasswordEditText, "repeatPasswordEditText");
        repeatPasswordEditText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$setUpPasswordView$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                FragmentForgotBinding binding;
                FragmentForgotBinding binding2;
                binding = ForgotPasswordFragment.this.getBinding();
                String valueOf = String.valueOf(binding.newPasswordEditText.getText());
                ForgotPasswordFragment.this.setResetBtnStateForPassword(valueOf, String.valueOf(charSequence));
                ForgotPasswordFragment.this.checkRepeat(valueOf, String.valueOf(charSequence));
                binding2 = ForgotPasswordFragment.this.getBinding();
                TextInputLayout repeatPasswordInputContainer = binding2.repeatPasswordInputContainer;
                Intrinsics.checkNotNullExpressionValue(repeatPasswordInputContainer, "repeatPasswordInputContainer");
                boolean z = false;
                if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        z = true;
                    }
                }
                ViewUtilsKt.setTextInputLayoutHintColor(repeatPasswordInputContainer, z ? R.color.dtWhite : R.color.dtGrayFont);
            }
        });
        TextInputEditText newPasswordEditText = getBinding().newPasswordEditText;
        Intrinsics.checkNotNullExpressionValue(newPasswordEditText, "newPasswordEditText");
        newPasswordEditText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$setUpPasswordView$$inlined$doOnTextChanged$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                FragmentForgotBinding binding;
                FragmentForgotBinding binding2;
                binding = ForgotPasswordFragment.this.getBinding();
                ForgotPasswordFragment.this.setResetBtnStateForPassword(String.valueOf(charSequence), String.valueOf(binding.repeatPasswordEditText.getText()));
                ForgotPasswordFragment.this.checkNew(String.valueOf(charSequence));
                binding2 = ForgotPasswordFragment.this.getBinding();
                TextInputLayout newPasswordInputContainer = binding2.newPasswordInputContainer;
                Intrinsics.checkNotNullExpressionValue(newPasswordInputContainer, "newPasswordInputContainer");
                boolean z = false;
                if (charSequence != null) {
                    if (charSequence.length() == 0) {
                        z = true;
                    }
                }
                ViewUtilsKt.setTextInputLayoutHintColor(newPasswordInputContainer, z ? R.color.dtWhite : R.color.dtGrayFont);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpPasswordView$lambda$0(ForgotPasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().resetBtn.startAnimation();
        this$0.getViewModel().resetPassword(String.valueOf(this$0.getBinding().repeatPasswordEditText.getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResetBtnStateForPassword(String str, String str2) {
        if (getViewModel().validatePassword(str, str2)) {
            getBinding().resetBtn.setEnabled();
        } else {
            getBinding().resetBtn.setDisabled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRestoreBtnStateForEmail(String str, boolean z) {
        boolean z2 = false;
        if (z) {
            if (getViewModel().validations().emailValid(str) instanceof ValidationResult.Success) {
                String str2 = str;
                if (str2 == null || str2.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    getBinding().restoreBtn.setEnabled();
                    return;
                }
            }
            getBinding().restoreBtn.setDisabled();
        } else if (z) {
        } else {
            if (getViewModel().validations().minLengthValid(str == null ? "" : str, 1) instanceof ValidationResult.Success) {
                String str3 = str;
                if (str3 == null || str3.length() == 0) {
                    z2 = true;
                }
                if (!z2) {
                    getBinding().restoreBtn.setEnabled();
                    return;
                }
            }
            getBinding().restoreBtn.setDisabled();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkRepeat(String str, String str2) {
        TextView fourthMust = getBinding().fourthMust;
        Intrinsics.checkNotNullExpressionValue(fourthMust, "fourthMust");
        ViewUtilsKt.setColorToText(fourthMust, !getViewModel().repeatValidationPasswordChange(str, str2) ? R.color.dtGrayFont : R.color.dtWhite);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkNew(String str) {
        TextView firstMust = getBinding().firstMust;
        Intrinsics.checkNotNullExpressionValue(firstMust, "firstMust");
        boolean firstValidationPasswordChange = getViewModel().firstValidationPasswordChange(str);
        int i = R.color.dtGrayFont;
        ViewUtilsKt.setColorToText(firstMust, !firstValidationPasswordChange ? R.color.dtGrayFont : R.color.dtWhite);
        TextView secondMust = getBinding().secondMust;
        Intrinsics.checkNotNullExpressionValue(secondMust, "secondMust");
        ViewUtilsKt.setColorToText(secondMust, !getViewModel().secondValidationPasswordChange(str) ? R.color.dtGrayFont : R.color.dtWhite);
        TextView thirdMust = getBinding().thirdMust;
        Intrinsics.checkNotNullExpressionValue(thirdMust, "thirdMust");
        if (getViewModel().thirdValidationPasswordChange(str)) {
            i = R.color.dtWhite;
        }
        ViewUtilsKt.setColorToText(thirdMust, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpConfirmationSent(LoginConfigurationModel loginConfigurationModel) {
        updateActionBarTitle(R.string.forgot_title);
        getBinding().restoreView.setVisibility(8);
        boolean z = false;
        getBinding().messageSentView.setVisibility(0);
        List<Integer> loginTypes = loginConfigurationModel.getLoginTypes();
        if (loginTypes != null && loginTypes.contains(Integer.valueOf(LoginType.TYPE_EMAIL.getLoginTypeId()))) {
            getBinding().confirmationDescription.setText(HtmlCompat.fromHtml(getString(R.string.ifProvidedEmail) + " <font color='#FFFFFF'>" + getViewModel().getEmail() + "</font> " + getString(R.string.isRegisteredInDB), 0));
            getBinding().changeBtn.setText(getString(R.string.changeMail));
        } else {
            List<Integer> loginTypes2 = loginConfigurationModel.getLoginTypes();
            if (loginTypes2 != null && loginTypes2.contains(Integer.valueOf(LoginType.TYPE_PHONE.getLoginTypeId()))) {
                z = true;
            }
            if (z) {
                getBinding().confirmationDescription.setText(getString(R.string.ifSpecifiedPhone));
                getBinding().changeBtn.setText(getString(R.string.changePhone));
            }
        }
        getBinding().confirmationTitle.setText(getString(R.string.confirmationMessage) + System.getProperty("line.separator") + getString(R.string.wasSent));
        getBinding().changeBtn.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        getBinding().changeBtn.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ForgotPasswordFragment.setUpConfirmationSent$lambda$3(ForgotPasswordFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpConfirmationSent$lambda$3(ForgotPasswordFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getBinding().restoreView.setVisibility(0);
        this$0.getBinding().messageSentView.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpRestoreView(final LoginConfigurationModel loginConfigurationModel) {
        updateActionBarTitle(R.string.forgot_title);
        getBinding().restoreView.setVisibility(0);
        getBinding().messageSentView.setVisibility(8);
        getBinding().restoreBtn.setText(R.string.restore);
        if (getAppPrefs().getAuthType().get().intValue() == LoginType.TYPE_EMAIL.getLoginTypeId()) {
            getBinding().restoreBtn.setDisabled();
            getBinding().emailView.getInputText().addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$setUpRestoreView$$inlined$addTextChangedListener$default$1
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    ForgotPasswordFragment.this.setRestoreBtnStateForEmail(String.valueOf(editable), true);
                }
            });
            PhoneSectionModel phoneSection = getBinding().phoneSection;
            Intrinsics.checkNotNullExpressionValue(phoneSection, "phoneSection");
            phoneSection.setVisibility(8);
            RegistrationInputFieldView emailView = getBinding().emailView;
            Intrinsics.checkNotNullExpressionValue(emailView, "emailView");
            emailView.setVisibility(0);
            getBinding().emailView.setAllowValidation(true);
            RegistrationInputFieldView registrationInputFieldView = getBinding().emailView;
            String string = getString(R.string.email);
            Intrinsics.checkNotNull(registrationInputFieldView);
            Intrinsics.checkNotNull(string);
            registrationInputFieldView.setUp("email", 1, string, (r25 & 8) != 0 ? null : 100, (r25 & 16) != 0 ? false : true, (r25 & 32) != 0 ? null : 32, (r25 & 64) != 0 ? null : null, (r25 & 128) != 0 ? false : true, (r25 & 256) != 0 ? false : false, (r25 & 512) != 0 ? false : false);
            getBinding().restoreBtn.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ForgotPasswordFragment.setUpRestoreView$lambda$5(ForgotPasswordFragment.this, loginConfigurationModel, view);
                }
            });
        } else if (getAppPrefs().getAuthType().get().intValue() == LoginType.TYPE_PHONE.getLoginTypeId()) {
            RegistrationInputFieldView emailView2 = getBinding().emailView;
            Intrinsics.checkNotNullExpressionValue(emailView2, "emailView");
            emailView2.setVisibility(8);
            PhoneSectionModel phoneSection2 = getBinding().phoneSection;
            Intrinsics.checkNotNullExpressionValue(phoneSection2, "phoneSection");
            phoneSection2.setVisibility(0);
            TextInputEditText inputText = getBinding().phoneSection.getPhoneView().inputText;
            Intrinsics.checkNotNullExpressionValue(inputText, "inputText");
            inputText.addTextChangedListener(new TextWatcher() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$setUpRestoreView$$inlined$addTextChangedListener$default$2
                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    ForgotPasswordFragment.this.setRestoreBtnStateForEmail(String.valueOf(editable), false);
                }
            });
            PhoneSectionModel phoneSection3 = getBinding().phoneSection;
            Intrinsics.checkNotNullExpressionValue(phoneSection3, "phoneSection");
            MapLoginConfigurationKt.initPhonePrefix(loginConfigurationModel, phoneSection3);
            getBinding().restoreBtn.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation.ForgotPasswordFragment$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ForgotPasswordFragment.setUpRestoreView$lambda$7(ForgotPasswordFragment.this, loginConfigurationModel, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpRestoreView$lambda$5(ForgotPasswordFragment this$0, LoginConfigurationModel loginConfigurationModel, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(loginConfigurationModel, "$loginConfigurationModel");
        if (this$0.getBinding().emailView.validate(1)) {
            this$0.getBinding().restoreBtn.startAnimation();
            PasswordRecoveryViewModel.sendRecoverLink$default(this$0.getViewModel(), this$0.getBinding().emailView.getText(), null, loginConfigurationModel, 2, null);
            this$0.hideKeyboard();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpRestoreView$lambda$7(ForgotPasswordFragment this$0, LoginConfigurationModel loginConfigurationModel, View view) {
        String prefix;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(loginConfigurationModel, "$loginConfigurationModel");
        String phone = this$0.getBinding().phoneSection.getPhone();
        ValidationResult notEmptyValid = this$0.getViewModel().validations().notEmptyValid(phone);
        if (notEmptyValid instanceof ValidationResult.Success) {
            PhoneData phoneData = loginConfigurationModel.getPhoneData();
            boolean z = false;
            if (phoneData != null && (prefix = phoneData.getPrefix()) != null) {
                if (prefix.length() > 0) {
                    z = true;
                }
            }
            if (z) {
                this$0.getBinding().restoreBtn.startAnimation();
                PasswordRecoveryViewModel.sendRecoverLink$default(this$0.getViewModel(), null, phone, loginConfigurationModel, 1, null);
                this$0.hideKeyboard();
            }
        } else if (notEmptyValid instanceof ValidationResult.Error) {
            this$0.getBinding().phoneSection.setPhoneError(((ValidationResult.Error) notEmptyValid).getError());
        }
    }
}
