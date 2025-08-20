package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.InLeadBoardPresentationModel;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentInGameAdapter;
import com.softlabs.bet20.databinding.BettersTournamentPersonInGameItemBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BettersTournamentInGameAdapter.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u001c\u0010\u0016\u001a\u00020\u000f2\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015H\u0016R0\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR(\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentInGameAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentInGameAdapter$BettersTournamentInGameViewHolder;", "()V", "value", "", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/InLeadBoardPresentationModel;", "leadBoards", "getLeadBoards", "()Ljava/util/List;", "setLeadBoards", "(Ljava/util/List;)V", "onLeaderBoardClick", "Lkotlin/Function1;", "", "", "getOnLeaderBoardClick", "()Lkotlin/jvm/functions/Function1;", "setOnLeaderBoardClick", "(Lkotlin/jvm/functions/Function1;)V", "getItemCount", "", "onBindViewHolder", "holder", GlobalKt.STORY_POSITION, "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "BettersTournamentInGameViewHolder", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettersTournamentInGameAdapter extends RecyclerView.Adapter<BettersTournamentInGameViewHolder> {
    public static final int $stable = 8;
    private List<InLeadBoardPresentationModel> leadBoards = CollectionsKt.emptyList();
    private Function1<? super String, Unit> onLeaderBoardClick;

    public final Function1<String, Unit> getOnLeaderBoardClick() {
        return this.onLeaderBoardClick;
    }

    public final void setOnLeaderBoardClick(Function1<? super String, Unit> function1) {
        this.onLeaderBoardClick = function1;
    }

    public final List<InLeadBoardPresentationModel> getLeadBoards() {
        return this.leadBoards;
    }

    public final void setLeadBoards(List<InLeadBoardPresentationModel> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.leadBoards = value;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BettersTournamentInGameViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        BettersTournamentPersonInGameItemBinding inflate = BettersTournamentPersonInGameItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new BettersTournamentInGameViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BettersTournamentInGameViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.insertToUI(this.leadBoards.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.leadBoards.size();
    }

    /* compiled from: BettersTournamentInGameAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentInGameAdapter$BettersTournamentInGameViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameItemBinding;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/inTable/BettersTournamentInGameAdapter;Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameItemBinding;)V", "getBinding", "()Lcom/softlabs/bet20/databinding/BettersTournamentPersonInGameItemBinding;", "insertToUI", "", "item", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/InLeadBoardPresentationModel;", "isUserInLeadBoardVisibility", "isInLeadBoard", "", "userInLeadBoard", "userNotInLeadBoard", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public final class BettersTournamentInGameViewHolder extends RecyclerView.ViewHolder {
        private final BettersTournamentPersonInGameItemBinding binding;
        final /* synthetic */ BettersTournamentInGameAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BettersTournamentInGameViewHolder(BettersTournamentInGameAdapter bettersTournamentInGameAdapter, BettersTournamentPersonInGameItemBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = bettersTournamentInGameAdapter;
            this.binding = binding;
        }

        public final BettersTournamentPersonInGameItemBinding getBinding() {
            return this.binding;
        }

        public final void insertToUI(final InLeadBoardPresentationModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.binding.mainContainer.setBackgroundResource(item.getColorSchemeTournaments().getImg());
            ConstraintLayout constraintLayout = this.binding.mainContainer;
            final BettersTournamentInGameAdapter bettersTournamentInGameAdapter = this.this$0;
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.inTable.BettersTournamentInGameAdapter$BettersTournamentInGameViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BettersTournamentInGameAdapter.BettersTournamentInGameViewHolder.insertToUI$lambda$0(BettersTournamentInGameAdapter.this, item, view);
                }
            });
            if (item.isPersonInLeaderboard()) {
                userInLeadBoard(item);
            } else {
                userNotInLeadBoard(item);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void insertToUI$lambda$0(BettersTournamentInGameAdapter this$0, InLeadBoardPresentationModel item, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            Function1<String, Unit> onLeaderBoardClick = this$0.getOnLeaderBoardClick();
            if (onLeaderBoardClick != null) {
                onLeaderBoardClick.invoke(item.getWebViewUrl());
            }
        }

        private final void userInLeadBoard(InLeadBoardPresentationModel inLeadBoardPresentationModel) {
            this.binding.amount.setText(inLeadBoardPresentationModel.getPoints());
            this.binding.currentPlace.setText(inLeadBoardPresentationModel.getPlace());
            this.binding.allUsers.setText(inLeadBoardPresentationModel.getAllUsers());
            this.binding.giftAmount.setText(inLeadBoardPresentationModel.getGift());
            isUserInLeadBoardVisibility(true);
        }

        private final void userNotInLeadBoard(InLeadBoardPresentationModel inLeadBoardPresentationModel) {
            this.binding.personNotInLeaderboardText.setText(inLeadBoardPresentationModel.getNotInLeadBoardText());
            isUserInLeadBoardVisibility(false);
        }

        private final void isUserInLeadBoardVisibility(boolean z) {
            TextView personNotInLeaderboardText = this.binding.personNotInLeaderboardText;
            Intrinsics.checkNotNullExpressionValue(personNotInLeaderboardText, "personNotInLeaderboardText");
            personNotInLeaderboardText.setVisibility(z ^ true ? 0 : 8);
            Group personInLeaderboardGroup = this.binding.personInLeaderboardGroup;
            Intrinsics.checkNotNullExpressionValue(personInLeaderboardGroup, "personInLeaderboardGroup");
            personInLeaderboardGroup.setVisibility(z ? 0 : 8);
        }
    }
}
