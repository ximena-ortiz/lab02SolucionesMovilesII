package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable;

import android.content.ComponentCallbacks;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.InLeadBoardPresentationModel;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.StatusOfTournament;
import com.softlabs.bet20.architecture.features.more.morePresentation.adapter.PageAdapterKt;
import com.softlabs.bet20.architecture.features.web.presentation.WebContentType;
import com.softlabs.bet20.databinding.BettersTournamentPersonInGameBinding;
import java.io.Serializable;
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
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
/* compiled from: BettersTournamentPersonInGame.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016H\u0016J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentPersonInGame;", "Landroidx/fragment/app/Fragment;", "()V", "adapter", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentInGameAdapter;", "binding", "Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "buildLoadingModel", "", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/InLeadBoardPresentationModel;", "newInstance", "bundle", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "openLeadBoardsWebView", "url", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettersTournamentPersonInGame extends Fragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(BettersTournamentPersonInGame.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameBinding;", 0))};
    public static final int $stable = 8;
    private final BettersTournamentInGameAdapter adapter;
    private final ViewBindingProperty binding$delegate;
    private final Lazy navigationUtil$delegate;

    public BettersTournamentPersonInGame() {
        super(R.layout.betters_tournament_person_in_game);
        this.adapter = new BettersTournamentInGameAdapter();
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(this, new Function1<BettersTournamentPersonInGame, BettersTournamentPersonInGameBinding>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentPersonInGame$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final BettersTournamentPersonInGameBinding invoke(BettersTournamentPersonInGame fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return BettersTournamentPersonInGameBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final BettersTournamentPersonInGame bettersTournamentPersonInGame = this;
        final Function0<ParametersHolder> function0 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentPersonInGame$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                FragmentManager supportFragmentManager;
                Object[] objArr = new Object[1];
                FragmentActivity activity = BettersTournamentPersonInGame.this.getActivity();
                objArr[0] = (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentById(R.id.navHostFragment);
                return ParametersHolderKt.parametersOf(objArr);
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentPersonInGame$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = bettersTournamentPersonInGame;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function0);
            }
        });
    }

    public final BettersTournamentPersonInGame newInstance(Bundle bundle) {
        BettersTournamentPersonInGame bettersTournamentPersonInGame = new BettersTournamentPersonInGame();
        bettersTournamentPersonInGame.setArguments(bundle);
        return bettersTournamentPersonInGame;
    }

    private final BettersTournamentPersonInGameBinding getBinding() {
        return (BettersTournamentPersonInGameBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PageAdapterKt.DATA) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type kotlin.collections.List<com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.InLeadBoardPresentationModel>");
        List<InLeadBoardPresentationModel> list = (List) serializable;
        Bundle arguments2 = getArguments();
        Serializable serializable2 = arguments2 != null ? arguments2.getSerializable(PageAdapterKt.OVERVIEW_DATA) : null;
        Intrinsics.checkNotNull(serializable2, "null cannot be cast to non-null type com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData");
        OverViewData overViewData = (OverViewData) serializable2;
        getBinding().recyclerView.setAdapter(this.adapter);
        this.adapter.setOnLeaderBoardClick(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentPersonInGame$onViewCreated$1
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
            public final void invoke2(String webViewUrl) {
                Intrinsics.checkNotNullParameter(webViewUrl, "webViewUrl");
                BettersTournamentPersonInGame.this.openLeadBoardsWebView(webViewUrl);
            }
        });
        if (overViewData.getStatus() == StatusOfTournament.LOADING) {
            this.adapter.setLeadBoards(buildLoadingModel());
            return;
        }
        getBinding().title.setText(overViewData.getTitle());
        getBinding().daysLeft.setText(overViewData.getDaysLeft());
        this.adapter.setLeadBoards(list);
    }

    private final List<InLeadBoardPresentationModel> buildLoadingModel() {
        return CollectionsKt.listOf((Object[]) new InLeadBoardPresentationModel[]{new InLeadBoardPresentationModel(), new InLeadBoardPresentationModel(), new InLeadBoardPresentationModel()});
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
