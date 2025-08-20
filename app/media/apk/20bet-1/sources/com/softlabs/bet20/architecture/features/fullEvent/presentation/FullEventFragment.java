package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.GridLayoutManager;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.material.tabs.TabLayout;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.CustomVibrationEffect;
import com.softlabs.bet20.architecture.core.common.utlis.CustomVibrator;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customBehaviours.FullEventBehaviour;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.animatedViewUtils.LoaderUtilsKt;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.core.view.utils.DateAndTimeCombo;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import com.softlabs.bet20.architecture.features.betslip.presentation.BetFragmentKt;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponDomainModel;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventEvent;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.EpoxyEventController;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ActionBarGeneralPresentationModel;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.ActionBarPresentationModel;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.FullEventActionBarView;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoFragment;
import com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoViewModel;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.FragmentFullEventBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.socket.domain.model.BroadcastState;
import io.sentry.protocol.Device;
import java.util.ArrayList;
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
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
import timber.log.Timber;
/* compiled from: FullEventFragment.kt */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u001fH\u0002J\b\u0010>\u001a\u00020:H\u0002J\u0012\u0010?\u001a\u00020:2\b\u0010@\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010A\u001a\u00020:H\u0002J\b\u0010B\u001a\u00020:H\u0002J\b\u0010C\u001a\u00020:H\u0002J\b\u0010D\u001a\u00020:H\u0002J\b\u0010E\u001a\u00020:H\u0002J\b\u0010F\u001a\u00020:H\u0002J\u0012\u0010G\u001a\u00020:2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010H\u001a\u00020:H\u0002J\u0017\u0010I\u001a\u00020:2\b\u0010J\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010KJ\b\u0010L\u001a\u00020\u0011H\u0002J\b\u0010M\u001a\u00020\u0011H\u0002J\u0010\u0010N\u001a\u00020:2\u0006\u0010O\u001a\u00020\u0011H\u0016J\u0010\u0010P\u001a\u00020:2\u0006\u0010Q\u001a\u00020RH\u0016J$\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0016J\b\u0010[\u001a\u00020:H\u0016J\b\u0010\\\u001a\u00020:H\u0016J\b\u0010]\u001a\u00020:H\u0016J\b\u0010^\u001a\u00020:H\u0016J\u0012\u0010_\u001a\u00020:2\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\u0012\u0010b\u001a\u00020:2\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\u0012\u0010c\u001a\u00020:2\b\u0010`\u001a\u0004\u0018\u00010aH\u0016J\u001a\u0010d\u001a\u00020:2\u0006\u0010e\u001a\u00020T2\b\u0010Y\u001a\u0004\u0018\u00010ZH\u0016J\b\u0010f\u001a\u00020:H\u0002J\u0010\u0010g\u001a\u00020:2\u0006\u0010h\u001a\u00020\u0011H\u0002J\b\u0010i\u001a\u00020:H\u0002J\b\u0010j\u001a\u00020:H\u0002J\b\u0010k\u001a\u00020:H\u0002J\b\u0010l\u001a\u00020:H\u0002J\u0010\u0010m\u001a\u00020:2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010n\u001a\u00020:H\u0002J\b\u0010o\u001a\u00020:H\u0002J\b\u0010p\u001a\u00020:H\u0002J\b\u0010q\u001a\u00020:H\u0002J\b\u0010r\u001a\u00020:H\u0002J\u0012\u0010s\u001a\u00020:2\b\u0010t\u001a\u0004\u0018\u00010uH\u0002J\b\u0010v\u001a\u00020:H\u0002J\b\u0010w\u001a\u00020:H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\"\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b)\u0010*R\u000e\u0010,\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\f\u001a\u0004\b1\u00102R\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\f\u001a\u0004\b6\u00107¨\u0006x"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/TabSelectedListener;", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/epoxy/EpoxyEventController$OnEventClickListener;", "()V", "_binding", "Lcom/softlabs/bet20/databinding/FragmentFullEventBinding;", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentFullEventBinding;", "blockMarketRefresh", "", "currentStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "customVibrator", "Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrator;", "getCustomVibrator", "()Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrator;", "customVibrator$delegate", "epoxyController", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/epoxy/EpoxyEventController;", "isPaused", "isTopLeagueEvent", "Ljava/lang/Boolean;", GlobalKt.ARG_LINK_BROADCAST, "", "liveVideoFragment", "Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoFragment;", Device.JsonKeys.MODEL, "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventViewModel;", "getModel", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventViewModel;", "model$delegate", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "selectedTabName", "tabIndex", "", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "videoViewModel", "Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoViewModel;", "getVideoViewModel", "()Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoViewModel;", "videoViewModel$delegate", "addLiveVideoTab", "", GlobalKt.ARG_EVENT_ID, "", "broadcastLink", "closeWithResult", "createInstanceOfLiveVideoFragment", "link", "disableMarketRefresh", "getDataFromBundle", "goBack", "initEpoxy", "initListeners", "initObservers", "initVideoFragment", "initialization", "isFabVisible", "isVisible", "(Ljava/lang/Boolean;)V", "liveVideoTabExist", "marketGroupIsDiff", "onAccountSuspended", "suspended", "onBetClick", "couponAddRequestData", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onDestroyView", "onResume", "onStop", "onTabReselected", "tab", "Lcom/google/android/material/tabs/TabLayout$Tab;", "onTabSelected", "onTabUnselected", "onViewCreated", "view", "refreshEventStatus", "refreshMarketFilter", "isNeedDiffForOdds", "refreshMarketGroups", "refreshMarketListData", "removeLiveVideoFragment", "removeLiveVideoTab", "selectTabAfterRefresh", "setComplete", "setContentToActionBar", "setContentToEpoxy", "setDefaultSelectedName", "setPause", "showData", "data", "Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarGeneralPresentationModel;", "successUiLoading", "updateData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventFragment extends BaseFragment implements TabSelectedListener, EpoxyEventController.OnEventClickListener {
    public static final int $stable = 8;
    private FragmentFullEventBinding _binding;
    private final Lazy amplitudeUtils$delegate;
    private boolean blockMarketRefresh;
    private EventStatus currentStatus;
    private final Lazy customVibrator$delegate;
    private EpoxyEventController epoxyController;
    private boolean isPaused;
    private Boolean isTopLeagueEvent;
    private String linkBroadcast;
    private VideoFragment liveVideoFragment;
    private final Lazy model$delegate;
    private final Lazy navigationUtil$delegate;
    private String selectedTabName;
    private int tabIndex;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy videoViewModel$delegate;

    /* compiled from: FullEventFragment.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EventStatus.values().length];
            try {
                iArr[EventStatus.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EventStatus.ENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EventStatus.CLOSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EventStatus.DEAD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
    public void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
    public void onTabUnselected(TabLayout.Tab tab) {
    }

    public FullEventFragment() {
        final FullEventFragment fullEventFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.model$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<FullEventViewModel>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final FullEventViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(FullEventViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final Function0<Fragment> function02 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$viewModel$default$3
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.videoViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VideoViewModel>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$viewModel$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final VideoViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(VideoViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function05);
                return resolveViewModel;
            }
        });
        this.selectedTabName = "";
        this.linkBroadcast = "";
        final FullEventFragment fullEventFragment2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = fullEventFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        this.customVibrator$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<CustomVibrator>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.utlis.CustomVibrator, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CustomVibrator invoke() {
                ComponentCallbacks componentCallbacks = fullEventFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(CustomVibrator.class), r2, r3);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = fullEventFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        final Function0<ParametersHolder> function03 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = FullEventFragment.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$special$$inlined$inject$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = fullEventFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function03);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentFullEventBinding getBinding() {
        FragmentFullEventBinding fragmentFullEventBinding = this._binding;
        Intrinsics.checkNotNull(fragmentFullEventBinding);
        return fragmentFullEventBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FullEventViewModel getModel() {
        return (FullEventViewModel) this.model$delegate.getValue();
    }

    private final VideoViewModel getVideoViewModel() {
        return (VideoViewModel) this.videoViewModel$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    private final CustomVibrator getCustomVibrator() {
        return (CustomVibrator) this.customVibrator$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ActionBar supportActionBar;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentFullEventBinding.inflate(inflater, viewGroup, false);
        FragmentActivity requireActivity = requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null && (supportActionBar = homeActivity.getSupportActionBar()) != null) {
            supportActionBar.hide();
        }
        Bundle arguments = getArguments();
        isFabVisible(arguments != null ? Boolean.valueOf(arguments.getBoolean(GlobalKt.ARG_FAB_IS_VISIBLE, false)) : null);
        CoordinatorLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        initialization();
    }

    private final void initialization() {
        initEpoxy();
        initObservers();
        hideKeyboard();
        getDataFromBundle();
        initListeners();
    }

    private final void getDataFromBundle() {
        SavedStateHandle savedStateHandle;
        MutableLiveData liveData;
        NavBackStackEntry currentBackStackEntry = FragmentKt.findNavController(this).getCurrentBackStackEntry();
        if (currentBackStackEntry != null && (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) != null && (liveData = savedStateHandle.getLiveData(BetFragmentKt.IS_BET_SLIP_EMPTY)) != null) {
            liveData.observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$getDataFromBundle$1
                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke2(bool);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2(Boolean bool) {
                    Intrinsics.checkNotNull(bool);
                    if (bool.booleanValue()) {
                        FullEventFragment.this.goBack();
                    }
                }
            }));
        }
        Bundle arguments = getArguments();
        this.isTopLeagueEvent = arguments != null ? Boolean.valueOf(arguments.getBoolean(GlobalKt.ARG_IS_TOP)) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        getModel().clearEventData();
        getBinding().marketTabLayout.removeOnTabSelectedListener();
        getModel().getLoadingStatus().setValue(false);
        getModel().isNoMarkets().setValue(false);
        getModel().getEventData().setValue(null);
        super.onStop();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        TabLayout.Tab tabAt;
        if (getModel().getIsNeedToSelectLiveVideoTab() && liveVideoTabExist() && (tabAt = getBinding().customActionBar.getFullEventTabLayout().getTabAt(1)) != null) {
            tabAt.select();
        }
        FullEventViewModel model = getModel();
        Bundle arguments = getArguments();
        model.initEventId(arguments != null ? Long.valueOf(arguments.getLong(GlobalKt.ARG_EVENT_ID, 0L)) : null);
        this.currentStatus = null;
        super.onResume();
        getBinding().marketTabLayout.addOnTabSelectedListener(this);
    }

    private final boolean liveVideoTabExist() {
        TabLayout.Tab tabAt = getBinding().customActionBar.getFullEventTabLayout().getTabAt(1);
        return Intrinsics.areEqual(tabAt != null ? tabAt.getText() : null, getString(R.string.liveVideo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void successUiLoading() {
        FragmentFullEventBinding binding = getBinding();
        FrameLayout loaderViewHolder = binding.loaderViewHolder;
        Intrinsics.checkNotNullExpressionValue(loaderViewHolder, "loaderViewHolder");
        ViewUtilsKt.fadeOutAnimation$default(loaderViewHolder, 200L, 0.0f, 0.0f, 12, null);
        TabLayoutWithCustomTextView marketTabLayout = binding.marketTabLayout;
        Intrinsics.checkNotNullExpressionValue(marketTabLayout, "marketTabLayout");
        ViewUtilsKt.fadeInAnimation$default(marketTabLayout, 700L, 0.0f, 0.0f, 0.0f, 28, null);
        EpoxyRecyclerView recyclerView = binding.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        ViewUtilsKt.fadeInAnimation$default(recyclerView, 700L, 0.0f, 0.0f, 0.0f, 28, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initVideoFragment(final String str) {
        getBinding().customActionBar.setOnLiveVideoSelectedNavigation(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initVideoFragment$1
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
                FullEventFragment.this.createInstanceOfLiveVideoFragment(str);
            }
        });
        getBinding().customActionBar.setOnLiveVideoUnSelectedNavigation(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initVideoFragment$2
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
                FullEventFragment.this.removeLiveVideoFragment();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createInstanceOfLiveVideoFragment(String str) {
        FragmentManager supportFragmentManager;
        FragmentTransaction beginTransaction;
        FragmentTransaction replace;
        ActionBarPresentationModel actionBarModel;
        ActionBarGeneralPresentationModel value = getModel().getActionBarData().getValue();
        String titleTextView = (value == null || (actionBarModel = value.getActionBarModel()) == null) ? null : actionBarModel.getTitleTextView();
        Bundle bundle = new Bundle();
        bundle.putString(GlobalKt.ARG_LINK_BROADCAST, str);
        bundle.putString(GlobalKt.ARG_SPORT_NAME, titleTextView);
        if (this.liveVideoFragment != null) {
            removeLiveVideoFragment();
        }
        VideoFragment newInstance = VideoFragment.Companion.newInstance(bundle);
        this.liveVideoFragment = newInstance;
        if (newInstance != null) {
            FragmentActivity requireActivity = requireActivity();
            HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
            if (homeActivity == null || (supportFragmentManager = homeActivity.getSupportFragmentManager()) == null || (beginTransaction = supportFragmentManager.beginTransaction()) == null || (replace = beginTransaction.replace(R.id.videoFragmentContainer, newInstance)) == null) {
                return;
            }
            replace.commit();
        }
    }

    private final void initObservers() {
        getModel().getLoadingStatus().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                FragmentFullEventBinding binding;
                FragmentFullEventBinding binding2;
                FragmentFullEventBinding binding3;
                FragmentFullEventBinding binding4;
                FragmentFullEventBinding binding5;
                FragmentFullEventBinding binding6;
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    FullEventFragment.this.successUiLoading();
                    return;
                }
                binding = FullEventFragment.this.getBinding();
                binding2 = FullEventFragment.this.getBinding();
                binding3 = FullEventFragment.this.getBinding();
                binding4 = FullEventFragment.this.getBinding();
                binding5 = FullEventFragment.this.getBinding();
                binding6 = FullEventFragment.this.getBinding();
                List listOf = CollectionsKt.listOf((Object[]) new LoaderView[]{binding.loaderView1, binding2.loaderView2, binding3.loaderView3, binding4.loaderView4, binding5.loaderView5, binding6.loaderView6});
                final FullEventFragment fullEventFragment = FullEventFragment.this;
                LoaderUtilsKt.startLoadingUi(listOf, 0.6f, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$1.1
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
                        FragmentFullEventBinding binding7;
                        binding7 = FullEventFragment.this.getBinding();
                        FrameLayout loaderViewHolder = binding7.loaderViewHolder;
                        Intrinsics.checkNotNullExpressionValue(loaderViewHolder, "loaderViewHolder");
                        loaderViewHolder.setVisibility(0);
                        TabLayoutWithCustomTextView marketTabLayout = binding7.marketTabLayout;
                        Intrinsics.checkNotNullExpressionValue(marketTabLayout, "marketTabLayout");
                        marketTabLayout.setVisibility(8);
                        EpoxyRecyclerView recyclerView = binding7.recyclerView;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                        recyclerView.setVisibility(8);
                    }
                });
            }
        }));
        getModel().getCouponError().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$2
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
                UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                userAlreadyLoggedInManager = FullEventFragment.this.getUserAlreadyLoggedInManager();
                if (userAlreadyLoggedInManager.isAuth()) {
                    BaseFragment.showErrorBalloonSnack$default(FullEventFragment.this, (int) R.string.snackBetError, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                }
            }
        }));
        getModel().getEventData().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<FullEventPresentationModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FullEventPresentationModel fullEventPresentationModel) {
                invoke2(fullEventPresentationModel);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(FullEventPresentationModel fullEventPresentationModel) {
                FullEventFragment.this.setContentToEpoxy();
                FullEventFragment.this.initVideoFragment(fullEventPresentationModel != null ? fullEventPresentationModel.getBroadCastLink() : null);
            }
        }));
        getModel().getActionBarData().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<ActionBarGeneralPresentationModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActionBarGeneralPresentationModel actionBarGeneralPresentationModel) {
                invoke2(actionBarGeneralPresentationModel);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(ActionBarGeneralPresentationModel actionBarGeneralPresentationModel) {
                FullEventViewModel model;
                FullEventFragment.this.setContentToActionBar();
                model = FullEventFragment.this.getModel();
                model.isPrematchLiveData().setValue(Boolean.valueOf(actionBarGeneralPresentationModel.getActionBarModel().isTypePreMatch()));
            }
        }));
        getModel().getApiStatusIsEnable().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                FullEventFragment.this.updateData();
            }
        }));
        Flow onEach = FlowKt.onEach(getModel().getErrorMessageFlow(), new FullEventFragment$initObservers$6(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
        getModel().getCouponDataLiveData().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<CouponDomainModel, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$7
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
                FullEventFragment.this.updateData();
            }
        }));
        new VideoFragment().getEndedStream().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$8
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                FullEventViewModel model;
                FragmentFullEventBinding binding;
                model = FullEventFragment.this.getModel();
                ActionBarGeneralPresentationModel value = model.getActionBarData().getValue();
                if (value != null) {
                    binding = FullEventFragment.this.getBinding();
                    FullEventActionBarView customActionBar = binding.customActionBar;
                    Intrinsics.checkNotNullExpressionValue(customActionBar, "customActionBar");
                    FullEventActionBarView.setData$default(customActionBar, value, false, 2, null);
                }
            }
        }));
        getModel().isNoMarkets().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$9
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                EpoxyEventController epoxyEventController;
                FragmentFullEventBinding binding;
                epoxyEventController = FullEventFragment.this.epoxyController;
                if (epoxyEventController != null) {
                    epoxyEventController.setData(null);
                }
                binding = FullEventFragment.this.getBinding();
                TabLayoutWithCustomTextView marketTabLayout = binding.marketTabLayout;
                Intrinsics.checkNotNullExpressionValue(marketTabLayout, "marketTabLayout");
                TabLayoutWithCustomTextView tabLayoutWithCustomTextView = marketTabLayout;
                Intrinsics.checkNotNull(bool);
                tabLayoutWithCustomTextView.setVisibility(bool.booleanValue() ? 8 : 0);
            }
        }));
        Flow onEach2 = FlowKt.onEach(getModel().getNetworkStateFlow(), new FullEventFragment$initObservers$10(this, null));
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach2, viewLifecycleOwner2);
        getModel().getBroadcastLiveData().observe(getViewLifecycleOwner(), new FullEventFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<BroadcastState, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initObservers$11
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BroadcastState broadcastState) {
                invoke2(broadcastState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BroadcastState broadcastState) {
                try {
                    boolean z = true;
                    if (broadcastState instanceof BroadcastState.BroadcastAdded ? true : broadcastState instanceof BroadcastState.BroadcastEnabled) {
                        String link = broadcastState.getLink();
                        if (link != null) {
                            FullEventFragment.this.addLiveVideoTab(broadcastState.getEventId(), link);
                        }
                    } else if (broadcastState instanceof BroadcastState.BroadcastUpdated) {
                        FullEventFragment.this.removeLiveVideoFragment();
                        FullEventFragment.this.createInstanceOfLiveVideoFragment(((BroadcastState.BroadcastUpdated) broadcastState).getLink());
                    } else {
                        if (!(broadcastState instanceof BroadcastState.BroadcastDisabled)) {
                            z = broadcastState instanceof BroadcastState.BroadcastRemoved;
                        }
                        if (z) {
                            FullEventFragment.this.removeLiveVideoTab();
                        }
                    }
                } catch (Exception e) {
                    Timber.Tree tag = Timber.Forest.tag("broadcastException");
                    tag.e("Broadcast Exception: " + e, new Object[0]);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeLiveVideoFragment() {
        FragmentManager supportFragmentManager;
        FragmentTransaction beginTransaction;
        FragmentTransaction remove;
        FragmentManager supportFragmentManager2;
        if (this.liveVideoFragment != null) {
            FragmentActivity activity = getActivity();
            HomeActivity homeActivity = activity instanceof HomeActivity ? (HomeActivity) activity : null;
            Fragment findFragmentById = (homeActivity == null || (supportFragmentManager2 = homeActivity.getSupportFragmentManager()) == null) ? null : supportFragmentManager2.findFragmentById(R.id.videoFragmentContainer);
            boolean z = false;
            if (findFragmentById != null && findFragmentById.isResumed()) {
                z = true;
            }
            if (z) {
                FragmentActivity activity2 = getActivity();
                HomeActivity homeActivity2 = activity2 instanceof HomeActivity ? (HomeActivity) activity2 : null;
                if (homeActivity2 != null && (supportFragmentManager = homeActivity2.getSupportFragmentManager()) != null && (beginTransaction = supportFragmentManager.beginTransaction()) != null && (remove = beginTransaction.remove(findFragmentById)) != null) {
                    remove.commit();
                }
            }
        }
        this.liveVideoFragment = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addLiveVideoTab(long j, String str) {
        getModel().setNewBroadcastLink(j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removeLiveVideoTab() {
        removeLiveVideoFragment();
        TabLayout.Tab tabAt = getBinding().customActionBar.getFullEventTabLayout().getTabAt(0);
        if (tabAt != null) {
            tabAt.select();
        }
        TabLayout.Tab tabAt2 = getBinding().customActionBar.getFullEventTabLayout().getTabAt(1);
        TabLayout.TabView tabView = tabAt2 != null ? tabAt2.view : null;
        if (tabView == null) {
            return;
        }
        tabView.setVisibility(8);
    }

    private final void initListeners() {
        getBinding().customActionBar.setOnBackClickListener(new FullEventActionBarView.OnBackClickListener() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initListeners$1
            @Override // com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.FullEventActionBarView.OnBackClickListener
            public void onHomeClick() {
                FullEventFragment.this.goBack();
            }
        });
    }

    private final void initEpoxy() {
        new PlaceHolderModel(PlaceHoldersUIData.FULL_EVENT_EMPTY_PLACEHOLDER, null, Integer.valueOf((int) R.string.tryAgain), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$initEpoxy$emptyModel$1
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
                FullEventViewModel model;
                model = FullEventFragment.this.getModel();
                model.startLoading();
            }
        }, null, null, 50, null);
        FullEventFragment fullEventFragment = this;
        this.epoxyController = new EpoxyEventController(fullEventFragment);
        EpoxyRecyclerView epoxyRecyclerView = getBinding().recyclerView;
        EpoxyEventController epoxyEventController = this.epoxyController;
        if (epoxyEventController == null) {
            epoxyEventController = new EpoxyEventController(fullEventFragment);
        }
        epoxyRecyclerView.setController(epoxyEventController);
        getBinding().recyclerView.setLayoutManager(new GridLayoutManager(requireContext(), 6));
    }

    private final void showData(final ActionBarGeneralPresentationModel actionBarGeneralPresentationModel) {
        if (actionBarGeneralPresentationModel != null) {
            ViewGroup.LayoutParams layoutParams = getBinding().header.getLayoutParams();
            CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
            if ((layoutParams2 != null ? layoutParams2.getBehavior() : null) == null) {
                FullEventBehaviour fullEventBehaviour = new FullEventBehaviour(null, null);
                Boolean value = getModel().isPrematchLiveData().getValue();
                fullEventBehaviour.setPrematch(value == null ? false : value.booleanValue());
                fullEventBehaviour.addOnTabSelectedListener(new TabSelectedListener() { // from class: com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventFragment$showData$1
                    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
                    public void onTabReselected(TabLayout.Tab tab) {
                    }

                    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
                    public void onTabSelected(TabLayout.Tab tab) {
                        NavigationUtil navigationUtil;
                        Integer statisticExist;
                        FullEventEvent event = ActionBarGeneralPresentationModel.this.getEventInfoModel().getGeneralFields().getEvent();
                        if (((event == null || (statisticExist = event.getStatisticExist()) == null) ? 0 : statisticExist.intValue()) == 1 && ActionBarGeneralPresentationModel.this.getActionBarModel().isTypePreMatch()) {
                            if (Intrinsics.areEqual(tab != null ? tab.getText() : null, this.getString(R.string.stats))) {
                                navigationUtil = this.getNavigationUtil();
                                String statisticsUrl = ActionBarGeneralPresentationModel.this.getStatisticsUrl();
                                String string = this.getString(R.string.stats);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                navigationUtil.openWebView((r21 & 1) != 0 ? null : statisticsUrl, string, (r21 & 4) != 0 ? null : null, (r21 & 8) != 0 ? false : false, (r21 & 16) != 0 ? false : false, (r21 & 32) != 0 ? false : false, (r21 & 64) != 0 ? WebContentType.OTHER.INSTANCE : null, (r21 & 128) != 0 ? false : false);
                            }
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams3 = getBinding().header.getLayoutParams();
                CoordinatorLayout.LayoutParams layoutParams4 = layoutParams3 instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams3 : null;
                if (layoutParams4 != null) {
                    layoutParams4.setBehavior(fullEventBehaviour);
                }
            }
            FullEventActionBarView customActionBar = getBinding().customActionBar;
            Intrinsics.checkNotNullExpressionValue(customActionBar, "customActionBar");
            FullEventActionBarView.setData$default(customActionBar, actionBarGeneralPresentationModel, false, 2, null);
        }
    }

    private final void isFabVisible(Boolean bool) {
        HomeActivity homeActivity;
        if (bool != null) {
            if (bool.booleanValue()) {
                FragmentActivity requireActivity = requireActivity();
                homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
                if (homeActivity != null) {
                    homeActivity.showCoupon();
                    return;
                }
                return;
            }
            FragmentActivity requireActivity2 = requireActivity();
            homeActivity = requireActivity2 instanceof HomeActivity ? (HomeActivity) requireActivity2 : null;
            if (homeActivity != null) {
                homeActivity.hideCoupon();
            }
        }
    }

    private final boolean marketGroupIsDiff() {
        List<String> groups;
        List<String> groups2;
        FullEventPresentationModel value = getModel().getEventData().getValue();
        if (((value == null || (groups2 = value.getGroups()) == null) ? 0 : groups2.size()) != getBinding().marketTabLayout.getTabCount()) {
            return true;
        }
        FullEventPresentationModel value2 = getModel().getEventData().getValue();
        if (value2 != null && (groups = value2.getGroups()) != null) {
            int i = 0;
            for (Object obj : groups) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (!Intrinsics.areEqual(getBinding().marketTabLayout.getTabTextAt(i), (String) obj)) {
                    return true;
                }
                i = i2;
            }
        }
        return false;
    }

    private final void refreshMarketGroups() {
        if (marketGroupIsDiff()) {
            getBinding().marketTabLayout.removeOnTabSelectedListener();
            FullEventPresentationModel value = getModel().getEventData().getValue();
            List<String> groups = value != null ? value.getGroups() : null;
            getBinding().marketTabLayout.replaceAllTabsWithNames(groups);
            int tabCount = getBinding().marketTabLayout.getTabCount();
            int i = 0;
            while (true) {
                if (i >= tabCount) {
                    break;
                } else if (Intrinsics.areEqual(getBinding().marketTabLayout.getTabTextAt(i), this.selectedTabName)) {
                    this.tabIndex = i;
                    selectTabAfterRefresh(i);
                    break;
                } else {
                    i++;
                }
            }
            if ((groups != null ? groups.size() : 0) > 1 && Intrinsics.areEqual((Object) getModel().getLoadingStatus().getValue(), (Object) false)) {
                TabLayoutWithCustomTextView marketTabLayout = getBinding().marketTabLayout;
                Intrinsics.checkNotNullExpressionValue(marketTabLayout, "marketTabLayout");
                marketTabLayout.setVisibility(8);
            }
            getBinding().marketTabLayout.addOnTabSelectedListener(this);
            refreshMarketFilter(false);
        }
    }

    private final void selectTabAfterRefresh(int i) {
        TabLayout.Tab tabAt = getBinding().marketTabLayout.getTabAt(i);
        if (tabAt != null) {
            tabAt.select();
        }
        getBinding().marketTabLayout.setScrollPosition(i, 0.0f, true);
    }

    private final void refreshMarketFilter(boolean z) {
        if (this.selectedTabName.length() == 0) {
            setDefaultSelectedName();
        }
        FullEventPresentationModel value = getModel().getEventData().getValue();
        if (value != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : value.getBetsOneGroup()) {
                if (Intrinsics.areEqual(((BetsOneGroup) obj).getGroupName(), this.selectedTabName)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            if (z) {
                EpoxyEventController epoxyEventController = this.epoxyController;
                if (epoxyEventController != null) {
                    epoxyEventController.setData(getModel().makeDiffForOdds((BetsOneGroup) CollectionsKt.firstOrNull((List<? extends Object>) arrayList2), this.selectedTabName));
                    return;
                }
                return;
            }
            EpoxyEventController epoxyEventController2 = this.epoxyController;
            if (epoxyEventController2 != null) {
                epoxyEventController2.setData(CollectionsKt.firstOrNull((List<? extends Object>) arrayList2));
            }
        }
    }

    private final void setDefaultSelectedName() {
        TabLayout.Tab tabAt;
        if (getBinding().marketTabLayout.getTabCount() == 1) {
            this.tabIndex = 0;
            String tabTextAt = getBinding().marketTabLayout.getTabTextAt(0);
            this.selectedTabName = tabTextAt != null ? tabTextAt : "";
        } else {
            if (getBinding().marketTabLayout.getTabCount() > 1) {
                TabLayoutWithCustomTextView tabLayoutWithCustomTextView = getBinding().marketTabLayout;
                String string = getResources().getString(R.string.analytics);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (tabLayoutWithCustomTextView.isTitleExists(string)) {
                    this.tabIndex = 1;
                    String tabTextAt2 = getBinding().marketTabLayout.getTabTextAt(1);
                    this.selectedTabName = tabTextAt2 != null ? tabTextAt2 : "";
                }
            }
            if (getBinding().marketTabLayout.getTabCount() > 1) {
                TabLayoutWithCustomTextView tabLayoutWithCustomTextView2 = getBinding().marketTabLayout;
                String string2 = getResources().getString(R.string.analytics);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (!tabLayoutWithCustomTextView2.isTitleExists(string2)) {
                    this.tabIndex = 0;
                    String tabTextAt3 = getBinding().marketTabLayout.getTabTextAt(0);
                    this.selectedTabName = tabTextAt3 != null ? tabTextAt3 : "";
                }
            }
            this.tabIndex = -1;
            this.selectedTabName = "";
        }
        if (!NumberKt.isPositive(this.tabIndex) || (tabAt = getBinding().marketTabLayout.getTabAt(this.tabIndex)) == null) {
            return;
        }
        tabAt.select();
    }

    private final void refreshEventStatus() {
        FullEventPresentationModel value = getModel().getEventData().getValue();
        if (value != null) {
            FullEventEvent event = value.getGeneralFields().getEvent();
            Intrinsics.checkNotNull(event);
            int i = WhenMappings.$EnumSwitchMapping$0[event.getStatus().ordinal()];
            if (i == 1) {
                setPause();
            } else if (i == 2) {
                this.isPaused = false;
                setComplete();
            } else if (i == 3 || i == 4) {
                this.isPaused = false;
                closeWithResult();
            } else if (value.isMarketSuspended() || (getModel().getApiStatusIsEnable().getValue() != null && !Intrinsics.areEqual((Object) getModel().getApiStatusIsEnable().getValue(), (Object) true))) {
                this.blockMarketRefresh = true;
                refreshMarketListData();
                setPause();
            } else {
                this.isPaused = false;
                disableMarketRefresh();
            }
            if (event.getStatus() != this.currentStatus) {
                EventStatus status = event.getStatus();
                this.currentStatus = status;
                if (status == EventStatus.ONLINE || this.currentStatus == EventStatus.STOPPED) {
                    ActionBarGeneralPresentationModel value2 = getModel().getActionBarData().getValue();
                    ActionBarGeneralPresentationModel value3 = getModel().getActionBarData().getValue();
                    DateAndTimeCombo dateTime = value3 != null ? value3.getDateTime() : null;
                    if (value2 != null) {
                        getBinding().customActionBar.switchToLive(value2, dateTime);
                    }
                }
            }
        }
    }

    private final void setPause() {
        if (this.isPaused) {
            return;
        }
        Boolean value = getModel().getApiStatusIsEnable().getValue();
        if (value != null) {
            BaseFragment.showWarningBalloonSnack$default(this, value.booleanValue() ? R.string.eventIsPaused : R.string.allEventsPaused, (BalloonSnack.LengthOfBalloonSnack) null, BalloonSnack.BalloonIcon.PAUSE, 2, (Object) null);
        }
        this.isPaused = true;
    }

    private final void setComplete() {
        BaseFragment.showErrorBalloonSnack$default(this, (int) R.string.eventEnded, (BalloonSnack.LengthOfBalloonSnack) null, BalloonSnack.BalloonIcon.FLAG, 2, (Object) null);
        EpoxyEventController epoxyEventController = this.epoxyController;
        if (epoxyEventController != null) {
            epoxyEventController.setData(new BetsOneGroup());
        }
        this.blockMarketRefresh = true;
    }

    private final void disableMarketRefresh() {
        this.blockMarketRefresh = false;
    }

    private final void refreshMarketListData() {
        if (this.blockMarketRefresh || getModel().getEventData().getValue() == null) {
            return;
        }
        refreshMarketFilter(false);
    }

    private final void closeWithResult() {
        Bundle bundle = new Bundle();
        bundle.putInt(GlobalKt.ARG_SNACK_BG_ID, R.drawable.bg_grad_red);
        bundle.putInt(GlobalKt.ARG_SNACK_ICON_ID, R.drawable.ic_snack_bin);
        bundle.putInt(GlobalKt.ARG_SNACK_MSG_ID, R.string.eventWasDeleted);
        FragmentActivity requireActivity = requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null) {
            homeActivity.tempResultLauncherForFragment(GlobalKt.RESULT_SHOW_SNACK, bundle);
        }
        FragmentKt.findNavController(this).popBackStack();
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.TabSelectedListener
    public void onTabSelected(TabLayout.Tab tab) {
        this.selectedTabName = String.valueOf(getBinding().marketTabLayout.getText(tab));
        getAmplitudeUtils().fullEventChangedGroup(this.selectedTabName);
        this.tabIndex = tab != null ? tab.getPosition() : 0;
        refreshMarketFilter(true);
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.EpoxyEventController.OnEventClickListener
    public void onBetClick(CouponAddRequestData couponAddRequestData) {
        Intrinsics.checkNotNullParameter(couponAddRequestData, "couponAddRequestData");
        if (getUserAlreadyLoggedInManager().isAuth()) {
            getCustomVibrator().vibrate(CustomVibrationEffect.LIGHT);
            if (getModel().makeNotBet(couponAddRequestData)) {
                getModel().deleteCoupon();
                return;
            }
            getModel().isShowLoading(couponAddRequestData, true);
            Boolean bool = this.isTopLeagueEvent;
            if (bool != null) {
                getAmplitudeUtils().betOddSelected(this.selectedTabName, bool.booleanValue(), AmplitudeUtilsKt.FULLEVENT_SCREEN_AMPLITUDE_EVENT);
            }
            getModel().addCoupon(couponAddRequestData);
            return;
        }
        FragmentActivity requireActivity = requireActivity();
        HomeActivity homeActivity = requireActivity instanceof HomeActivity ? (HomeActivity) requireActivity : null;
        if (homeActivity != null) {
            BaseActivity.showNeedLoginDialog$default(homeActivity, false, 1, null);
        }
    }

    @Override // com.softlabs.bet20.architecture.features.fullEvent.presentation.epoxy.EpoxyEventController.OnEventClickListener
    public void onAccountSuspended(boolean z) {
        if (z) {
            openBanDialog(4, true);
        } else {
            openBanDialog(2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goBack() {
        getModel().clearEventData();
        FragmentKt.findNavController(this).popBackStack();
        removeLiveVideoFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentToEpoxy() {
        if (getModel().getActionBarData().getValue() != null) {
            updateData();
            return;
        }
        EpoxyEventController epoxyEventController = this.epoxyController;
        if (epoxyEventController != null) {
            epoxyEventController.setData(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setContentToActionBar() {
        ActionBarGeneralPresentationModel value = getModel().getActionBarData().getValue();
        if (value != null) {
            showData(value);
            return;
        }
        EpoxyEventController epoxyEventController = this.epoxyController;
        if (epoxyEventController != null) {
            epoxyEventController.setData(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData() {
        refreshMarketGroups();
        refreshEventStatus();
        refreshMarketListData();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        removeLiveVideoFragment();
        getModel().setEventId(-1L);
        super.onDestroyView();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getModel().setIsNeedToSelectLiveVideoTab(false);
        getVideoViewModel().setIsSoundActive(false);
        this._binding = null;
    }
}
