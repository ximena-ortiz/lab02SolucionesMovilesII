package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.lose;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData;
import com.softlabs.bet20.architecture.features.more.morePresentation.adapter.PageAdapterKt;
import com.softlabs.bet20.databinding.BettersTournamentLoseBinding;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
/* compiled from: BettersTournamentLose.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/lose/BettersTournamentLose;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/BettersTournamentLoseBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/BettersTournamentLoseBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "newInstance", "bundle", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "savedInstanceState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettersTournamentLose extends Fragment {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(BettersTournamentLose.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/BettersTournamentLoseBinding;", 0))};
    public static final int $stable = 8;
    private final ViewBindingProperty binding$delegate;

    public BettersTournamentLose() {
        super(R.layout.betters_tournament_lose);
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(this, new Function1<BettersTournamentLose, BettersTournamentLoseBinding>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.lose.BettersTournamentLose$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final BettersTournamentLoseBinding invoke(BettersTournamentLose fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return BettersTournamentLoseBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
    }

    public final BettersTournamentLose newInstance(Bundle bundle) {
        BettersTournamentLose bettersTournamentLose = new BettersTournamentLose();
        bettersTournamentLose.setArguments(bundle);
        return bettersTournamentLose;
    }

    private final BettersTournamentLoseBinding getBinding() {
        return (BettersTournamentLoseBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(PageAdapterKt.OVERVIEW_DATA) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData");
        getBinding().title.setText(((OverViewData) serializable).getTitle());
    }
}
