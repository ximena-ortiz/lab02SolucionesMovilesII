package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts;

import android.view.View;
import androidx.appcompat.widget.AppCompatButton;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import com.softlabs.bet20.databinding.BettersTournamentStartsBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* compiled from: BettersTournamentStarts.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "tournament", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class BettersTournamentStarts$onViewCreated$1 extends Lambda implements Function1<TournamentPresentationModel, Unit> {
    final /* synthetic */ BettersTournamentStarts this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BettersTournamentStarts$onViewCreated$1(BettersTournamentStarts bettersTournamentStarts) {
        super(1);
        this.this$0 = bettersTournamentStarts;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TournamentPresentationModel tournamentPresentationModel) {
        invoke2(tournamentPresentationModel);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(final TournamentPresentationModel tournamentPresentationModel) {
        BettersTournamentStartsBinding binding;
        BettersTournamentStartsBinding binding2;
        BettersTournamentStartsBinding binding3;
        this.this$0.isJoinButtonVisibility(tournamentPresentationModel != null ? tournamentPresentationModel.isNeedJoinBtn() : true);
        binding = this.this$0.getBinding();
        binding.valuePrizeFund.setText(tournamentPresentationModel != null ? tournamentPresentationModel.getPrizeFund() : null);
        binding2 = this.this$0.getBinding();
        AppCompatButton appCompatButton = binding2.btnLeaderboards;
        final BettersTournamentStarts bettersTournamentStarts = this.this$0;
        appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$onViewCreated$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BettersTournamentStarts$onViewCreated$1.invoke$lambda$0(BettersTournamentStarts.this, tournamentPresentationModel, view);
            }
        });
        binding3 = this.this$0.getBinding();
        AppCompatButton appCompatButton2 = binding3.btnLeaderboardsGuest;
        final BettersTournamentStarts bettersTournamentStarts2 = this.this$0;
        appCompatButton2.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.BettersTournamentStarts$onViewCreated$1$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BettersTournamentStarts$onViewCreated$1.invoke$lambda$1(BettersTournamentStarts.this, tournamentPresentationModel, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(BettersTournamentStarts this$0, TournamentPresentationModel tournamentPresentationModel, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openLeadBoardsWebView((tournamentPresentationModel == null || (r1 = tournamentPresentationModel.getWebViewUrl()) == null) ? "" : "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$1(BettersTournamentStarts this$0, TournamentPresentationModel tournamentPresentationModel, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.openLeadBoardsWebView((tournamentPresentationModel == null || (r1 = tournamentPresentationModel.getWebViewUrl()) == null) ? "" : "");
    }
}
