package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.ProvidersController;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.databinding.FragmentCasinoProvidersBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.network.model.response.casino.CasinoProvider;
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
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: ProvidersFragment.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020$H\u0002J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+H\u0002J\u0012\u0010,\u001a\u00020$2\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u001a\u0010/\u001a\u00020$2\u0006\u00100\u001a\u0002012\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u00102\u001a\u00020$H\u0002J\b\u00103\u001a\u00020$H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0010\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/fragments/ProvidersFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentCasinoProvidersBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentCasinoProvidersBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "currentTabType", "", "homeViewModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeViewModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeViewModel$delegate", "Lkotlin/Lazy;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "providedType", "providersController", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/ProvidersController;", "sharedCasinoModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "getSharedCasinoModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "sharedCasinoModel$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoProvidersViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoProvidersViewModel;", "viewModel$delegate", "initTabs", "", "observe", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "observeCouponVisibility", "onCouponVisibilityChange", "couponVisible", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "setUpRecyclerView", "startLoading", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ProvidersFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ProvidersFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentCasinoProvidersBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private String currentTabType;
    private final Lazy homeViewModel$delegate;
    private final Lazy navigationUtil$delegate;
    private String providedType;
    private ProvidersController providersController;
    private final Lazy sharedCasinoModel$delegate;
    private final Lazy viewModel$delegate;

    public ProvidersFragment() {
        super(R.layout.fragment_casino_providers);
        final ProvidersFragment providersFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(providersFragment, new Function1<ProvidersFragment, FragmentCasinoProvidersBinding>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentCasinoProvidersBinding invoke(ProvidersFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentCasinoProvidersBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoProvidersViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoProvidersViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoProvidersViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoProvidersViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$sharedViewModel$default$1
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
        this.sharedCasinoModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoSharedViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$sharedViewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoSharedViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoSharedViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        final ProvidersFragment providersFragment2 = this;
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(ProvidersFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = providersFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
        this.currentTabType = CasinoConstantsKt.TYPE_SLOTS;
        final Function0<FragmentActivity> function04 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$sharedViewModel$default$3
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
        this.homeViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$special$$inlined$sharedViewModel$default$4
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
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function05 = function04;
                Function0 function06 = r4;
                Function0 function07 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function05.invoke()).getViewModelStore();
                if (function06 == null || (defaultViewModelCreationExtras = (CreationExtras) function06.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function07);
                return resolveViewModel;
            }
        });
    }

    private final FragmentCasinoProvidersBinding getBinding() {
        return (FragmentCasinoProvidersBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoProvidersViewModel getViewModel() {
        return (CasinoProvidersViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoSharedViewModel getSharedCasinoModel() {
        return (CasinoSharedViewModel) this.sharedCasinoModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    private final HomeViewModel getHomeViewModel() {
        return (HomeViewModel) this.homeViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        observe(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bottomBarVisibility(false);
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(CasinoConstantsKt.ARG_PROVIDER_TYPE) : null;
        this.providedType = string;
        if (string != null) {
            this.currentTabType = string;
        }
        CasinoActionBar actionBar = getBinding().actionBar;
        Intrinsics.checkNotNullExpressionValue(actionBar, "actionBar");
        CasinoActionBar.init$default(actionBar, false, Integer.valueOf((int) R.string.chooseAProvider), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$onViewCreated$1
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
                NavigationUtil navigationUtil;
                navigationUtil = ProvidersFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, null, getStatusBarHeight(), 9, null);
        setUpRecyclerView();
        initTabs();
        startLoading();
        observeCouponVisibility();
    }

    private final void observeCouponVisibility() {
        getHomeViewModel().getCouponLiveData().observe(getViewLifecycleOwner(), new ProvidersFragment$sam$androidx_lifecycle_Observer$0(new Function1<CouponDomainModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$observeCouponVisibility$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CouponDomainModel couponDomainModel) {
                invoke2(couponDomainModel);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CouponDomainModel couponDomainModel) {
                if (couponDomainModel != null) {
                    ProvidersFragment.this.onCouponVisibilityChange(couponDomainModel.getBetsCount() > 0);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading() {
        ProvidersController providersController = this.providersController;
        if (providersController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("providersController");
            providersController = null;
        }
        providersController.setLoading(true);
        getViewModel().loadProviders(this.providedType);
    }

    private final void initTabs() {
        TabLayout.Tab tabAt;
        if (this.providedType == null) {
            TabLayout tabLayout = getBinding().tabLayout;
            Intrinsics.checkNotNullExpressionValue(tabLayout, "tabLayout");
            tabLayout.setVisibility(0);
            this.currentTabType = getSharedCasinoModel().getProviderType();
            getBinding().tabLayout.addTab(getBinding().tabLayout.newTab().setText(R.string.slots));
            getBinding().tabLayout.addTab(getBinding().tabLayout.newTab().setText(R.string.liveCasino));
            if (Intrinsics.areEqual(this.currentTabType, CasinoConstantsKt.TYPE_LIVE_CASINO) && (tabAt = getBinding().tabLayout.getTabAt(1)) != null) {
                tabAt.select();
            }
            getBinding().tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$initTabs$1
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabReselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabUnselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public void onTabSelected(TabLayout.Tab tab) {
                    ProvidersController providersController;
                    String str;
                    CasinoProvidersViewModel viewModel;
                    List<CasinoProvider> value;
                    CasinoProvidersViewModel viewModel2;
                    ProvidersFragment providersFragment = ProvidersFragment.this;
                    boolean z = false;
                    if (tab != null && tab.getPosition() == 0) {
                        z = true;
                    }
                    providersFragment.currentTabType = z ? CasinoConstantsKt.TYPE_SLOTS : CasinoConstantsKt.TYPE_LIVE_CASINO;
                    providersController = ProvidersFragment.this.providersController;
                    if (providersController == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("providersController");
                        providersController = null;
                    }
                    str = ProvidersFragment.this.currentTabType;
                    if (Intrinsics.areEqual(str, CasinoConstantsKt.TYPE_SLOTS)) {
                        viewModel2 = ProvidersFragment.this.getViewModel();
                        value = viewModel2.getSlotsProviders().getValue();
                        if (value == null) {
                            value = CollectionsKt.emptyList();
                        }
                    } else {
                        viewModel = ProvidersFragment.this.getViewModel();
                        value = viewModel.getLiveProviders().getValue();
                        if (value == null) {
                            value = CollectionsKt.emptyList();
                        }
                    }
                    providersController.setProviders(value);
                }
            });
            return;
        }
        TabLayout tabLayout2 = getBinding().tabLayout;
        Intrinsics.checkNotNullExpressionValue(tabLayout2, "tabLayout");
        tabLayout2.setVisibility(8);
    }

    private final void setUpRecyclerView() {
        PlaceHolderModel placeHolderModel = new PlaceHolderModel(PlaceHoldersUIData.DEFAULT_ERROR_PLACEHOLDER, null, Integer.valueOf((int) R.string.tryAgain), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$setUpRecyclerView$errorModel$1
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
                ProvidersFragment.this.startLoading();
            }
        }, null, null, 50, null);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        CasinoProvider provider = getSharedCasinoModel().getProvider();
        ProvidersController providersController = null;
        this.providersController = new ProvidersController(requireContext, provider != null ? provider.getId() : null, placeHolderModel, new Function1<CasinoProvider, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$setUpRecyclerView$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CasinoProvider casinoProvider) {
                invoke2(casinoProvider);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CasinoProvider it) {
                CasinoSharedViewModel sharedCasinoModel;
                String str;
                NavigationUtil navigationUtil;
                Intrinsics.checkNotNullParameter(it, "it");
                if (ProvidersFragment.this.isClickAllowed()) {
                    sharedCasinoModel = ProvidersFragment.this.getSharedCasinoModel();
                    str = ProvidersFragment.this.currentTabType;
                    sharedCasinoModel.updateProvider(it, str);
                    navigationUtil = ProvidersFragment.this.getNavigationUtil();
                    navigationUtil.popBackStack();
                }
            }
        });
        EpoxyRecyclerView epoxyRecyclerView = getBinding().epoxyProviders;
        ProvidersController providersController2 = this.providersController;
        if (providersController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("providersController");
        } else {
            providersController = providersController2;
        }
        epoxyRecyclerView.setController(providersController);
    }

    private final void observe(LifecycleOwner lifecycleOwner) {
        getViewModel().getSlotsProviders().observe(lifecycleOwner, new ProvidersFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends CasinoProvider>, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.ProvidersFragment$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CasinoProvider> list) {
                invoke2((List<CasinoProvider>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<CasinoProvider> list) {
                String str;
                ProvidersController providersController;
                ProvidersController providersController2;
                CasinoProvidersViewModel viewModel;
                str = ProvidersFragment.this.currentTabType;
                if (!Intrinsics.areEqual(str, CasinoConstantsKt.TYPE_SLOTS)) {
                    viewModel = ProvidersFragment.this.getViewModel();
                    list = viewModel.getLiveProviders().getValue();
                    if (list == null) {
                        list = CollectionsKt.emptyList();
                    }
                }
                List<CasinoProvider> list2 = list;
                ProvidersController providersController3 = null;
                if (list2 == null || list2.isEmpty()) {
                    providersController2 = ProvidersFragment.this.providersController;
                    if (providersController2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("providersController");
                    } else {
                        providersController3 = providersController2;
                    }
                    providersController3.setError(true);
                    return;
                }
                providersController = ProvidersFragment.this.providersController;
                if (providersController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("providersController");
                } else {
                    providersController3 = providersController;
                }
                Intrinsics.checkNotNull(list);
                providersController3.setProviders(list);
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getErrorMessageFlow(), new ProvidersFragment$observe$2(this, null)), lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCouponVisibilityChange(boolean z) {
        ProvidersController providersController = this.providersController;
        if (providersController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("providersController");
            providersController = null;
        }
        providersController.onCouponVisibilityChange(z, getHomeViewModel().isFastBetEnabled());
    }
}
