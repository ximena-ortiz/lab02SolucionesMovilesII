package com.softlabs.bet20.architecture.features.home.presentation;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.MenuKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.ActivityKt;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.BottomNavigationViewKt;
import by.kirich1409.viewbindingdelegate.ActivityViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.MetricsUtilsKt;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.betslip.presentation.FastBetDialog;
import com.softlabs.bet20.architecture.features.comboboost.ComboBoostOddManager;
import com.softlabs.bet20.architecture.features.coupon.domain.BetInCouponDomainModule;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.couponView.presentation.CouponView;
import com.softlabs.bet20.architecture.features.deep_links.DeepLinkAction;
import com.softlabs.bet20.architecture.features.environmentControl.FeaturesControl;
import com.softlabs.bet20.architecture.features.home.domain.domainLocal.BackgroundTimeState;
import com.softlabs.bet20.architecture.features.keyboardType.presentation.KeyboardTypeFragmentKt;
import com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase;
import com.softlabs.bet20.databinding.ActivityHomeBinding;
import com.softlabs.bet20.extensions.LiveDataKt;
import com.softlabs.core.domain.enums.OddsFormatType;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.core_ui.presentation.components.text.ComboBoostFlyingOdd;
import com.softlabs.userinfo.domain.user.domain.BanData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import timber.log.Timber;
/* compiled from: HomeActivity.kt */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0015J\u0015\u0010?\u001a\u00020=2\b\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u00020=H\u0002J\u000e\u0010D\u001a\u00020=2\u0006\u0010>\u001a\u00020\u0015J\b\u0010E\u001a\u00020=H\u0002J\u0010\u0010F\u001a\u00020=2\u0006\u0010G\u001a\u00020HH\u0002J\u0012\u0010I\u001a\u00020=2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\b\u0010J\u001a\u00020=H\u0002J\b\u0010K\u001a\u00020=H\u0002J\u0012\u0010L\u001a\u00020=2\b\u0010M\u001a\u0004\u0018\u00010NH\u0014J\u0010\u0010O\u001a\u00020=2\u0006\u0010G\u001a\u00020HH\u0002J\u001a\u0010P\u001a\u00020\u00152\u0006\u0010Q\u001a\u00020A2\b\u0010R\u001a\u0004\u0018\u00010SH\u0016J\u0012\u0010T\u001a\u00020=2\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\b\u0010U\u001a\u00020=H\u0014J\b\u0010V\u001a\u00020=H\u0014J\b\u0010W\u001a\u00020=H\u0014J\b\u0010X\u001a\u00020=H\u0002J\b\u0010Y\u001a\u00020=H\u0002J\b\u0010Z\u001a\u00020=H\u0002J\b\u0010[\u001a\u00020=H\u0002J\u0018\u0010\\\u001a\u00020=2\u0006\u0010]\u001a\u00020\u00152\b\b\u0002\u0010^\u001a\u00020\u0015J\u0006\u0010_\u001a\u00020=J\b\u0010`\u001a\u00020=H\u0002J\u000e\u0010a\u001a\u00020=2\u0006\u0010b\u001a\u00020AR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\t\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010%\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001b\u0010(\u001a\u00020)8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\t\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\t\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\t\u001a\u0004\b4\u00105R\u001b\u00107\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\t\u001a\u0004\b9\u0010:¨\u0006c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/presentation/HomeActivity;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseActivity;", "Lorg/koin/core/component/KoinComponent;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/ActivityHomeBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/ActivityHomeBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "bottomNavBar", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "fastBetDialog", "Lcom/softlabs/bet20/architecture/features/betslip/presentation/FastBetDialog;", "fastBetWasDismissedByUser", "", "getFastBetWasDismissedByUser", "()Z", "setFastBetWasDismissedByUser", "(Z)V", "homeModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeModel$delegate", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroidx/navigation/NavController$OnDestinationChangedListener;", "getListener", "()Landroidx/navigation/NavController$OnDestinationChangedListener;", "navController", "Landroidx/navigation/NavController;", "navigationAllowsFastBet", "getNavigationAllowsFastBet", "setNavigationAllowsFastBet", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "socketDataStore", "Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "getSocketDataStore", "()Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "socketDataStore$delegate", "timerUseCase", "Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;", "getTimerUseCase", "()Lcom/softlabs/bet20/architecture/features/timer/LobbyTimerUseCase;", "timerUseCase$delegate", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "bottomBarVisibility", "", "isVisible", "changeCouponPositionForForecast", "couponPosition", "", "(Ljava/lang/Integer;)V", "checkBackgroundStopTimeState", "couponIsVisible", "handleDeepLink", "handleEmailConfirmationCode", "intent", "Landroid/content/Intent;", "inBothIntentCases", "initBottomBar", "initializeObserve", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onFirstIntent", "onKeyDown", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "onNewIntent", "onPause", "onResume", "onStop", "openBetSlip", "popNavigate", "setListenersToBottomBar", "setOnClickListenerToCouponView", "showFastBet", "show", "fromObserve", "startSessionValidationJob", "unselectAll", "updateNetworkStatus", "status", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HomeActivity extends BaseActivity implements KoinComponent {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(HomeActivity.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/ActivityHomeBinding;", 0))};
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private BottomNavigationView bottomNavBar;
    private FastBetDialog fastBetDialog;
    private boolean fastBetWasDismissedByUser;
    private final Lazy homeModel$delegate;
    private final NavController.OnDestinationChangedListener listener;
    private NavController navController;
    private boolean navigationAllowsFastBet;
    private final Lazy navigationUtil$delegate;
    private final Lazy socketDataStore$delegate;
    private final Lazy timerUseCase$delegate;
    private final Lazy userAlreadyLoggedInManager$delegate;

    public HomeActivity() {
        super(R.layout.activity_home);
        final HomeActivity homeActivity = this;
        this.binding$delegate = ActivityViewBindings.viewBindingActivityWithCallbacks(homeActivity, UtilsKt.emptyVbCallback(), new Function1<HomeActivity, ActivityHomeBinding>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$viewBindingActivity$default$1
            @Override // kotlin.jvm.functions.Function1
            public final ActivityHomeBinding invoke(HomeActivity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return ActivityHomeBinding.bind(UtilsKt.findRootView(activity));
            }
        });
        this.homeModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final HomeViewModel invoke() {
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
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HomeViewModel.class);
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                resolveViewModel = GetViewModelKt.resolveViewModel(orCreateKotlinClass, viewModelStore, (r16 & 4) != 0 ? null : null, creationExtras, (r16 & 16) != 0 ? null : qualifier, koinScope, (r16 & 64) != 0 ? null : function02);
                return resolveViewModel;
            }
        });
        final HomeActivity homeActivity2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = homeActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(HomeActivity.this.getSupportFragmentManager().findFragmentById(R.id.navHostFragment));
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = homeActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        this.timerUseCase$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<LobbyTimerUseCase>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.timer.LobbyTimerUseCase, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final LobbyTimerUseCase invoke() {
                ComponentCallbacks componentCallbacks = homeActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(LobbyTimerUseCase.class), r2, r3);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = homeActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        this.socketDataStore$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<SocketDataStore>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$special$$inlined$inject$default$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.socket.SocketDataStore, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SocketDataStore invoke() {
                ComponentCallbacks componentCallbacks = homeActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(SocketDataStore.class), r2, r3);
            }
        });
        this.fastBetWasDismissedByUser = true;
        this.navigationAllowsFastBet = true;
        this.listener = new NavController.OnDestinationChangedListener() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$listener$1
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController, NavDestination destination, Bundle bundle) {
                Integer num;
                AmplitudeUtils amplitudeUtils;
                BottomNavigationView bottomNavigationView;
                Menu menu;
                MenuItem findItem;
                BottomNavigationView bottomNavigationView2;
                Menu menu2;
                MenuItem findItem2;
                ActivityHomeBinding binding;
                BottomNavigationView bottomNavigationView3;
                Menu menu3;
                MenuItem findItem3;
                UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                UserAlreadyLoggedInManager userAlreadyLoggedInManager2;
                BottomNavigationView bottomNavigationView4;
                Menu menu4;
                MenuItem findItem4;
                BottomNavigationView bottomNavigationView5;
                Menu menu5;
                MenuItem findItem5;
                HomeViewModel homeModel;
                Intrinsics.checkNotNullParameter(navController, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(destination, "destination");
                if (destination.getId() == R.id.navigationBetShareDialog) {
                    HomeActivity.this.couponIsVisible(false);
                } else {
                    HomeActivity.this.bottomBarVisibility(false);
                    HomeActivity.this.couponIsVisible(true);
                }
                HomeActivity homeActivity3 = HomeActivity.this;
                if (destination.getId() == R.id.navigationForecastFragment) {
                    homeModel = HomeActivity.this.getHomeModel();
                    num = Integer.valueOf(homeModel.getForecastScreenCouponState());
                } else {
                    num = null;
                }
                homeActivity3.changeCouponPositionForForecast(num);
                Timber.Forest.tag("destination").d(String.valueOf(destination.getLabel()), new Object[0]);
                amplitudeUtils = HomeActivity.this.getAmplitudeUtils();
                amplitudeUtils.updateAmplitudeScreen(destination.getId());
                switch (destination.getId()) {
                    case R.id.navigationAboutApplicationFragment /* 2131362769 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationAccountBlockedIdFragment /* 2131362770 */:
                    case R.id.navigationBetLimitsPicker /* 2131362772 */:
                    case R.id.navigationBetShareDialog /* 2131362773 */:
                    case R.id.navigationCountryBlockedFragment /* 2131362781 */:
                    case R.id.navigationDeprecatedAppFragment /* 2131362782 */:
                    case R.id.navigationEnvironmentFragment /* 2131362783 */:
                    case R.id.navigationExchangeDialog /* 2131362785 */:
                    case R.id.navigationForgotPasswordFragment /* 2131362787 */:
                    case R.id.navigationFullLeagueFragment /* 2131362789 */:
                    case R.id.navigationImageView /* 2131362791 */:
                    case R.id.navigationInfoFragment /* 2131362792 */:
                    case R.id.navigationLanguageFragment /* 2131362794 */:
                    case R.id.navigationLoginFragment /* 2131362797 */:
                    case R.id.navigationMigrationFragment /* 2131362798 */:
                    case R.id.navigationNeedUpdateFragment /* 2131362802 */:
                    case R.id.navigationOddsFormatPicker /* 2131362803 */:
                    case R.id.navigationPaySessionLoaderFragment /* 2131362804 */:
                    case R.id.navigationPaymentPermissionDialog /* 2131362805 */:
                    case R.id.navigationPreMatchLeaguesFragment /* 2131362808 */:
                    case R.id.navigationProvidersFragment /* 2131362811 */:
                    case R.id.navigationRegistrationCompleteFragment /* 2131362812 */:
                    case R.id.navigationRegistrationFragment /* 2131362813 */:
                    case R.id.navigationSelectPrefixFragment /* 2131362816 */:
                    case R.id.navigationSelectRegistrationDetailFragment /* 2131362817 */:
                    case R.id.navigationShareCodeInputDialog /* 2131362819 */:
                    case R.id.navigationSplashFragment /* 2131362820 */:
                    case R.id.navigationUserInfoDetailFragment /* 2131362822 */:
                    case R.id.navigationVerificationFragment /* 2131362825 */:
                    default:
                        return;
                    case R.id.navigationAccountVerificationFragment /* 2131362771 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationBetSlip /* 2131362774 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationCasinoFragment /* 2131362775 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationCategoriesFragment /* 2131362776 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationCategoryFragment /* 2131362777 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationChangePasswordFragment /* 2131362778 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationChangePinFragment /* 2131362779 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationComboBoostInfoFragment /* 2131362780 */:
                    case R.id.navigationMultibet /* 2131362800 */:
                    case R.id.navigationPromotionsFragment /* 2131362810 */:
                        HomeActivity.this.couponIsVisible(false);
                        return;
                    case R.id.navigationEventsFragment /* 2131362784 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationForecastFragment /* 2131362786 */:
                        HomeActivity.this.bottomBarVisibility(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationFullEvent /* 2131362788 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationFullStoryContainerFragment /* 2131362790 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationKeyboardTypeFragment /* 2131362793 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationLive /* 2131362795 */:
                        HomeActivity.this.unselectAll();
                        bottomNavigationView = HomeActivity.this.bottomNavBar;
                        if (bottomNavigationView != null && (menu = bottomNavigationView.getMenu()) != null && (findItem = menu.findItem(R.id.navigationLive)) != null) {
                            findItem.setIcon(R.drawable.ic_navitem_live_sel);
                        }
                        HomeActivity.this.couponIsVisible(true);
                        HomeActivity.this.bottomBarVisibility(true);
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationLobby /* 2131362796 */:
                        HomeActivity.this.unselectAll();
                        bottomNavigationView2 = HomeActivity.this.bottomNavBar;
                        if (bottomNavigationView2 != null && (menu2 = bottomNavigationView2.getMenu()) != null && (findItem2 = menu2.findItem(R.id.navigationLobby)) != null) {
                            findItem2.setIcon(R.drawable.ic_navitem_lobby_sel);
                        }
                        HomeActivity.this.couponIsVisible(true);
                        HomeActivity.this.bottomBarVisibility(true);
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationMore /* 2131362799 */:
                        HomeActivity.this.unselectAll();
                        binding = HomeActivity.this.getBinding();
                        binding.imgMore2.setImageResource(R.drawable.ic_fab_selected);
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.this.bottomBarVisibility(true);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationMyBets /* 2131362801 */:
                        HomeActivity.this.unselectAll();
                        bottomNavigationView3 = HomeActivity.this.bottomNavBar;
                        if (bottomNavigationView3 != null && (menu3 = bottomNavigationView3.getMenu()) != null && (findItem3 = menu3.findItem(R.id.navigationMyBets)) != null) {
                            findItem3.setIcon(R.drawable.ic_navitem_mybets_sel);
                        }
                        HomeActivity.this.couponIsVisible(true);
                        HomeActivity.this.bottomBarVisibility(true);
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationPersonalDetailsFragment /* 2131362806 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationPinFragment /* 2131362807 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationPrematchFragment /* 2131362809 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, true, false, 2, null);
                        return;
                    case R.id.navigationRiskFreeBetRules /* 2131362814 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationSearchFragment /* 2131362815 */:
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationSettingsFragment /* 2131362818 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        userAlreadyLoggedInManager = HomeActivity.this.getUserAlreadyLoggedInManager();
                        if (userAlreadyLoggedInManager.isAuth()) {
                            return;
                        }
                        NavigationUtil.navigateToLobbyFragment$default(HomeActivity.this.getNavigationUtil(), false, 1, null);
                        return;
                    case R.id.navigationTransactionHistoryFragment /* 2131362821 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationUserInfoFragment /* 2131362823 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationUserProfile /* 2131362824 */:
                        HomeActivity.this.unselectAll();
                        userAlreadyLoggedInManager2 = HomeActivity.this.getUserAlreadyLoggedInManager();
                        if (userAlreadyLoggedInManager2.isAuth()) {
                            bottomNavigationView5 = HomeActivity.this.bottomNavBar;
                            if (bottomNavigationView5 != null && (menu5 = bottomNavigationView5.getMenu()) != null && (findItem5 = menu5.findItem(R.id.navigationUserProfile)) != null) {
                                findItem5.setIcon(R.drawable.ic_navitem_user_sel);
                            }
                            HomeActivity.this.couponIsVisible(true);
                        } else {
                            bottomNavigationView4 = HomeActivity.this.bottomNavBar;
                            if (bottomNavigationView4 != null && (menu4 = bottomNavigationView4.getMenu()) != null && (findItem4 = menu4.findItem(R.id.navigationUserProfile)) != null) {
                                findItem4.setIcon(R.drawable.ic_navitem_signin);
                            }
                        }
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.this.bottomBarVisibility(true);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                    case R.id.navigationWebView /* 2131362826 */:
                        HomeActivity.this.couponIsVisible(false);
                        HomeActivity.showFastBet$default(HomeActivity.this, false, false, 2, null);
                        return;
                }
            }
        };
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final ActivityHomeBinding getBinding() {
        return (ActivityHomeBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final HomeViewModel getHomeModel() {
        return (HomeViewModel) this.homeModel$delegate.getValue();
    }

    public final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final LobbyTimerUseCase getTimerUseCase() {
        return (LobbyTimerUseCase) this.timerUseCase$delegate.getValue();
    }

    public final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    private final SocketDataStore getSocketDataStore() {
        return (SocketDataStore) this.socketDataStore$delegate.getValue();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        getWindow().setNavigationBarColor(ContextCompat.getColor(this, R.color.dtEvent));
        setContentView(getBinding().getRoot());
        setCouponView(getBinding().couponView);
        setSnackAnchor(getBinding().snackAnchor);
        setInternetText(getBinding().internetText);
        Fragment findFragmentById = getSupportFragmentManager().findFragmentById(R.id.navHostFragment);
        Intrinsics.checkNotNull(findFragmentById, "null cannot be cast to non-null type androidx.navigation.fragment.NavHostFragment");
        this.navController = ((NavHostFragment) findFragmentById).getNavController();
        this.bottomNavBar = getBinding().bottomNavigationView;
        initBottomBar();
        initializeObserve();
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        onFirstIntent(intent);
        setOnClickListenerToCouponView();
        FrameLayout topSnackHolder = getBinding().topSnackHolder;
        Intrinsics.checkNotNullExpressionValue(topSnackHolder, "topSnackHolder");
        FrameLayout frameLayout = topSnackHolder;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = getStatusBarHeight() + MetricsUtilsKt.toPix(8);
            frameLayout.setLayoutParams(layoutParams2);
            setMainSnackHolder(getBinding().topSnackHolder);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final boolean getFastBetWasDismissedByUser() {
        return this.fastBetWasDismissedByUser;
    }

    public final void setFastBetWasDismissedByUser(boolean z) {
        this.fastBetWasDismissedByUser = z;
    }

    public final boolean getNavigationAllowsFastBet() {
        return this.navigationAllowsFastBet;
    }

    public final void setNavigationAllowsFastBet(boolean z) {
        this.navigationAllowsFastBet = z;
    }

    public static /* synthetic */ void showFastBet$default(HomeActivity homeActivity, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        homeActivity.showFastBet(z, z2);
    }

    public final void showFastBet(boolean z, boolean z2) {
        Dialog dialog;
        List<BetInCouponDomainModule> bets;
        if (getHomeModel().isFastBetEnabled() && FeaturesControl.Companion.getFastBetFeatureEnabled()) {
            if (!z2) {
                this.navigationAllowsFastBet = z;
            }
            boolean z3 = false;
            if (z) {
                if (z2) {
                    this.fastBetWasDismissedByUser = false;
                }
                if (getUserAlreadyLoggedInManager().isAuth()) {
                    CouponDomainModel value = getHomeModel().getCouponLiveData().getValue();
                    if (!((value == null || (bets = value.getBets()) == null || bets.size() != 1) ? false : true) || this.fastBetWasDismissedByUser) {
                        return;
                    }
                    FastBetDialog fastBetDialog = this.fastBetDialog;
                    if (fastBetDialog != null && (dialog = fastBetDialog.getDialog()) != null && dialog.isShowing()) {
                        z3 = true;
                    }
                    if (z3 || !this.navigationAllowsFastBet) {
                        return;
                    }
                    hideKeyboard();
                    getHomeModel().setFastBetActive(true);
                    FastBetDialog fastBetDialog2 = new FastBetDialog();
                    this.fastBetDialog = fastBetDialog2;
                    fastBetDialog2.setDisableHome(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$showFastBet$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                            invoke(bool.booleanValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(boolean z4) {
                            ActivityHomeBinding binding;
                            FastBetDialog fastBetDialog3;
                            binding = HomeActivity.this.getBinding();
                            FrameLayout fragmentHover = binding.fragmentHover;
                            Intrinsics.checkNotNullExpressionValue(fragmentHover, "fragmentHover");
                            fragmentHover.setVisibility(z4 ? 0 : 8);
                            fastBetDialog3 = HomeActivity.this.fastBetDialog;
                            if (fastBetDialog3 == null) {
                                return;
                            }
                            fastBetDialog3.setCancelable(!z4);
                        }
                    });
                    FastBetDialog fastBetDialog3 = this.fastBetDialog;
                    if (fastBetDialog3 != null) {
                        fastBetDialog3.show(getSupportFragmentManager(), GlobalKt.FASTBET_TAG);
                    }
                }
            } else if (this.fastBetDialog != null) {
                if (z2) {
                    this.fastBetWasDismissedByUser = true;
                }
                getHomeModel().setFastBetActive(false);
                boolean z4 = this.fastBetWasDismissedByUser;
                FastBetDialog fastBetDialog4 = this.fastBetDialog;
                if (fastBetDialog4 != null) {
                    fastBetDialog4.dismiss();
                }
                this.fastBetDialog = null;
                this.fastBetWasDismissedByUser = z4;
                FrameLayout fragmentHover = getBinding().fragmentHover;
                Intrinsics.checkNotNullExpressionValue(fragmentHover, "fragmentHover");
                fragmentHover.setVisibility(8);
            }
        }
    }

    public final void startSessionValidationJob() {
        HomeViewModel.startSessionValidationJob$default(getHomeModel(), null, 1, null);
    }

    public final void updateNetworkStatus(int i) {
        FastBetDialog fastBetDialog;
        FastBetDialog fastBetDialog2;
        Dialog dialog;
        if (getHomeModel().isFastBetEnabled() && FeaturesControl.Companion.getFastBetFeatureEnabled() && (fastBetDialog = this.fastBetDialog) != null) {
            boolean z = false;
            if (fastBetDialog != null && (dialog = fastBetDialog.getDialog()) != null && dialog.isShowing()) {
                z = true;
            }
            if (!z || (fastBetDialog2 = this.fastBetDialog) == null) {
                return;
            }
            fastBetDialog2.updateNetworkStatus(i);
        }
    }

    private final void initializeObserve() {
        HomeActivity homeActivity = this;
        getHomeModel().getComboBoostOdds().observe(homeActivity, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends ComboBoostOddManager.ComboBoostOdd>, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ComboBoostOddManager.ComboBoostOdd> list) {
                invoke2((List<ComboBoostOddManager.ComboBoostOdd>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<ComboBoostOddManager.ComboBoostOdd> list) {
                CouponView couponView;
                couponView = HomeActivity.this.getCouponView();
                if (couponView != null) {
                    Intrinsics.checkNotNull(list);
                    List<ComboBoostOddManager.ComboBoostOdd> list2 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (ComboBoostOddManager.ComboBoostOdd comboBoostOdd : list2) {
                        arrayList.add(new ComboBoostFlyingOdd(comboBoostOdd.getPosition(), comboBoostOdd.getTotalCount(), comboBoostOdd.getOdd()));
                    }
                    couponView.showComboBoostOdd(arrayList);
                }
            }
        }));
        getHomeModel().getBanCodeData().observe(homeActivity, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<BanData, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BanData banData) {
                invoke2(banData);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(final BanData banData) {
                HomeViewModel homeModel;
                Integer code = banData.getCode();
                if (code == null || code.intValue() != 5) {
                    homeModel = HomeActivity.this.getHomeModel();
                    final HomeActivity homeActivity2 = HomeActivity.this;
                    homeModel.logOut(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$2.1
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
                            HomeActivity homeActivity3 = HomeActivity.this;
                            BanData it = banData;
                            Intrinsics.checkNotNullExpressionValue(it, "$it");
                            homeActivity3.banUser(it);
                        }
                    });
                    return;
                }
                HomeActivity homeActivity3 = HomeActivity.this;
                Intrinsics.checkNotNull(banData);
                homeActivity3.banUser(banData);
            }
        }));
        LiveDataKt.combineWith(LiveDataKt.combineWith(getHomeModel().getOddsFormatType(), getHomeModel().getApiStatusIsEnabled(), new Function2<OddsFormatType, Boolean, Pair<? extends OddsFormatType, ? extends Boolean>>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$3
            @Override // kotlin.jvm.functions.Function2
            public final Pair<OddsFormatType, Boolean> invoke(OddsFormatType oddsFormatType, Boolean bool) {
                return new Pair<>(oddsFormatType, bool);
            }
        }), getHomeModel().getCouponLiveData(), new Function2<Pair<? extends OddsFormatType, ? extends Boolean>, CouponDomainModel, Triple<? extends OddsFormatType, ? extends Boolean, ? extends CouponDomainModel>>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Triple<? extends OddsFormatType, ? extends Boolean, ? extends CouponDomainModel> invoke(Pair<? extends OddsFormatType, ? extends Boolean> pair, CouponDomainModel couponDomainModel) {
                return invoke2((Pair<? extends OddsFormatType, Boolean>) pair, couponDomainModel);
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final Triple<OddsFormatType, Boolean, CouponDomainModel> invoke2(Pair<? extends OddsFormatType, Boolean> pair, CouponDomainModel couponDomainModel) {
                return new Triple<>(pair != null ? pair.getFirst() : null, pair != null ? pair.getSecond() : null, couponDomainModel);
            }
        }).observe(homeActivity, new HomeActivity$sam$androidx_lifecycle_Observer$0(new Function1<Triple<? extends OddsFormatType, ? extends Boolean, ? extends CouponDomainModel>, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends OddsFormatType, ? extends Boolean, ? extends CouponDomainModel> triple) {
                invoke2((Triple<? extends OddsFormatType, Boolean, CouponDomainModel>) triple);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
                r1 = r7.this$0.getCouponView();
             */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke2(kotlin.Triple<? extends com.softlabs.core.domain.enums.OddsFormatType, java.lang.Boolean, com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel> r8) {
                /*
                    r7 = this;
                    if (r8 == 0) goto La
                    java.lang.Object r0 = r8.getFirst()
                    com.softlabs.core.domain.enums.OddsFormatType r0 = (com.softlabs.core.domain.enums.OddsFormatType) r0
                    if (r0 != 0) goto Lc
                La:
                    com.softlabs.core.domain.enums.OddsFormatType r0 = com.softlabs.core.domain.enums.OddsFormatType.ODDS_FORMAT_DECIMAL
                Lc:
                    r5 = r0
                    java.lang.Object r0 = r8.getSecond()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r3 = com.softlabs.core.extensions.CommonKt.orFalse(r0)
                    java.lang.Object r8 = r8.getThird()
                    r2 = r8
                    com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel r2 = (com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel) r2
                    if (r2 == 0) goto L3f
                    com.softlabs.bet20.architecture.features.home.presentation.HomeActivity r8 = com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.this
                    com.softlabs.bet20.architecture.features.couponView.presentation.CouponView r1 = com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.access$getCouponView(r8)
                    if (r1 == 0) goto L3f
                    com.softlabs.bet20.architecture.features.home.presentation.HomeActivity r8 = com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.this
                    com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager r8 = com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.access$getUserAlreadyLoggedInManager(r8)
                    boolean r4 = r8.isAuth()
                    com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$5$1 r8 = new com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$5$1
                    com.softlabs.bet20.architecture.features.home.presentation.HomeActivity r0 = com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.this
                    r8.<init>()
                    r6 = r8
                    kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
                    r1.refreshData(r2, r3, r4, r5, r6)
                L3f:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initializeObserve$5.invoke2(kotlin.Triple):void");
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getHomeModel().getErrorMessageFlow(), new HomeActivity$initializeObserve$6(this, null)), homeActivity);
    }

    private final void onFirstIntent(Intent intent) {
        inBothIntentCases(intent);
        Bundle extras = intent.getExtras();
        boolean z = false;
        if (extras != null && extras.getBoolean(KeyboardTypeFragmentKt.ARG_SHOW_SUCCESS)) {
            z = true;
        }
        if (z) {
            intent.removeExtra(KeyboardTypeFragmentKt.ARG_SHOW_SUCCESS);
            BaseActivity.showSuccessBalloonSnack$default(this, new BalloonSnack.MessageResourceType.MessageId(R.string.successfullySelectedKeyboardType), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.SUCCESS, null, 18, null);
        }
        handleEmailConfirmationCode(intent);
        handleDeepLink();
    }

    private final void handleEmailConfirmationCode(Intent intent) {
        Bundle extras = intent.getExtras();
        Integer valueOf = extras != null ? Integer.valueOf(extras.getInt(GlobalKt.ARG_TOKEN_VALID)) : null;
        if (valueOf != null && valueOf.intValue() == 1) {
            BaseActivity.showSuccessBalloonSnack$default(this, new BalloonSnack.MessageResourceType.MessageId(R.string.emailConfirmed), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.EMAIL, null, 18, null);
        } else if (valueOf != null && valueOf.intValue() == 2) {
            showErrorBalloonSnack(new BalloonSnack.MessageResourceType.MessageId(R.string.linkExpired), BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.ERROR);
        }
    }

    private final void handleDeepLink() {
        getHomeModel().handlePendingDeepLink(new Function1<DeepLinkAction, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$handleDeepLink$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeepLinkAction deepLinkAction) {
                invoke2(deepLinkAction);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(DeepLinkAction it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof DeepLinkAction.ReplaceCoupon) {
                    HomeActivity.this.openBetSlip();
                    String string = HomeActivity.this.getString(R.string.outcomes_added);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    BaseActivity.showSuccessBalloonSnack$default(HomeActivity.this, new BalloonSnack.MessageResourceType.Message(string), null, BalloonSnack.LengthOfBalloonSnack.LONG, BalloonSnack.BalloonIcon.SUCCESS, null, 18, null);
                    return;
                }
                Intrinsics.areEqual(it, DeepLinkAction.Nothing.INSTANCE);
            }
        });
    }

    private final void inBothIntentCases(Intent intent) {
        Bundle extras;
        if ((intent == null || (extras = intent.getExtras()) == null || !extras.getBoolean(GlobalKt.ARG_OPEN_DEPOSIT)) ? false : true) {
            getHomeModel().setOpenDepositOnLoad(true);
        }
        if (getUserAlreadyLoggedInManager().isAuth()) {
            getHomeModel().loadSettings();
        }
        showFastBet$default(this, false, false, 2, null);
        getBinding().couponView.updateCount();
    }

    private final void checkBackgroundStopTimeState() {
        getHomeModel().getBackgroundTimeState(new Function1<BackgroundTimeState, Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$checkBackgroundStopTimeState$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BackgroundTimeState backgroundTimeState) {
                invoke2(backgroundTimeState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BackgroundTimeState it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (it instanceof BackgroundTimeState.OpenPin) {
                    NavDestination currentDestination = HomeActivity.this.getNavigationUtil().getCurrentDestination();
                    if (!Intrinsics.areEqual(currentDestination != null ? currentDestination.getLabel() : null, GlobalKt.PIN_FRAGMENT_LABEL)) {
                        NavigationUtil.navigateToPin$default(HomeActivity.this.getNavigationUtil(), true, null, null, null, null, 30, null);
                    }
                }
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Bundle extras;
        super.onNewIntent(intent);
        if (intent != null) {
            handleEmailConfirmationCode(intent);
        }
        handleDeepLink();
        inBothIntentCases(intent);
        Object obj = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.get("destination");
        if (Intrinsics.areEqual(obj, (Object) 13)) {
            openCashOut();
        } else if (Intrinsics.areEqual(obj, (Object) 1)) {
            getNavigationUtil().navigateToLiveFragment();
        } else if (Intrinsics.areEqual(obj, (Object) 15)) {
            getNavigationUtil().navigateToMyBetsFragment();
        }
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SocketDataStore.DefaultImpls.restartConnection$default(getSocketDataStore(), false, 1, null);
        NavController navController = this.navController;
        if (navController != null) {
            navController.addOnDestinationChangedListener(this.listener);
        }
        if (getUserAlreadyLoggedInManager().isAuth()) {
            checkBackgroundStopTimeState();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        NavController navController;
        NavDestination currentDestination;
        getSocketDataStore().pauseConnection();
        super.onPause();
        NavController navController2 = this.navController;
        if (Intrinsics.areEqual((navController2 == null || (currentDestination = navController2.getCurrentDestination()) == null) ? null : currentDestination.getLabel(), GlobalKt.CHANGE_PIN_FRAGMENT_LABEL) && (navController = this.navController) != null) {
            navController.popBackStack();
        }
        NavController navController3 = this.navController;
        if (navController3 != null) {
            navController3.removeOnDestinationChangedListener(this.listener);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NavDestination currentDestination;
        if (i == 4) {
            NavController navController = this.navController;
            CharSequence label = (navController == null || (currentDestination = navController.getCurrentDestination()) == null) ? null : currentDestination.getLabel();
            if (Intrinsics.areEqual(label, GlobalKt.COUNTRY_BLOCKED_FRAGMENT_LABEL)) {
                NavController navController2 = this.navController;
                if (navController2 != null) {
                    navController2.popBackStack();
                }
                NavController navController3 = this.navController;
                if (navController3 != null) {
                    navController3.popBackStack();
                }
            } else if (Intrinsics.areEqual(label, GlobalKt.PIN_FRAGMENT_LABEL)) {
                getHomeModel().handlePinState(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$onKeyDown$1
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
                        HomeActivity.this.finishAndRemoveTask();
                    }
                });
            } else {
                if (Intrinsics.areEqual(label, GlobalKt.ACCOUNT_BLOCKED_ID_FRAGMENT_LABEL) ? true : Intrinsics.areEqual(label, GlobalKt.REGISTRATION_COMPLETE_FRAGMENT_LABEL)) {
                    finishAndRemoveTask();
                } else if (Intrinsics.areEqual(label, GlobalKt.VERIFICATION_FRAGMENT_LABEL)) {
                    NavigationUtil.navigateToLogin$default(getNavigationUtil(), null, null, null, null, null, null, 63, null);
                } else {
                    popNavigate();
                }
            }
            return true;
        }
        return false;
    }

    public final void unselectAll() {
        Menu menu;
        BottomNavigationView bottomNavigationView = this.bottomNavBar;
        if (bottomNavigationView == null || (menu = bottomNavigationView.getMenu()) == null) {
            return;
        }
        Iterator<MenuItem> it = MenuKt.iterator(menu);
        while (it.hasNext()) {
            MenuItem next = it.next();
            switch (next.getItemId()) {
                case R.id.navigationLive /* 2131362795 */:
                    next.setIcon(R.drawable.ic_navitem_live);
                    break;
                case R.id.navigationLobby /* 2131362796 */:
                    next.setIcon(R.drawable.ic_navitem_lobby);
                    break;
                case R.id.navigationMore /* 2131362799 */:
                    getBinding().imgMore2.setImageResource(R.drawable.ic_fab_unselected);
                    break;
                case R.id.navigationMyBets /* 2131362801 */:
                    next.setIcon(R.drawable.ic_navitem_mybets);
                    break;
                case R.id.navigationUserProfile /* 2131362824 */:
                    if (getUserAlreadyLoggedInManager().isAuth()) {
                        next.setIcon(R.drawable.ic_navitem_user);
                        next.setTitle(R.string.profile);
                        break;
                    } else {
                        next.setIcon(R.drawable.ic_navitem_signin);
                        next.setTitle(R.string.signIn);
                        break;
                    }
            }
        }
    }

    public final void changeCouponPositionForForecast(Integer num) {
        CouponView couponView = getCouponView();
        if (couponView != null) {
            couponView.changeCouponPositionForForecast(num);
        }
    }

    private final void setOnClickListenerToCouponView() {
        getBinding().couponView.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HomeActivity.setOnClickListenerToCouponView$lambda$2(HomeActivity.this, view);
            }
        });
    }

    public static final void setOnClickListenerToCouponView$lambda$2(HomeActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openBetSlip();
    }

    public final void openBetSlip() {
        List<BetInCouponDomainModule> bets;
        NavDestination currentDestination;
        CharSequence label;
        CouponDomainModel value = getHomeModel().getCouponLiveData().getValue();
        if (value != null && (bets = value.getBets()) != null) {
            int size = bets.size();
            NavController navController = this.navController;
            if (navController != null && (currentDestination = navController.getCurrentDestination()) != null && (label = currentDestination.getLabel()) != null) {
                getAmplitudeUtils().betSlipOpen(size, label.toString());
            }
        }
        CouponDomainModel value2 = getHomeModel().getCouponLiveData().getValue();
        Integer valueOf = value2 != null ? Integer.valueOf(value2.getOutcomesStatus()) : null;
        if (valueOf != null && valueOf.intValue() == 4) {
            return;
        }
        CouponDomainModel value3 = getHomeModel().getCouponLiveData().getValue();
        if (value3 != null && value3.getOutcomesStatus() == 3) {
            CouponView couponView = getCouponView();
            if (couponView != null) {
                couponView.couponShadowLayoutIsVisible(false);
            }
            getHomeModel().clearCoupons();
            return;
        }
        Integer value4 = getHomeModel().getDisableStatusCodeLiveData().getValue();
        if (value4 != null && value4.intValue() == 2) {
            BaseActivity.openBanDialog$default(this, 2, false, 2, null);
        } else {
            getNavigationUtil().navigateToBetSlipFragment();
        }
    }

    public final NavController.OnDestinationChangedListener getListener() {
        return this.listener;
    }

    private final void setListenersToBottomBar() {
        BottomNavigationView bottomNavigationView = this.bottomNavBar;
        if (bottomNavigationView != null) {
            bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$$ExternalSyntheticLambda0
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
                public final boolean onNavigationItemSelected(MenuItem menuItem) {
                    boolean listenersToBottomBar$lambda$5;
                    listenersToBottomBar$lambda$5 = HomeActivity.setListenersToBottomBar$lambda$5(HomeActivity.this, menuItem);
                    return listenersToBottomBar$lambda$5;
                }
            });
        }
        BottomNavigationView bottomNavigationView2 = this.bottomNavBar;
        if (bottomNavigationView2 != null) {
            bottomNavigationView2.setOnNavigationItemReselectedListener(new BottomNavigationView.OnNavigationItemReselectedListener() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$$ExternalSyntheticLambda1
                @Override // com.google.android.material.navigation.NavigationBarView.OnItemReselectedListener
                public final void onNavigationItemReselected(MenuItem menuItem) {
                    HomeActivity.setListenersToBottomBar$lambda$6(HomeActivity.this, menuItem);
                }
            });
        }
    }

    public static final boolean setListenersToBottomBar$lambda$5(HomeActivity this$0, MenuItem it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        switch (it.getItemId()) {
            case R.id.navigationLive /* 2131362795 */:
                this$0.getAmplitudeUtils().liveOpened();
                this$0.getNavigationUtil().navigateToLiveFragment();
                break;
            case R.id.navigationLobby /* 2131362796 */:
                NavigationUtil.navigateToLobbyFragment$default(this$0.getNavigationUtil(), false, 1, null);
                break;
            case R.id.navigationMore /* 2131362799 */:
                this$0.getNavigationUtil().navigateToMoreFragment();
                break;
            case R.id.navigationMyBets /* 2131362801 */:
                if (this$0.getUserAlreadyLoggedInManager().isAuth()) {
                    this$0.getNavigationUtil().navigateToMyBetsFragment();
                    break;
                } else {
                    BaseActivity.showNeedLoginDialog$default(this$0, false, 1, null);
                    return false;
                }
            case R.id.navigationUserProfile /* 2131362824 */:
                if (this$0.getUserAlreadyLoggedInManager().isAuth()) {
                    this$0.getNavigationUtil().navigateToUserProfileFragment();
                    break;
                } else {
                    BaseActivity.showNeedLoginDialog$default(this$0, false, 1, null);
                    return false;
                }
            default:
                return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setListenersToBottomBar$lambda$6(com.softlabs.bet20.architecture.features.home.presentation.HomeActivity r3, android.view.MenuItem r4) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r4 = r4.getItemId()
            com.google.android.material.bottomnavigation.BottomNavigationView r0 = r3.bottomNavBar
            r1 = 0
            if (r0 == 0) goto L2d
            android.view.Menu r0 = r0.getMenu()
            if (r0 == 0) goto L2d
            r2 = 3
            android.view.MenuItem r0 = r0.getItem(r2)
            java.lang.String r2 = "getItem(index)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            if (r0 == 0) goto L2d
            int r0 = r0.getItemId()
            if (r4 != r0) goto L2d
            r4 = 1
            goto L2e
        L2d:
            r4 = r1
        L2e:
            if (r4 == 0) goto L5a
            androidx.fragment.app.FragmentManager r3 = r3.getSupportFragmentManager()
            r4 = 2131362766(0x7f0a03ce, float:1.8345322E38)
            androidx.fragment.app.Fragment r3 = r3.findFragmentById(r4)
            if (r3 == 0) goto L50
            androidx.fragment.app.FragmentManager r3 = r3.getChildFragmentManager()
            if (r3 == 0) goto L50
            java.util.List r3 = r3.getFragments()
            if (r3 == 0) goto L50
            java.lang.Object r3 = r3.get(r1)
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            goto L51
        L50:
            r3 = 0
        L51:
            boolean r4 = r3 instanceof com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment
            if (r4 == 0) goto L5a
            com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment r3 = (com.softlabs.bet20.architecture.features.my_bets.presentation.MyBetsFragment) r3
            r3.scrollToTopAndRefresh()
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity.setListenersToBottomBar$lambda$6(com.softlabs.bet20.architecture.features.home.presentation.HomeActivity, android.view.MenuItem):void");
    }

    private final void initBottomBar() {
        BottomNavigationView bottomNavigationView = this.bottomNavBar;
        if (bottomNavigationView != null) {
            bottomNavigationView.setItemIconTintList(null);
        }
        AppBarConfiguration build = new AppBarConfiguration.Builder(SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf((int) R.id.navigationLobby), Integer.valueOf((int) R.id.navigationLive), Integer.valueOf((int) R.id.navigationMore), Integer.valueOf((int) R.id.navigationMyBets), Integer.valueOf((int) R.id.navigationUserProfile)})).setOpenableLayout(null).setFallbackOnNavigateUpListener(new HomeActivity$inlined$sam$i$androidx_navigation_ui_AppBarConfiguration_OnNavigateUpListener$0(new Function0<Boolean>() { // from class: com.softlabs.bet20.architecture.features.home.presentation.HomeActivity$initBottomBar$$inlined$AppBarConfiguration$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return false;
            }
        })).build();
        NavController navController = this.navController;
        if (navController != null) {
            BottomNavigationView bottomNavigationView2 = this.bottomNavBar;
            if (bottomNavigationView2 != null) {
                BottomNavigationViewKt.setupWithNavController(bottomNavigationView2, navController);
            }
            ActivityKt.setupActionBarWithNavController(this, navController, build);
        }
        setListenersToBottomBar();
    }

    public final void bottomBarVisibility(boolean z) {
        BottomNavigationView bottomNavigationView = getBinding().bottomNavigationView;
        Intrinsics.checkNotNullExpressionValue(bottomNavigationView, "bottomNavigationView");
        bottomNavigationView.setVisibility(z ? 0 : 8);
        ImageView imgMore2 = getBinding().imgMore2;
        Intrinsics.checkNotNullExpressionValue(imgMore2, "imgMore2");
        imgMore2.setVisibility(z ? 0 : 8);
    }

    public final void couponIsVisible(boolean z) {
        CouponView couponView = getCouponView();
        if (couponView == null) {
            return;
        }
        couponView.setVisibility(z ^ true ? 4 : 0);
    }

    private final void popNavigate() {
        NavDestination currentDestination;
        BottomNavigationView bottomNavigationView = this.bottomNavBar;
        Integer valueOf = bottomNavigationView != null ? Integer.valueOf(bottomNavigationView.getSelectedItemId()) : null;
        NavController navController = this.navController;
        if (Intrinsics.areEqual(valueOf, (navController == null || (currentDestination = navController.getCurrentDestination()) == null) ? null : Integer.valueOf(currentDestination.getId()))) {
            BottomNavigationView bottomNavigationView2 = this.bottomNavBar;
            if (bottomNavigationView2 != null && bottomNavigationView2.getSelectedItemId() == R.id.navigationLobby) {
                showExitDialog();
                return;
            } else {
                NavigationUtil.navigateToLobbyFragment$default(getNavigationUtil(), false, 1, null);
                return;
            }
        }
        NavController navController2 = this.navController;
        if (navController2 != null) {
            navController2.popBackStack();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        dismissBanDialog();
        super.onStop();
        getHomeModel().getOnResumeCall().setValue(true);
        if (getUserAlreadyLoggedInManager().isAuth()) {
            getTimerUseCase().pauseTimer();
            getHomeModel().cancelGamblingTimer();
            getHomeModel().setBackgroundStopTime();
        }
    }
}
