package com.softlabs.bet20.architecture.features.start.splash.presentation;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import by.kirich1409.viewbindingdelegate.ActivityViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationPresentationModel;
import com.softlabs.bet20.architecture.features.start.registration.presentation.RegistrationViewModel;
import com.softlabs.bet20.databinding.ActivityStartBinding;
import com.softlabs.core.domain.OperationStatus;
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
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
/* compiled from: StartActivity.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u0012\u0010$\u001a\u00020!2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0012\u0010'\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J\u001a\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u0010/\u001a\u00020!2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u00020!H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001d\u0010\u001e¨\u00064"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/presentation/StartActivity;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseActivity;", "()V", "binding", "Lcom/softlabs/bet20/databinding/ActivityStartBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/ActivityStartBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "navController", "Landroidx/navigation/NavController;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "registrationModel", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "getRegistrationModel", "()Lcom/softlabs/bet20/architecture/features/start/registration/presentation/RegistrationViewModel;", "registrationModel$delegate", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/start/splash/presentation/StartActivityViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/start/splash/presentation/StartActivityViewModel;", "viewModel$delegate", "handleConfirmationTokenState", "", "tokenState", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onIntent", "intent", "Landroid/content/Intent;", "onKeyDown", "", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onNewIntent", "openBrowser", "url", "", "receiveDataFromPushInBackground", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StartActivity extends BaseActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(StartActivity.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/ActivityStartBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private NavController navController;
    private final Lazy navigationUtil$delegate;
    private final Lazy registrationModel$delegate;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy viewModel$delegate;

    public StartActivity() {
        super(R.layout.activity_start);
        final StartActivity startActivity = this;
        this.registrationModel$delegate = new ViewModelLazy(Reflection.getOrCreateKotlinClass(RegistrationViewModel.class), new Function0<ViewModelStore>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ComponentActivity.this.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = ComponentActivity.this.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        }, new Function0<CreationExtras>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function0 = Function0.this;
                if (function0 == null || (creationExtras = (CreationExtras) function0.invoke()) == null) {
                    CreationExtras defaultViewModelCreationExtras = startActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                    return defaultViewModelCreationExtras;
                }
                return creationExtras;
            }
        });
        this.binding$delegate = ActivityViewBindings.viewBindingActivityWithCallbacks(startActivity, UtilsKt.emptyVbCallback(), new Function1<StartActivity, ActivityStartBinding>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            public final ActivityStartBinding invoke(StartActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return ActivityStartBinding.bind(UtilsKt.findRootView(activity));
            }
        });
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<StartActivityViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivityViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final StartActivityViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier = r2;
                Function0 function0 = r3;
                Function0 function02 = r4;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                CreationExtras creationExtras = defaultViewModelCreationExtras;
                Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(componentActivity);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(StartActivityViewModel.class);
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                resolveViewModel = GetViewModelKt.resolveViewModel(orCreateKotlinClass, viewModelStore, (r16 & 4) != 0 ? null : null, creationExtras, (r16 & 16) != 0 ? null : qualifier, koinScope, (r16 & 64) != 0 ? null : function02);
                return resolveViewModel;
            }
        });
        final StartActivity startActivity2 = this;
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = startActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(StartActivity.this.getSupportFragmentManager().findFragmentById(R.id.navHostFragment));
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = startActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
    }

    private final RegistrationViewModel getRegistrationModel() {
        return (RegistrationViewModel) this.registrationModel$delegate.getValue();
    }

    private final ActivityStartBinding getBinding() {
        return (ActivityStartBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final StartActivityViewModel getViewModel() {
        return (StartActivityViewModel) this.viewModel$delegate.getValue();
    }

    private final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Uri data;
        super.onCreate(bundle);
        String action = getIntent().getAction();
        Intent intent = getIntent();
        if (intent != null && (data = intent.getData()) != null && Intrinsics.areEqual(action, "android.intent.action.VIEW")) {
            getViewModel().savePendingDeepLink(data);
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.dtEvent));
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.navHostFragment);
        Intrinsics.checkNotNull(findFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        this.navController = ((NavHostFragment) findFragmentById).getNavController();
        setInternetText(getBinding().internetText);
        receiveDataFromPushInBackground();
        FrameLayout topSnackHolder = getBinding().topSnackHolder;
        Intrinsics.checkNotNullExpressionValue(topSnackHolder, "topSnackHolder");
        FrameLayout frameLayout = topSnackHolder;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = getStatusBarHeight() + MetricsUtilsKt.toPix(8);
        frameLayout.setLayoutParams(layoutParams2);
        setMainSnackHolder(getBinding().topSnackHolder);
        onIntent(getIntent());
    }

    private final void onIntent(Intent intent) {
        Bundle extras;
        Bundle extras2;
        super.onNewIntent(intent);
        boolean z = false;
        if ((intent == null || (extras2 = intent.getExtras()) == null || !extras2.getBoolean(GlobalKt.ARG_IS_FROM_GUEST_SIGN_IN)) ? false : true) {
            NavigationUtil.navigateToLogin$default(getNavigationUtil(), null, null, null, null, null, true, 31, null);
        }
        if (intent != null && (extras = intent.getExtras()) != null && extras.getBoolean(GlobalKt.ARG_IS_FROM_GUEST_SIGN_UP)) {
            z = true;
        }
        if (z) {
            getNavigationUtil().navigateToRegistration();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Uri data;
        super.onNewIntent(intent);
        String action = intent != null ? intent.getAction() : null;
        if (intent == null || (data = intent.getData()) == null || !Intrinsics.areEqual(action, "android.intent.action.VIEW")) {
            return;
        }
        getViewModel().handleDeepLink(data, new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$onNewIntent$1$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                StartActivity.this.handleConfirmationTokenState(i);
            }
        }, new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$onNewIntent$1$2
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
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                StartActivity.this.getNavigationUtil().navigateToForgotPassword(it);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleConfirmationTokenState(int i) {
        if (i == 1) {
            BaseActivity.showSuccessBalloonSnack$default(this, R.string.emailConfirmed, null, BalloonSnack.BalloonIcon.EMAIL, null, 10, null);
        } else if (i != 2) {
        } else {
            BaseActivity.showErrorBalloonSnack$default(this, (int) R.string.linkExpired, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        RegistrationPresentationModel copy;
        NavDestination currentDestination;
        if (i == 4) {
            NavController navController = this.navController;
            OperationStatus.Success success = null;
            CharSequence label = (navController == null || (currentDestination = navController.getCurrentDestination()) == null) ? null : currentDestination.getLabel();
            if (Intrinsics.areEqual(label, GlobalKt.REGISTRATION_FRAGMENT_LABEL)) {
                if (getRegistrationModel().getRegistrationStateLiveData().getValue() != null) {
                    RegistrationPresentationModel registrationPresentationModel = getRegistrationModel().getRegistrationPresentationModel();
                    Integer valueOf = registrationPresentationModel != null ? Integer.valueOf(registrationPresentationModel.getScreenSteps()) : null;
                    if (valueOf == null || valueOf.intValue() != 1) {
                        MutableLiveData<OperationStatus<RegistrationPresentationModel>> registrationStateLiveData = getRegistrationModel().getRegistrationStateLiveData();
                        RegistrationPresentationModel registrationPresentationModel2 = getRegistrationModel().getRegistrationPresentationModel();
                        if (registrationPresentationModel2 != null) {
                            copy = registrationPresentationModel2.copy((r44 & 1) != 0 ? registrationPresentationModel2.bonuses : null, (r44 & 2) != 0 ? registrationPresentationModel2.selectedBonus : 0, (r44 & 4) != 0 ? registrationPresentationModel2.fields : null, (r44 & 8) != 0 ? registrationPresentationModel2.countryCode : null, (r44 & 16) != 0 ? registrationPresentationModel2.currency : null, (r44 & 32) != 0 ? registrationPresentationModel2.country : null, (r44 & 64) != 0 ? registrationPresentationModel2.provinceId : null, (r44 & 128) != 0 ? registrationPresentationModel2.province : null, (r44 & 256) != 0 ? registrationPresentationModel2.globalValidationsCount : 0, (r44 & 512) != 0 ? registrationPresentationModel2.bonusesEnabled : false, (r44 & 1024) != 0 ? registrationPresentationModel2.promotionsEnabled : false, (r44 & 2048) != 0 ? registrationPresentationModel2.promotionSwitchSelected : false, (r44 & 4096) != 0 ? registrationPresentationModel2.nationalitySwitchSelected : false, (r44 & 8192) != 0 ? registrationPresentationModel2.nationalitySwitchEnabled : false, (r44 & 16384) != 0 ? registrationPresentationModel2.onNationalityClick : null, (r44 & 32768) != 0 ? registrationPresentationModel2.passwordData : null, (r44 & 65536) != 0 ? registrationPresentationModel2.phoneData : null, (r44 & 131072) != 0 ? registrationPresentationModel2.gpsAdId : null, (r44 & 262144) != 0 ? registrationPresentationModel2.privatePolicyLinkText : null, (r44 & 524288) != 0 ? registrationPresentationModel2.termsConditionLinkText : null, (r44 & 1048576) != 0 ? registrationPresentationModel2.requiredAge : 0, (r44 & 2097152) != 0 ? registrationPresentationModel2.defaultBetLimit : null, (r44 & 4194304) != 0 ? registrationPresentationModel2.allAllowedBetLimits : null, (r44 & 8388608) != 0 ? registrationPresentationModel2.emailData : null, (r44 & 16777216) != 0 ? registrationPresentationModel2.registrationConfiguration : null, (r44 & 33554432) != 0 ? registrationPresentationModel2.screenSteps : 1);
                            success = new OperationStatus.Success(copy);
                        }
                        registrationStateLiveData.postValue(success);
                    } else {
                        NavController navController2 = this.navController;
                        if (navController2 != null) {
                            navController2.popBackStack();
                        }
                    }
                }
            } else if (Intrinsics.areEqual(label, GlobalKt.COUNTRY_BLOCKED_FRAGMENT_LABEL)) {
                NavController navController3 = this.navController;
                if (navController3 != null) {
                    navController3.popBackStack();
                }
                NavController navController4 = this.navController;
                if (navController4 != null) {
                    navController4.popBackStack();
                }
            } else if (Intrinsics.areEqual(label, GlobalKt.FORGOT_FRAGMENT_LABEL)) {
                if (getUserAlreadyLoggedInManager().isAuth()) {
                    NavigationUtil.navigateToPin$default(getNavigationUtil(), null, null, null, null, null, 31, null);
                } else {
                    NavigationUtil.navigateToLogin$default(getNavigationUtil(), null, null, null, null, null, null, 63, null);
                }
            } else if (Intrinsics.areEqual(label, GlobalKt.LOGIN_FRAGMENT_LABEL)) {
                showExitDialog();
            } else if (Intrinsics.areEqual(label, GlobalKt.PIN_FRAGMENT_LABEL)) {
                getViewModel().handlePinState(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.start.splash.presentation.StartActivity$onKeyDown$2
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
                        StartActivity.this.finishAndRemoveTask();
                    }
                });
            } else {
                if (Intrinsics.areEqual(label, GlobalKt.ACCOUNT_BLOCKED_ID_FRAGMENT_LABEL) ? true : Intrinsics.areEqual(label, GlobalKt.REGISTRATION_COMPLETE_FRAGMENT_LABEL) ? true : Intrinsics.areEqual(label, GlobalKt.KEYBOARD_TYPE_FRAGMENT_LABEL)) {
                    finishAndRemoveTask();
                } else if (Intrinsics.areEqual(label, GlobalKt.VERIFICATION_FRAGMENT_LABEL)) {
                    NavigationUtil.navigateToLogin$default(getNavigationUtil(), null, null, null, null, null, null, 63, null);
                } else {
                    NavController navController5 = this.navController;
                    if (navController5 != null) {
                        navController5.popBackStack();
                    }
                }
            }
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private final void receiveDataFromPushInBackground() {
        Bundle extras = getIntent().getExtras();
        Object obj = extras != null ? extras.get("url") : null;
        if (obj instanceof String) {
            openBrowser((String) obj);
        }
    }

    private final void openBrowser(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }
}
