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
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.controllers.CasinoController;
import com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.SearchProvidersModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoryViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoSharedViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel;
import com.softlabs.bet20.architecture.features.casino.presentation.views.CasinoActionBar;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.databinding.FragmentCasinoBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.network.model.response.casino.CasinoCategory;
import com.softlabs.network.model.response.casino.CasinoGame;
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
import kotlin.jvm.functions.Function2;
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
/* compiled from: CasinoFragment.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\u0010\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020+H\u0002J\u0010\u00102\u001a\u00020+2\u0006\u00103\u001a\u000204H\u0002J\u0012\u00105\u001a\u00020+2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020+H\u0016J\u001a\u00109\u001a\u00020+2\u0006\u0010:\u001a\u00020;2\b\u00106\u001a\u0004\u0018\u000107H\u0016JM\u0010<\u001a\u00020+2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u0002042\b\b\u0002\u0010B\u001a\u0002042\n\b\u0002\u0010C\u001a\u0004\u0018\u0001042\n\b\u0002\u0010D\u001a\u0004\u0018\u00010@H\u0002¢\u0006\u0002\u0010EJ\b\u0010F\u001a\u00020+H\u0002J\u0012\u0010G\u001a\u00020+2\b\b\u0002\u0010H\u001a\u000204H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b\"\u0010#R\u001b\u0010%\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\b\u001a\u0004\b'\u0010(¨\u0006I"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/fragments/CasinoFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FragmentCasinoBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentCasinoBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "casinoController", "Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/controllers/CasinoController;", "categoryViewModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoCategoryViewModel;", "getCategoryViewModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoCategoryViewModel;", "categoryViewModel$delegate", "homeViewModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeViewModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeViewModel$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "sharedCasinoModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "getSharedCasinoModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoSharedViewModel;", "sharedCasinoModel$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoViewModel;", "viewModel$delegate", "initialize", "", "initializeActionBar", "initializeProvidersAndSearch", "observe", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "observeCouponVisibility", "onCouponVisibilityChange", "couponVisible", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "Landroid/view/View;", "openCategory", "categoryId", "", GlobalKt.ARG_TITLE, "", "withResume", "asSearch", "isLive", "devId", "(Ljava/lang/Long;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;)V", "setUpEpoxy", "startLoading", "reload", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoFragment extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(CasinoFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentCasinoBinding;", 0))};
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private final ViewBindingProperty binding$delegate;
    private CasinoController casinoController;
    private final Lazy categoryViewModel$delegate;
    private final Lazy homeViewModel$delegate;
    private final Lazy navigationUtil$delegate;
    private final Lazy sharedCasinoModel$delegate;
    private final Lazy viewModel$delegate;

    public CasinoFragment() {
        super(R.layout.fragment_casino);
        final CasinoFragment casinoFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(casinoFragment, new Function1<CasinoFragment, FragmentCasinoBinding>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentCasinoBinding invoke(CasinoFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentCasinoBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.categoryViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoCategoryViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$viewModel$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoCategoryViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoCategoryViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoCategoryViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function03 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$sharedViewModel$default$1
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
        this.homeViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$sharedViewModel$default$2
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
                Function0 function04 = function03;
                Function0 function05 = r4;
                Function0 function06 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function06);
                return resolveViewModel;
            }
        });
        final CasinoFragment casinoFragment2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = casinoFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        final Function0<FragmentActivity> function04 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$sharedViewModel$default$3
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
        this.sharedCasinoModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoSharedViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$sharedViewModel$default$4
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
                Function0 function05 = function04;
                Function0 function06 = r4;
                Function0 function07 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function05.invoke()).getViewModelStore();
                if (function06 == null || (defaultViewModelCreationExtras = (CreationExtras) function06.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(CasinoSharedViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function07);
                return resolveViewModel;
            }
        });
        final Function0<ParametersHolder> function05 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(CasinoFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = casinoFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function05);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentCasinoBinding getBinding() {
        return (FragmentCasinoBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final CasinoViewModel getViewModel() {
        return (CasinoViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoCategoryViewModel getCategoryViewModel() {
        return (CasinoCategoryViewModel) this.categoryViewModel$delegate.getValue();
    }

    private final HomeViewModel getHomeViewModel() {
        return (HomeViewModel) this.homeViewModel$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    private final CasinoSharedViewModel getSharedCasinoModel() {
        return (CasinoSharedViewModel) this.sharedCasinoModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getAmplitudeUtils().casinoOpened();
        getSharedCasinoModel().setProvider(null);
        observe(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        bottomBarVisibility(false);
        initialize();
        initializeActionBar();
        initializeProvidersAndSearch();
        observeCouponVisibility();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getBinding().searchProvidersModel.getSearch().setText("");
    }

    private final void observeCouponVisibility() {
        getHomeViewModel().getCouponLiveData().observe(getViewLifecycleOwner(), new CasinoFragment$sam$androidx_lifecycle_Observer$0(new Function1<CouponDomainModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$observeCouponVisibility$1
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
                    CasinoFragment.this.onCouponVisibilityChange(couponDomainModel.getBetsCount() > 0);
                }
            }
        }));
    }

    private final void initialize() {
        if (getSharedCasinoModel().getRequireProviderLossDueToBackFromCategories() || getSharedCasinoModel().getRequireProviderLossDueToBackFromCategory()) {
            getSharedCasinoModel().setRequireProviderLossDueToBackFromCategories(false);
            getSharedCasinoModel().setRequireProviderLossDueToBackFromCategory(false);
            getSharedCasinoModel().setProvider(null);
        }
        if (Intrinsics.areEqual(getSharedCasinoModel().getCategoryOpenedType(), CasinoConstantsKt.WITH_CASINO_LOBBY)) {
            getSharedCasinoModel().setCategoryOpenedType(null);
            getNavigationUtil().popBackStack();
        } else if (getSharedCasinoModel().getProvider() == null) {
            setUpEpoxy();
            startLoading$default(this, false, 1, null);
        } else {
            String string = getString(R.string.casino);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            openCategory$default(this, null, string, false, false, null, null, 57, null);
        }
    }

    private final void initializeProvidersAndSearch() {
        SearchProvidersModel searchProvidersModel = getBinding().searchProvidersModel;
        Intrinsics.checkNotNullExpressionValue(searchProvidersModel, "searchProvidersModel");
        searchProvidersModel.init(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$initializeProvidersAndSearch$1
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
                navigationUtil = CasinoFragment.this.getNavigationUtil();
                NavigationUtil.navigateToCasinoProvidersFragment$default(navigationUtil, null, 1, null);
            }
        }, (r19 & 2) != 0 ? null : null, (r19 & 4) != 0 ? null : null, (r19 & 8) != 0 ? null : null, (r19 & 16) != 0 ? null : getSharedCasinoModel().getProvider(), (r19 & 32) != 0 ? null : new Function1<View, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$initializeProvidersAndSearch$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity requireActivity = CasinoFragment.this.requireActivity();
                HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
                if (homeActivity != null) {
                    HomeActivity.showFastBet$default(homeActivity, false, false, 2, null);
                }
                CasinoFragment casinoFragment = CasinoFragment.this;
                String string = casinoFragment.getString(R.string.casino);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CasinoFragment.openCategory$default(casinoFragment, null, string, false, true, null, null, 49, null);
            }
        }, (r19 & 64) != 0 ? null : null, (r19 & 128) != 0 ? false : true, (r19 & 256) == 0 ? null : null);
    }

    private final void initializeActionBar() {
        CasinoActionBar actionBar = getBinding().actionBar;
        Intrinsics.checkNotNullExpressionValue(actionBar, "actionBar");
        CasinoActionBar.init$default(actionBar, false, Integer.valueOf((int) R.string.casino), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$initializeActionBar$1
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
                navigationUtil = CasinoFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
                CasinoFragment.this.bottomBarVisibility(true);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$initializeActionBar$2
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
                CasinoFragment.this.openCashOut();
            }
        }, getStatusBarHeight(), 1, null);
        getBinding().actionBar.updateBalance(getCategoryViewModel().getUserBalanceLiveData().getValue());
    }

    static /* synthetic */ void startLoading$default(CasinoFragment casinoFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        casinoFragment.startLoading(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading(boolean z) {
        getBinding().searchProvidersModel.startLoading();
        List<CasinoCategory> value = getViewModel().getCategoriesTop().getValue();
        CasinoController casinoController = null;
        if (((value == null || value.isEmpty()) ? 1 : null) != null || z) {
            getBinding().fadeBackgroundView.show();
            CasinoController casinoController2 = this.casinoController;
            if (casinoController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("casinoController");
                casinoController2 = null;
            }
            casinoController2.setLoading(true);
            getBinding().searchProvidersModel.setEnabled(false);
            String string = getString(R.string.popular);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            CasinoViewModel viewModel = getViewModel();
            CasinoProvider provider = getSharedCasinoModel().getProvider();
            viewModel.launchInitialLoad(provider != null ? provider.getId() : null, string);
            return;
        }
        CasinoController casinoController3 = this.casinoController;
        if (casinoController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("casinoController");
            casinoController3 = null;
        }
        List<CasinoCategory> value2 = getViewModel().getCategoriesTop().getValue();
        if (value2 == null) {
            value2 = CollectionsKt.emptyList();
        }
        casinoController3.setCategories(value2);
        CasinoController casinoController4 = this.casinoController;
        if (casinoController4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("casinoController");
        } else {
            casinoController = casinoController4;
        }
        casinoController.setLoading(false);
        getBinding().searchProvidersModel.endLoading();
        getBinding().searchProvidersModel.setEnabled(true);
    }

    private final void setUpEpoxy() {
        PlaceHoldersUIData placeHoldersUIData = PlaceHoldersUIData.DEFAULT_ERROR_PLACEHOLDER;
        Integer valueOf = Integer.valueOf((int) R.string.tryAgain);
        PlaceHolderModel placeHolderModel = new PlaceHolderModel(placeHoldersUIData, null, valueOf, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$errorModel$1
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
                CasinoFragment.this.startLoading(true);
            }
        }, null, null, 50, null);
        PlaceHolderModel placeHolderModel2 = new PlaceHolderModel(PlaceHoldersUIData.NO_INTERNET_PLACEHOLDER, null, valueOf, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$noInternetModel$1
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
                CasinoFragment.this.startLoading(true);
            }
        }, null, null, 50, null);
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        this.casinoController = new CasinoController(placeHolderModel, placeHolderModel2, requireContext, new Function2<CasinoCategory, String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(CasinoCategory casinoCategory, String str) {
                invoke2(casinoCategory, str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CasinoCategory category, String str) {
                Intrinsics.checkNotNullParameter(category, "category");
                CasinoFragment.openCategory$default(CasinoFragment.this, category.getId(), category.getName(), false, false, Boolean.valueOf(category.isLive()), str, 8, null);
            }
        }, new Function1<CasinoGame, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CasinoGame casinoGame) {
                invoke2(casinoGame);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(CasinoGame it) {
                CasinoCategoryViewModel categoryViewModel;
                Intrinsics.checkNotNullParameter(it, "it");
                categoryViewModel = CasinoFragment.this.getCategoryViewModel();
                Integer value = categoryViewModel.getDisableStatusCodeLiveData().getValue();
                if (value != null && value.intValue() == 4) {
                    BaseFragment.openBanDialog$default(CasinoFragment.this, 4, false, 2, null);
                } else if (value != null && value.intValue() == 2) {
                    BaseFragment.openBanDialog$default(CasinoFragment.this, 2, false, 2, null);
                } else {
                    CasinoFragment.this.openGame(it);
                }
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$3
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
                navigationUtil = CasinoFragment.this.getNavigationUtil();
                NavigationUtil.navigateToCasinoCategoriesFragment$default(navigationUtil, CasinoConstantsKt.TYPE_SLOTS, null, 2, null);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$setUpEpoxy$4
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
                navigationUtil = CasinoFragment.this.getNavigationUtil();
                NavigationUtil.navigateToCasinoCategoriesFragment$default(navigationUtil, CasinoConstantsKt.TYPE_LIVE_CASINO, null, 2, null);
            }
        });
        EpoxyRecyclerView epoxyRecyclerView = getBinding().epoxyView;
        CasinoController casinoController = this.casinoController;
        if (casinoController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("casinoController");
            casinoController = null;
        }
        epoxyRecyclerView.setController(casinoController);
    }

    private final void observe(LifecycleOwner lifecycleOwner) {
        getViewModel().getCategoriesTop().observe(lifecycleOwner, new CasinoFragment$sam$androidx_lifecycle_Observer$0(new Function1<List<? extends CasinoCategory>, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends CasinoCategory> list) {
                invoke2((List<CasinoCategory>) list);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(List<CasinoCategory> list) {
                CasinoController casinoController;
                CasinoController casinoController2;
                FragmentCasinoBinding binding;
                FragmentCasinoBinding binding2;
                FragmentCasinoBinding binding3;
                casinoController = CasinoFragment.this.casinoController;
                CasinoController casinoController3 = null;
                if (casinoController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("casinoController");
                    casinoController = null;
                }
                Intrinsics.checkNotNull(list);
                casinoController.setCategories(list);
                casinoController2 = CasinoFragment.this.casinoController;
                if (casinoController2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("casinoController");
                } else {
                    casinoController3 = casinoController2;
                }
                casinoController3.setLoading(false);
                binding = CasinoFragment.this.getBinding();
                binding.searchProvidersModel.endLoading();
                binding2 = CasinoFragment.this.getBinding();
                binding2.searchProvidersModel.setEnabled(true);
                binding3 = CasinoFragment.this.getBinding();
                binding3.fadeBackgroundView.hide();
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getErrorMessageFlow(), new CasinoFragment$observe$2(this, null)), lifecycleOwner);
        getCategoryViewModel().getUserBalanceLiveData().observe(lifecycleOwner, new CasinoFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.CasinoFragment$observe$3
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
                FragmentCasinoBinding binding;
                binding = CasinoFragment.this.getBinding();
                binding.actionBar.updateBalance(str);
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getNetworkStateFlow(), new CasinoFragment$observe$4(this, null)), lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void openCategory$default(CasinoFragment casinoFragment, Long l, String str, boolean z, boolean z2, Boolean bool, String str2, int i, Object obj) {
        casinoFragment.openCategory((i & 1) != 0 ? null : l, str, (i & 4) != 0 ? true : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : str2);
    }

    private final void openCategory(Long l, String str, boolean z, boolean z2, Boolean bool, String str2) {
        String str3;
        if (z) {
            getSharedCasinoModel().setCategoryOpenedType(CasinoConstantsKt.WITH_CASINO_LOBBY);
        }
        NavigationUtil navigationUtil = getNavigationUtil();
        if (bool != null) {
            str3 = bool.booleanValue() ? CasinoConstantsKt.TYPE_LIVE_CASINO : CasinoConstantsKt.TYPE_SLOTS;
        } else {
            str3 = null;
        }
        navigationUtil.navigateToCasinoCategoryFragment(l, z2, str3, str, z, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCouponVisibilityChange(boolean z) {
        CasinoController casinoController = this.casinoController;
        if (casinoController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("casinoController");
            casinoController = null;
        }
        casinoController.onCouponVisibilityChange(z, getHomeViewModel().isFastBetEnabled());
    }
}
