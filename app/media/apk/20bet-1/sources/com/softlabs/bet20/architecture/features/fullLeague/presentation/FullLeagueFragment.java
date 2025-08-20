package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.base.PlaceHolderModel;
import com.softlabs.bet20.architecture.core.common.base.PlaceHoldersUIData;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.CustomVibrationEffect;
import com.softlabs.bet20.architecture.core.common.utlis.CustomVibrator;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.core.view.customViews.animated.animatedViewUtils.LoaderUtilsKt;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.OutrightDataState;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.FullLeagueEpoxyController;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.OnEventClickListener;
import com.softlabs.bet20.architecture.features.home.presentation.HomeActivity;
import com.softlabs.bet20.databinding.FullLeagueFragmentBinding;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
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
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: FullLeagueFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0002J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"H\u0002J\u0010\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\"H\u0016J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020'H\u0016J$\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\b\u00100\u001a\u00020\u001eH\u0016J\b\u00101\u001a\u00020\u001eH\u0016J\b\u00102\u001a\u00020\u001eH\u0016J\u001a\u00103\u001a\u00020\u001e2\u0006\u00104\u001a\u00020)2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\t\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\t\u001a\u0004\b\u001a\u0010\u001b¨\u00065"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/FullLeagueFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/epoxy/OnEventClickListener;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/FullLeagueFragmentBinding;", "customVibrator", "Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrator;", "getCustomVibrator", "()Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrator;", "customVibrator$delegate", "epoxyController", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/epoxy/FullLeagueEpoxyController;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "viewModel", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/FullLeagueViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/FullLeagueViewModel;", "viewModel$delegate", "initEpoxy", "", "initObservers", "loadingState", "isLoading", "", "onAccountSuspended", "suspended", "onBetClick", "couponAddRequestData", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "onViewCreated", "view", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullLeagueFragment extends BaseFragment implements OnEventClickListener {
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private FullLeagueFragmentBinding binding;
    private final Lazy customVibrator$delegate;
    private FullLeagueEpoxyController epoxyController;
    private final Lazy userAlreadyLoggedInManager$delegate;
    private final Lazy viewModel$delegate;

    public FullLeagueFragment() {
        super(R.layout.full_league_fragment);
        final FullLeagueFragment fullLeagueFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<FullLeagueViewModel>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final FullLeagueViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(FullLeagueViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final FullLeagueFragment fullLeagueFragment2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = fullLeagueFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
        this.customVibrator$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<CustomVibrator>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.utlis.CustomVibrator, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final CustomVibrator invoke() {
                ComponentCallbacks componentCallbacks = fullLeagueFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(CustomVibrator.class), r2, r3);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$special$$inlined$inject$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = fullLeagueFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
    }

    private final FullLeagueViewModel getViewModel() {
        return (FullLeagueViewModel) this.viewModel$delegate.getValue();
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FullLeagueFragmentBinding inflate = FullLeagueFragmentBinding.inflate(inflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FullLeagueViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        viewModel.setLeagueId(arguments != null ? arguments.getLong(FullLeagueFragmentKt.OUTRIGHT_ID) : 0L);
        getViewModel().firstInit();
        initEpoxy();
        initObservers();
    }

    private final void initObservers() {
        getViewModel().getOutrightData().observe(getViewLifecycleOwner(), new FullLeagueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<OutrightDataState, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$initObservers$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutrightDataState outrightDataState) {
                invoke2(outrightDataState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutrightDataState outrightDataState) {
                FullLeagueFragmentBinding fullLeagueFragmentBinding;
                FullLeagueEpoxyController fullLeagueEpoxyController;
                FullLeagueFragmentBinding fullLeagueFragmentBinding2;
                FullLeagueFragment.this.loadingState(outrightDataState == null);
                FullLeagueEpoxyController fullLeagueEpoxyController2 = null;
                if (outrightDataState instanceof OutrightDataState.EmptyMarkets) {
                    fullLeagueFragmentBinding2 = FullLeagueFragment.this.binding;
                    if (fullLeagueFragmentBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fullLeagueFragmentBinding2 = null;
                    }
                    fullLeagueFragmentBinding2.actionBar.setData(((OutrightDataState.EmptyMarkets) outrightDataState).getLeagueStaticData());
                } else if (outrightDataState instanceof OutrightDataState.Success) {
                    fullLeagueFragmentBinding = FullLeagueFragment.this.binding;
                    if (fullLeagueFragmentBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fullLeagueFragmentBinding = null;
                    }
                    fullLeagueFragmentBinding.actionBar.setData(((OutrightDataState.Success) outrightDataState).getLeagueStaticData());
                }
                fullLeagueEpoxyController = FullLeagueFragment.this.epoxyController;
                if (fullLeagueEpoxyController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
                } else {
                    fullLeagueEpoxyController2 = fullLeagueEpoxyController;
                }
                fullLeagueEpoxyController2.setData(outrightDataState);
            }
        }));
        getViewModel().getCouponError().observe(getViewLifecycleOwner(), new FullLeagueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$initObservers$2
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
                userAlreadyLoggedInManager = FullLeagueFragment.this.getUserAlreadyLoggedInManager();
                if (userAlreadyLoggedInManager.isAuth()) {
                    BaseFragment.showErrorBalloonSnack$default(FullLeagueFragment.this, (int) R.string.snackBetError, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                }
            }
        }));
        getViewModel().getOutrightError().observe(getViewLifecycleOwner(), new FullLeagueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<OutrightDataState, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$initObservers$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OutrightDataState outrightDataState) {
                invoke2(outrightDataState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OutrightDataState outrightDataState) {
                if (outrightDataState instanceof OutrightDataState.TotalError) {
                    BaseFragment.showErrorBalloonSnack$default(FullLeagueFragment.this, (int) R.string.wrongData1, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadingState(boolean z) {
        FullLeagueFragmentBinding fullLeagueFragmentBinding = null;
        if (z) {
            LoaderView[] loaderViewArr = new LoaderView[9];
            FullLeagueFragmentBinding fullLeagueFragmentBinding2 = this.binding;
            if (fullLeagueFragmentBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding2 = null;
            }
            loaderViewArr[0] = fullLeagueFragmentBinding2.loaderView1;
            FullLeagueFragmentBinding fullLeagueFragmentBinding3 = this.binding;
            if (fullLeagueFragmentBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding3 = null;
            }
            loaderViewArr[1] = fullLeagueFragmentBinding3.loaderView2;
            FullLeagueFragmentBinding fullLeagueFragmentBinding4 = this.binding;
            if (fullLeagueFragmentBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding4 = null;
            }
            loaderViewArr[2] = fullLeagueFragmentBinding4.loaderView3;
            FullLeagueFragmentBinding fullLeagueFragmentBinding5 = this.binding;
            if (fullLeagueFragmentBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding5 = null;
            }
            loaderViewArr[3] = fullLeagueFragmentBinding5.loaderView4;
            FullLeagueFragmentBinding fullLeagueFragmentBinding6 = this.binding;
            if (fullLeagueFragmentBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding6 = null;
            }
            loaderViewArr[4] = fullLeagueFragmentBinding6.loaderView5;
            FullLeagueFragmentBinding fullLeagueFragmentBinding7 = this.binding;
            if (fullLeagueFragmentBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding7 = null;
            }
            loaderViewArr[5] = fullLeagueFragmentBinding7.loaderView6;
            FullLeagueFragmentBinding fullLeagueFragmentBinding8 = this.binding;
            if (fullLeagueFragmentBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding8 = null;
            }
            loaderViewArr[6] = fullLeagueFragmentBinding8.loaderView7;
            FullLeagueFragmentBinding fullLeagueFragmentBinding9 = this.binding;
            if (fullLeagueFragmentBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fullLeagueFragmentBinding9 = null;
            }
            loaderViewArr[7] = fullLeagueFragmentBinding9.loaderView8;
            FullLeagueFragmentBinding fullLeagueFragmentBinding10 = this.binding;
            if (fullLeagueFragmentBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fullLeagueFragmentBinding = fullLeagueFragmentBinding10;
            }
            loaderViewArr[8] = fullLeagueFragmentBinding.loaderView9;
            LoaderUtilsKt.startLoadingUi(CollectionsKt.listOf((Object[]) loaderViewArr), 0.6f, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragment$loadingState$1
                /* renamed from: invoke  reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        FullLeagueFragmentBinding fullLeagueFragmentBinding11 = this.binding;
        if (fullLeagueFragmentBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fullLeagueFragmentBinding = fullLeagueFragmentBinding11;
        }
        FrameLayout loaderViewHolder = fullLeagueFragmentBinding.loaderViewHolder;
        Intrinsics.checkNotNullExpressionValue(loaderViewHolder, "loaderViewHolder");
        ViewUtilsKt.fadeOutAnimation$default(loaderViewHolder, 200L, 0.0f, 0.0f, 12, null);
    }

    private final void initEpoxy() {
        this.epoxyController = new FullLeagueEpoxyController(new PlaceHolderModel(PlaceHoldersUIData.NO_DATA_FOUND_EMPTY_PLACEHOLDER, null, null, null, null, null, 62, null), this);
        FullLeagueFragmentBinding fullLeagueFragmentBinding = this.binding;
        FullLeagueEpoxyController fullLeagueEpoxyController = null;
        if (fullLeagueFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fullLeagueFragmentBinding = null;
        }
        EpoxyRecyclerView epoxyRecyclerView = fullLeagueFragmentBinding.recyclerView;
        FullLeagueEpoxyController fullLeagueEpoxyController2 = this.epoxyController;
        if (fullLeagueEpoxyController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("epoxyController");
        } else {
            fullLeagueEpoxyController = fullLeagueEpoxyController2;
        }
        epoxyRecyclerView.setController(fullLeagueEpoxyController);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.OnEventClickListener
    public void onBetClick(CouponAddRequestData couponAddRequestData) {
        Intrinsics.checkNotNullParameter(couponAddRequestData, "couponAddRequestData");
        if (getUserAlreadyLoggedInManager().isAuth()) {
            getCustomVibrator().vibrate(CustomVibrationEffect.LIGHT);
            if (getViewModel().makeNotBet(couponAddRequestData)) {
                getViewModel().deleteCoupon();
                return;
            }
            getViewModel().isShowLoading(couponAddRequestData, true);
            getAmplitudeUtils().betOddSelected(null, false, AmplitudeUtilsKt.FULL_LEAGUE_SCREEN_AMPLITUDE_EVENT);
            getViewModel().addCoupon(couponAddRequestData);
            return;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.softlabs.bet20.architecture.features.home.presentation.HomeActivity");
        BaseActivity.showNeedLoginDialog$default((HomeActivity) activity, false, 1, null);
    }

    @Override // com.softlabs.bet20.architecture.features.fullLeague.presentation.epoxy.OnEventClickListener
    public void onAccountSuspended(boolean z) {
        if (z) {
            openBanDialog(4, true);
        } else {
            openBanDialog(2, true);
        }
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().setIsActive(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        getViewModel().setIsActive(false);
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getViewModel().clearData();
    }
}
