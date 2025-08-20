package com.softlabs.bet20.architecture.features.forecast.presentation.fragments;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel;
import com.softlabs.bet20.architecture.features.forecast.presentation.adapter.ForecastViewPagerAdapter;
import com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastTabFragment;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.databinding.FragmentForecastBinding;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: ForecastFragment.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\u0010\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\fH\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0002J\b\u0010&\u001a\u00020\u001fH\u0002J\b\u0010'\u001a\u00020\u001fH\u0016J\u001a\u0010(\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001b\u0010\u001c¨\u0006-"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/fragments/ForecastFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentForecastBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentForecastBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "forecastTabFragmentActive", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/fragments/ForecastTabFragment;", "isAuth", "", "isFirstStartFragment", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/ForecastViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/forecast/presentation/ForecastViewModel;", "viewModel$delegate", "changeCouponPosition", "", "initRefreshListener", "initUi", "initUiWithTabs", "isNeedLoadForecastHistory", "initViewPager", "initializeActionBar", "observe", "onResume", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ForecastFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentForecastBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private ForecastTabFragment forecastTabFragmentActive;
    private boolean isAuth;
    private boolean isFirstStartFragment;
    private final Lazy navigationUtil$delegate;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy viewModel$delegate;

    public ForecastFragment() {
        super(R.layout.fragment_forecast);
        final ForecastFragment forecastFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(forecastFragment, new Function1<ForecastFragment, FragmentForecastBinding>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentForecastBinding invoke(ForecastFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentForecastBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final ForecastFragment forecastFragment2 = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(ForecastFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = forecastFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = forecastFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        this.isFirstStartFragment = true;
        this.isAuth = getUserAlreadyLoggedInManager().isAuth();
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$special$$inlined$sharedViewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FragmentActivity invoke() {
                FragmentActivity requireActivity = Fragment.this.requireActivity();
                Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity()");
                return requireActivity;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ForecastViewModel>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$special$$inlined$sharedViewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final ForecastViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function03 = function02;
                Function0 function04 = r4;
                Function0 function05 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function03.invoke()).getViewModelStore();
                if (function04 == null || (defaultViewModelCreationExtras = (CreationExtras) function04.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(ForecastViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), function05, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentForecastBinding getBinding() {
        return (FragmentForecastBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ForecastViewModel getViewModel() {
        return (ForecastViewModel) this.viewModel$delegate.getValue();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isAuth != getUserAlreadyLoggedInManager().isAuth() && getUserAlreadyLoggedInManager().isAuth()) {
            this.isAuth = getUserAlreadyLoggedInManager().isAuth();
            initUiWithTabs(true);
        }
        getViewModel().observeBalance();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initializeActionBar();
        initUi();
        observe();
    }

    private final void observe() {
        getViewModel().getUserBalanceLiveData().observe(getViewLifecycleOwner(), new ForecastFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$observe$1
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
                FragmentForecastBinding binding;
                binding = ForecastFragment.this.getBinding();
                binding.actionBar.updateBalance(str);
            }
        }));
    }

    private final void changeCouponPosition() {
        getBinding().tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$changeCouponPosition$1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                ForecastViewModel viewModel;
                ForecastViewModel viewModel2;
                ForecastActive forecastActive;
                viewModel = ForecastFragment.this.getViewModel();
                ForecastPresentationModel forecastPresentationModel = viewModel.getForecastPresentationModel();
                boolean z = (forecastPresentationModel != null ? forecastPresentationModel.getForecastHistoryDomainModel() : null) == null;
                viewModel2 = ForecastFragment.this.getViewModel();
                ForecastPresentationModel forecastPresentationModel2 = viewModel2.getForecastPresentationModel();
                boolean z2 = ((forecastPresentationModel2 == null || (forecastActive = forecastPresentationModel2.getForecastActive()) == null) ? null : forecastActive.getForecastInfo()) != null;
                Integer valueOf = (!z || tab == null) ? null : Integer.valueOf(tab.getPosition());
                FragmentActivity requireActivity = ForecastFragment.this.requireActivity();
                HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
                if (homeActivity != null) {
                    homeActivity.changeCouponPositionForForecast(z2 ? valueOf : null);
                }
            }
        });
    }

    private final void initializeActionBar() {
        CustomActionBar customActionBar = getBinding().actionBar;
        String string = getString(R.string.forecast);
        Intrinsics.checkNotNull(customActionBar);
        Intrinsics.checkNotNull(string);
        customActionBar.init((r17 & 1) != 0 ? false : false, string, (r17 & 4) != 0 ? null : new ForecastFragment$initializeActionBar$1(getNavigationUtil()), (r17 & 8) != 0 ? null : new ForecastFragment$initializeActionBar$2(this), (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, getStatusBarHeight());
    }

    private final void initUi() {
        if (getUserAlreadyLoggedInManager().isAuth()) {
            initUiWithTabs(false);
            return;
        }
        getBinding().fragmentContainerView.setVisibility(0);
        if (this.isFirstStartFragment) {
            this.forecastTabFragmentActive = ForecastTabFragment.Companion.newInstance(ForecastTabFragment.ForecastDisplayMode.ACTIVE, false);
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            ForecastTabFragment forecastTabFragment = this.forecastTabFragmentActive;
            Intrinsics.checkNotNull(forecastTabFragment);
            beginTransaction.replace(R.id.fragmentContainerView, forecastTabFragment).commit();
            this.isFirstStartFragment = false;
        }
    }

    private final void initViewPager(boolean z) {
        final List listOf = CollectionsKt.listOf((Object[]) new String[]{getResources().getString(R.string.active), getResources().getString(R.string.history)});
        getBinding().viewPager.setAdapter(new ForecastViewPagerAdapter(this, z));
        new TabLayoutMediator(getBinding().tabLayout, getBinding().viewPager, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$$ExternalSyntheticLambda0
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i) {
                ForecastFragment.initViewPager$lambda$0(listOf, tab, i);
            }
        }).attach();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initViewPager$lambda$0(List tabTitleList, TabLayout.Tab tab, int i) {
        Intrinsics.checkNotNullParameter(tabTitleList, "$tabTitleList");
        Intrinsics.checkNotNullParameter(tab, "tab");
        tab.setText((CharSequence) tabTitleList.get(i));
    }

    private final void initUiWithTabs(boolean z) {
        getBinding().fragmentContainerView.setVisibility(8);
        initViewPager(z);
        changeCouponPosition();
        if (this.forecastTabFragmentActive != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            ForecastTabFragment forecastTabFragment = this.forecastTabFragmentActive;
            Intrinsics.checkNotNull(forecastTabFragment);
            beginTransaction.remove(forecastTabFragment).commit();
            this.forecastTabFragmentActive = null;
        }
        initRefreshListener();
    }

    private final void initRefreshListener() {
        getViewModel().getForecastPresentationModelLiveData().observe(getViewLifecycleOwner(), new ForecastFragment$sam$androidx_lifecycle_Observer$0(new ForecastFragment$initRefreshListener$1(this)));
    }
}
