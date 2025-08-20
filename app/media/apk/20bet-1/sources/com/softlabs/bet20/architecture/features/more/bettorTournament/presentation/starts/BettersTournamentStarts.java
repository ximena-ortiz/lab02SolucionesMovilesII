package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState;
import com.softlabs.bet20.architecture.features.more.morePresentation.adapter.PageAdapterKt;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.BettersTournamentStartsBinding;
import com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest;
import java.io.Serializable;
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
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: BettersTournamentStarts.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u001a\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006\""}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/BettersTournamentStarts;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/BettersTournamentStartsBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/BettersTournamentStartsBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/BettersTournamentStartsViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/BettersTournamentStartsViewModel;", "viewModel$delegate", "isJoinButtonVisibility", "", "isVisible", "", "newInstance", "bundle", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "openLeadBoardsWebView", "url", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettersTournamentStarts extends BaseFragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(BettersTournamentStarts.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/BettersTournamentStartsBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;
    private final Lazy navigationUtil$delegate;
    private final Lazy viewModel$delegate;

    public BettersTournamentStarts() {
        super(R.layout.betters_tournament_starts);
        final BettersTournamentStarts bettersTournamentStarts = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(bettersTournamentStarts, new Function1<BettersTournamentStarts, BettersTournamentStartsBinding>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final BettersTournamentStartsBinding invoke(BettersTournamentStarts fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return BettersTournamentStartsBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<BettersTournamentStartsViewModel>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStartsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final BettersTournamentStartsViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(BettersTournamentStartsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), function04, 4, null);
            }
        });
        final BettersTournamentStarts bettersTournamentStarts2 = this;
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = BettersTournamentStarts.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = bettersTournamentStarts2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
    }

    public final BettersTournamentStarts newInstance(Bundle bundle) {
        BettersTournamentStarts bettersTournamentStarts = new BettersTournamentStarts();
        bettersTournamentStarts.setArguments(bundle);
        return bettersTournamentStarts;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BettersTournamentStartsBinding getBinding() {
        return (BettersTournamentStartsBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BettersTournamentStartsViewModel getViewModel() {
        return (BettersTournamentStartsViewModel) this.viewModel$delegate.getValue();
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BettersTournamentStartsViewModel viewModel = getViewModel();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PageAdapterKt.DATA) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel");
        viewModel.setTournamentInfo((TournamentPresentationModel) serializable);
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(PageAdapterKt.OVERVIEW_DATA) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData");
        final OverViewData overViewData = (OverViewData) serializable2;
        getBinding().btnLeaderboards.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        getBinding().btnLeaderboardsGuest.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        getBinding().btnJoin.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        getViewModel().getTournament().observe(getViewLifecycleOwner(), new BettersTournamentStarts$sam$androidx_lifecycle_Observer$0(new BettersTournamentStarts$onViewCreated$1(this)));
        getBinding().btnJoin.setText(R.string.join);
        getBinding().btnJoin.setAllCapsToFalse();
        getBinding().title.setText(overViewData.getTitle());
        getBinding().daysLeft.setText(overViewData.getDaysLeft());
        getViewModel().getChangeTournamentsParticipationInfoData().observe(getViewLifecycleOwner(), new BettersTournamentStarts$sam$androidx_lifecycle_Observer$0(new Function1<ChangeParticipationState, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$onViewCreated$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChangeParticipationState changeParticipationState) {
                invoke2(changeParticipationState);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(ChangeParticipationState changeParticipationState) {
                BettersTournamentStartsBinding binding;
                BettersTournamentStartsBinding binding2;
                BettersTournamentStartsViewModel viewModel2;
                BettersTournamentStartsViewModel viewModel3;
                if (changeParticipationState instanceof ChangeParticipationState.Success) {
                    binding2 = BettersTournamentStarts.this.getBinding();
                    binding2.btnJoin.endAnimation();
                    viewModel2 = BettersTournamentStarts.this.getViewModel();
                    TournamentPresentationModel value = viewModel2.getTournament().getValue();
                    if (value != null) {
                        viewModel3 = BettersTournamentStarts.this.getViewModel();
                        viewModel3.updateTournamentsCacheIsNeedJoin(value);
                    }
                    BettersTournamentStarts.this.isJoinButtonVisibility(false);
                    BaseFragment.showSuccessBalloonSnack$default(BettersTournamentStarts.this, (int) R.string.successJoinBettersTournament, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, (Function1) null, 14, (Object) null);
                    return;
                }
                binding = BettersTournamentStarts.this.getBinding();
                binding.btnJoin.endAnimation();
                BaseFragment.showErrorBalloonSnack$default(BettersTournamentStarts.this, (int) R.string.wrongData1, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
            }
        }));
        getBinding().btnJoin.setClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BettersTournamentStarts.onViewCreated$lambda$0(BettersTournamentStarts.this, overViewData, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(BettersTournamentStarts this$0, OverViewData overViewData, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(overViewData, "$overViewData");
        this$0.getBinding().btnJoin.startAnimation();
        this$0.getViewModel().changeTournamentsParticipationInfo(new TournamentParticipationInfoRequest(overViewData.getTournamentId(), true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void isJoinButtonVisibility(boolean z) {
        Group authorizedUserButtons = getBinding().authorizedUserButtons;
        Intrinsics.checkNotNullExpressionValue(authorizedUserButtons, "authorizedUserButtons");
        authorizedUserButtons.setVisibility(z ? 0 : 8);
        AppCompatButton btnLeaderboardsGuest = getBinding().btnLeaderboardsGuest;
        Intrinsics.checkNotNullExpressionValue(btnLeaderboardsGuest, "btnLeaderboardsGuest");
        btnLeaderboardsGuest.setVisibility(z ^ true ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openLeadBoardsWebView(String str) {
        NavigationUtil navigationUtil = getNavigationUtil();
        String string = getString(R.string.leaderboards);
        WebContentType.BETTORS_TOURNAMENT bettors_tournament = WebContentType.BETTORS_TOURNAMENT.INSTANCE;
        Intrinsics.checkNotNull(string);
        navigationUtil.openWebView((r21 & 1) != 0 ? null : str, string, (r21 & 4) != 0 ? null : null, (r21 & 8) != 0 ? false : true, (r21 & 16) != 0 ? false : false, (r21 & 32) != 0 ? false : true, (r21 & 64) != 0 ? WebContentType.OTHER.INSTANCE : bettors_tournament, (r21 & 128) != 0 ? false : false);
    }
}
