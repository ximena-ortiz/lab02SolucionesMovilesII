package com.softlabs.bet20.architecture.features.live.presentation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.coroutines.WrapSameVal;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListController;
import com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventPresentationState;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel;
import com.softlabs.bet20.architecture.features.live.data.models.LiveSport;
import com.softlabs.bet20.architecture.features.live.presentation.LiveViewModel;
import com.softlabs.bet20.architecture.features.live.presentation.SportHorizontalMenuAdapter;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.OpenLiveLeagueFrom;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import com.softlabs.bet20.architecture.features.preMatch.presentation.fragments.SportExListFragment;
import com.softlabs.bet20.databinding.FragmentLiveBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.network.model.response.events.EventStatus;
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
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: LiveFragment.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020(H\u0002J\u0018\u0010*\u001a\u00020(2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020(H\u0016J\b\u00100\u001a\u00020(H\u0016J\b\u00101\u001a\u00020(H\u0016J\b\u00102\u001a\u00020(H\u0016J\u001a\u00103\u001a\u00020(2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020(H\u0002J\b\u00109\u001a\u00020(H\u0002J\u0010\u0010:\u001a\u00020(2\u0006\u0010-\u001a\u00020.H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/presentation/LiveFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$OnItemClickListener;", "()V", "adapter", "Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter;", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "animationLoader", "Landroid/view/ViewPropertyAnimator;", "binding", "Lcom/softlabs/bet20/databinding/FragmentLiveBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentLiveBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "homeModel", "Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "getHomeModel", "()Lcom/softlabs/bet20/architecture/features/home/presentation/HomeViewModel;", "homeModel$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "outcomeController", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListController;", "sportExListFragment", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/fragments/SportExListFragment;", "viewModel", "Lcom/softlabs/bet20/architecture/features/live/presentation/LiveViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/live/presentation/LiveViewModel;", "viewModel$delegate", "initTabView", "", "initializeActionBar", "onButtonClick", "id", "", GlobalKt.STORY_POSITION, "", "onPause", "onResume", "onStart", "onStop", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "startLeagues", "subsLiveData", "tabSelected", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LiveFragment extends BaseFragment implements SportHorizontalMenuAdapter.OnItemClickListener {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(LiveFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentLiveBinding;", 0))};
    public static final int $stable = 8;
    private SportHorizontalMenuAdapter adapter;
    private final Lazy amplitudeUtils$delegate;
    private ViewPropertyAnimator animationLoader;
    private final ViewBindingProperty binding$delegate;
    private final Lazy homeModel$delegate;
    private final Lazy navigationUtil$delegate;
    private EventListController outcomeController;
    private SportExListFragment sportExListFragment;
    private final Lazy viewModel$delegate;

    public LiveFragment() {
        super(R.layout.fragment_live);
        final LiveFragment liveFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(liveFragment, new Function1<LiveFragment, FragmentLiveBinding>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentLiveBinding invoke(LiveFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentLiveBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<LiveViewModel>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.live.presentation.LiveViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final LiveViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(LiveViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<FragmentActivity> function02 = new Function0<FragmentActivity>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$sharedViewModel$default$1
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
        this.homeModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<HomeViewModel>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$sharedViewModel$default$2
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
                Function0 function03 = function02;
                Function0 function04 = r4;
                Function0 function05 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function03.invoke()).getViewModelStore();
                if (function04 == null || (defaultViewModelCreationExtras = (CreationExtras) function04.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.adapter = new SportHorizontalMenuAdapter(this);
        final LiveFragment liveFragment2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = liveFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(LiveFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = liveFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentLiveBinding getBinding() {
        return (FragmentLiveBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveViewModel getViewModel() {
        return (LiveViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HomeViewModel getHomeModel() {
        return (HomeViewModel) this.homeModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        getViewModel().setScreenName(String.valueOf(getNavigationUtil().getCurrentDestination()));
        subsLiveData();
        getBinding().loader.playAnimation();
        initializeActionBar();
        getBinding().sportMenuRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        getBinding().sportMenuRecyclerView.addItemDecoration(new SportMenuItemDecorator());
        getBinding().sportMenuRecyclerView.setAdapter(this.adapter);
        getViewModel().getData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<LiveSport, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onViewCreated$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveSport liveSport) {
                invoke2(liveSport);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(LiveSport liveSport) {
                LiveViewModel viewModel;
                SportHorizontalMenuAdapter sportHorizontalMenuAdapter;
                FragmentLiveBinding binding;
                FragmentLiveBinding binding2;
                Sport sport;
                LiveViewModel viewModel2;
                LiveViewModel viewModel3;
                List<Sport> filteredSportList = liveSport.getFilteredSportList();
                if (filteredSportList == null) {
                    filteredSportList = CollectionsKt.emptyList();
                }
                viewModel = LiveFragment.this.getViewModel();
                if (viewModel.getSelectedPosition() == null && (sport = (Sport) CollectionsKt.firstOrNull((List<? extends Object>) filteredSportList)) != null) {
                    viewModel2 = LiveFragment.this.getViewModel();
                    viewModel2.setSelectedPosition(0);
                    viewModel3 = LiveFragment.this.getViewModel();
                    viewModel3.setSportId(sport.getId());
                    sport.setSelected(true);
                    LiveFragment.this.onButtonClick(sport.getId(), 0);
                }
                sportHorizontalMenuAdapter = LiveFragment.this.adapter;
                sportHorizontalMenuAdapter.update(filteredSportList);
                binding = LiveFragment.this.getBinding();
                binding.loader.cancelAnimation();
                binding2 = LiveFragment.this.getBinding();
                binding2.loader.setVisibility(8);
            }
        }));
        initTabView();
        startLeagues();
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        EventListController eventListController = new EventListController(requireContext, new PlaceHolderModel(null, null, Integer.valueOf((int) R.string.tryAgain), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onViewCreated$2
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
                LiveViewModel viewModel;
                FragmentLiveBinding binding;
                viewModel = LiveFragment.this.getViewModel();
                viewModel.getEvent(EventStatus.ONLINE, false);
                binding = LiveFragment.this.getBinding();
                binding.refreshLayout.setRefreshing(false);
            }
        }, null, null, 51, null), false, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onViewCreated$3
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
                LiveViewModel viewModel;
                viewModel = LiveFragment.this.getViewModel();
                viewModel.getEvent(EventStatus.ONLINE, true);
            }
        }, false, 0, R.dimen.margin2x, false, null, 292, null);
        this.outcomeController = eventListController;
        getBinding().eventList.setController(eventListController);
        getBinding().refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$$ExternalSyntheticLambda0
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                LiveFragment.onViewCreated$lambda$1(LiveFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(LiveFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().getEvent(EventStatus.ONLINE, false);
        this$0.getBinding().refreshLayout.setRefreshing(false);
    }

    private final void initializeActionBar() {
        CustomActionBar actionBar = getBinding().actionBar;
        Intrinsics.checkNotNullExpressionValue(actionBar, "actionBar");
        actionBar.init((r17 & 1) != 0 ? false : false, getResources().getText(R.string.live).toString(), (r17 & 4) != 0 ? null : null, (r17 & 8) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$initializeActionBar$1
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
                LiveFragment.this.openCashOut();
            }
        }, (r17 & 16) != 0 ? null : null, (r17 & 32) != 0 ? null : null, getStatusBarHeight());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        getBinding().loaderView1.playAnimation();
        getBinding().loaderView1.setAlpha(1.0f);
        getBinding().loaderView2.playAnimation();
        getBinding().loaderView2.setAlpha(0.6f);
        getBinding().loaderView3.playAnimation();
        getBinding().loaderView3.setAlpha(0.4f);
        getBinding().loaderView4.playAnimation();
        getBinding().loaderView4.setAlpha(0.2f);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        getHomeModel().getCouponLiveData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<CouponDomainModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onStart$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CouponDomainModel couponDomainModel) {
                invoke2(couponDomainModel);
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:3:0x0002, code lost:
                r0 = r2.this$0.outcomeController;
             */
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void invoke2(com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel r3) {
                /*
                    r2 = this;
                    if (r3 == 0) goto L20
                    com.softlabs.bet20.architecture.features.live.presentation.LiveFragment r0 = com.softlabs.bet20.architecture.features.live.presentation.LiveFragment.this
                    com.softlabs.bet20.architecture.core.common.eventlist.presentation.EventListController r0 = com.softlabs.bet20.architecture.features.live.presentation.LiveFragment.access$getOutcomeController$p(r0)
                    if (r0 == 0) goto L20
                    int r3 = r3.getBetsCount()
                    if (r3 <= 0) goto L12
                    r3 = 1
                    goto L13
                L12:
                    r3 = 0
                L13:
                    com.softlabs.bet20.architecture.features.live.presentation.LiveFragment r1 = com.softlabs.bet20.architecture.features.live.presentation.LiveFragment.this
                    com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel r1 = com.softlabs.bet20.architecture.features.live.presentation.LiveFragment.access$getHomeModel(r1)
                    boolean r1 = r1.isFastBetEnabled()
                    r0.onCouponVisibilityChange(r3, r1)
                L20:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onStart$1.invoke2(com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel):void");
            }
        }));
        getViewModel().getEventListLiveData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<EventPresentationState, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onStart$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventPresentationState eventPresentationState) {
                invoke2(eventPresentationState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(EventPresentationState eventPresentationState) {
                EventListController eventListController;
                FragmentLiveBinding binding;
                FragmentLiveBinding binding2;
                FragmentLiveBinding binding3;
                eventListController = LiveFragment.this.outcomeController;
                if (eventListController != null) {
                    eventListController.setPresentationState(eventPresentationState);
                }
                if (Intrinsics.areEqual(eventPresentationState, EventPresentationState.Error.INSTANCE)) {
                    if (booleanRef.element) {
                        LiveFragment liveFragment = LiveFragment.this;
                        binding3 = liveFragment.getBinding();
                        ViewPropertyAnimator duration = binding3.loaderEventList.animate().alpha(0.0f).setDuration(500L);
                        final LiveFragment liveFragment2 = LiveFragment.this;
                        liveFragment.animationLoader = duration.setListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onStart$2.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation) {
                                FragmentLiveBinding binding4;
                                FragmentLiveBinding binding5;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                binding4 = LiveFragment.this.getBinding();
                                binding4.loaderEventList.setAlpha(1.0f);
                                binding5 = LiveFragment.this.getBinding();
                                LinearLayout loaderEventList = binding5.loaderEventList;
                                Intrinsics.checkNotNullExpressionValue(loaderEventList, "loaderEventList");
                                loaderEventList.setVisibility(8);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationCancel(Animator animation) {
                                FragmentLiveBinding binding4;
                                FragmentLiveBinding binding5;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                binding4 = LiveFragment.this.getBinding();
                                binding4.loaderEventList.setAlpha(1.0f);
                                binding5 = LiveFragment.this.getBinding();
                                LinearLayout loaderEventList = binding5.loaderEventList;
                                Intrinsics.checkNotNullExpressionValue(loaderEventList, "loaderEventList");
                                loaderEventList.setVisibility(8);
                            }
                        });
                    }
                    booleanRef.element = false;
                } else if (Intrinsics.areEqual(eventPresentationState, EventPresentationState.Loading.INSTANCE)) {
                    booleanRef.element = true;
                    binding2 = LiveFragment.this.getBinding();
                    LinearLayout loaderEventList = binding2.loaderEventList;
                    Intrinsics.checkNotNullExpressionValue(loaderEventList, "loaderEventList");
                    loaderEventList.setVisibility(0);
                } else if (eventPresentationState instanceof EventPresentationState.Success) {
                    if (booleanRef.element) {
                        LiveFragment liveFragment3 = LiveFragment.this;
                        binding = liveFragment3.getBinding();
                        ViewPropertyAnimator duration2 = binding.loaderEventList.animate().alpha(0.0f).setDuration(500L);
                        final LiveFragment liveFragment4 = LiveFragment.this;
                        liveFragment3.animationLoader = duration2.setListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$onStart$2.2
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animation) {
                                FragmentLiveBinding binding4;
                                FragmentLiveBinding binding5;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                binding4 = LiveFragment.this.getBinding();
                                binding4.loaderEventList.setAlpha(1.0f);
                                binding5 = LiveFragment.this.getBinding();
                                LinearLayout loaderEventList2 = binding5.loaderEventList;
                                Intrinsics.checkNotNullExpressionValue(loaderEventList2, "loaderEventList");
                                loaderEventList2.setVisibility(8);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationCancel(Animator animation) {
                                FragmentLiveBinding binding4;
                                FragmentLiveBinding binding5;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                binding4 = LiveFragment.this.getBinding();
                                binding4.loaderEventList.setAlpha(1.0f);
                                binding5 = LiveFragment.this.getBinding();
                                LinearLayout loaderEventList2 = binding5.loaderEventList;
                                Intrinsics.checkNotNullExpressionValue(loaderEventList2, "loaderEventList");
                                loaderEventList2.setVisibility(8);
                            }
                        });
                    }
                    booleanRef.element = false;
                }
            }
        }));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ViewPropertyAnimator viewPropertyAnimator = this.animationLoader;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.animationLoader = null;
        super.onStop();
    }

    @Override // com.softlabs.bet20.architecture.features.live.presentation.SportHorizontalMenuAdapter.OnItemClickListener
    public void onButtonClick(long j, int i) {
        Integer selectedPosition = getViewModel().getSelectedPosition();
        if (selectedPosition != null && i == selectedPosition.intValue()) {
            return;
        }
        getViewModel().setSelectedPosition(Integer.valueOf(i));
        getViewModel().setSportId(j);
        if (i > 5) {
            getBinding().sportMenuRecyclerView.scrollToPosition(i);
        }
        getViewModel().getEvent(EventStatus.ONLINE, false);
        getBinding().eventList.scrollToPosition(0);
    }

    private final void subsLiveData() {
        getViewModel().getUserBalanceLiveData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$subsLiveData$1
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
                FragmentLiveBinding binding;
                binding = LiveFragment.this.getBinding();
                binding.actionBar.updateBalance(str);
            }
        }));
        getViewModel().getNavigationLiveData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<LiveViewModel.Navigation, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$subsLiveData$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LiveViewModel.Navigation navigation) {
                invoke2(navigation);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(LiveViewModel.Navigation navigation) {
                LiveViewModel viewModel;
                AmplitudeUtils amplitudeUtils;
                NavigationUtil navigationUtil;
                if (navigation != null) {
                    viewModel = LiveFragment.this.getViewModel();
                    Boolean bool = null;
                    viewModel.getNavigationLiveData().setValue(null);
                    if (navigation instanceof LiveViewModel.Navigation.NavToFullEvent) {
                        amplitudeUtils = LiveFragment.this.getAmplitudeUtils();
                        amplitudeUtils.fullEventOpened();
                        navigationUtil = LiveFragment.this.getNavigationUtil();
                        LiveViewModel.Navigation.NavToFullEvent navToFullEvent = (LiveViewModel.Navigation.NavToFullEvent) navigation;
                        navigationUtil.navigateToFullEventFragment(navToFullEvent.isHideFab(), navToFullEvent.getEventId(), navToFullEvent.getBroadcastLink(), (navToFullEvent.isTop() || navToFullEvent.isLiveTop()) ? true : true);
                    } else if (Intrinsics.areEqual(navigation, LiveViewModel.Navigation.NavToLoginDialog.INSTANCE)) {
                        FragmentActivity requireActivity = LiveFragment.this.requireActivity();
                        BaseActivity baseActivity = requireActivity instanceof BaseActivity ? (BaseActivity) requireActivity : null;
                        if (baseActivity != null) {
                            BaseActivity.showNeedLoginDialog$default(baseActivity, false, 1, null);
                        }
                    }
                }
            }
        }));
        getViewModel().isBetErrorLiveData().observe(getViewLifecycleOwner(), new LiveFragment$sam$androidx_lifecycle_Observer$0(new Function1<WrapSameVal<Integer>, Unit>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$subsLiveData$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WrapSameVal<Integer> wrapSameVal) {
                invoke2(wrapSameVal);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(WrapSameVal<Integer> wrapSameVal) {
                LiveViewModel viewModel;
                if ((wrapSameVal != null ? wrapSameVal.getValue() : null) != null) {
                    BaseFragment.showErrorBalloonSnack$default(LiveFragment.this, wrapSameVal.getValue().intValue(), (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                    viewModel = LiveFragment.this.getViewModel();
                    viewModel.isBetErrorLiveData().setValue(null);
                }
            }
        }));
        Flow onEach = FlowKt.onEach(getViewModel().getErrorMessageFlow(), new LiveFragment$subsLiveData$4(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
    }

    private final void startLeagues() {
        if (this.sportExListFragment == null) {
            SportExListFragment newInstance = SportExListFragment.Companion.newInstance(PreMatchMode.Live.INSTANCE, false, OpenLiveLeagueFrom.LIVE);
            getChildFragmentManager().beginTransaction().replace(R.id.leaguesListView, newInstance).commit();
            this.sportExListFragment = newInstance;
        }
    }

    private final void initTabView() {
        getBinding().tabLayout.addTab(getBinding().tabLayout.newTab().setText(R.string.events));
        getBinding().tabLayout.addTab(getBinding().tabLayout.newTab().setText(R.string.sports));
        TabLayout.Tab tabAt = getBinding().tabLayout.getTabAt(getViewModel().getTabPosition());
        if (tabAt != null) {
            tabAt.select();
        }
        tabSelected(getViewModel().getTabPosition());
        getBinding().tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.live.presentation.LiveFragment$initTabView$1
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabReselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabUnselected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public void onTabSelected(TabLayout.Tab tab) {
                Intrinsics.checkNotNullParameter(tab, "tab");
                LiveFragment.this.tabSelected(tab.getPosition());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tabSelected(int i) {
        if (i == 0) {
            getViewModel().setTabPosition(0);
            getBinding().eventList.setVisibility(0);
            getBinding().leaguesListView.setVisibility(8);
            getBinding().sportMenuRecyclerView.setVisibility(0);
        } else if (i != 1) {
        } else {
            getViewModel().setTabPosition(1);
            getBinding().eventList.setVisibility(8);
            getBinding().leaguesListView.setVisibility(0);
            getBinding().sportMenuRecyclerView.setVisibility(8);
            CouponDomainModel value = getHomeModel().getCouponLiveData().getValue();
            boolean z = NumberKt.orZero(value != null ? Integer.valueOf(value.getBetsCount()) : null) > 0;
            SportExListFragment sportExListFragment = this.sportExListFragment;
            if (sportExListFragment != null) {
                sportExListFragment.onCouponVisibilityChange(z);
            }
        }
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getViewModel().getSelectedPosition() != null) {
            SportHorizontalMenuAdapter sportHorizontalMenuAdapter = this.adapter;
            Integer selectedPosition = getViewModel().getSelectedPosition();
            Intrinsics.checkNotNull(selectedPosition);
            sportHorizontalMenuAdapter.setSelectedPosition(selectedPosition.intValue());
            SportHorizontalMenuAdapter sportHorizontalMenuAdapter2 = this.adapter;
            Integer selectedPosition2 = getViewModel().getSelectedPosition();
            Intrinsics.checkNotNull(selectedPosition2);
            sportHorizontalMenuAdapter2.notifyItemChanged(selectedPosition2.intValue());
        }
        getViewModel().getEvent(EventStatus.ONLINE, true);
        getViewModel().setIsActive(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        getViewModel().setIsActive(false);
        super.onPause();
    }
}
