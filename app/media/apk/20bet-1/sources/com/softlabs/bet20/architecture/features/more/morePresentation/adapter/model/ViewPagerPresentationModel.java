package com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model;

import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.InLeadBoardPresentationModel;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.OverViewData;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.WinTournamentPresentationModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewPagerPresentationModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "", "()V", "BettersTournamentsPresentationModel", "VipCasinoWidget", "VipSportWidget", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$BettersTournamentsPresentationModel;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$VipCasinoWidget;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$VipSportWidget;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class ViewPagerPresentationModel {
    public static final int $stable = 0;

    public /* synthetic */ ViewPagerPresentationModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ViewPagerPresentationModel() {
    }

    /* compiled from: ViewPagerPresentationModel.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\""}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$BettersTournamentsPresentationModel;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "Ljava/io/Serializable;", "overViewData", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/OverViewData;", "tournament", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "inLeadBoardPresentationModel", "", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/InLeadBoardPresentationModel;", "winModel", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/WinTournamentPresentationModel;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/OverViewData;Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;Ljava/util/List;Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/WinTournamentPresentationModel;)V", "getInLeadBoardPresentationModel", "()Ljava/util/List;", "getOverViewData", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/OverViewData;", "getTournament", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "getWinModel", "()Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/WinTournamentPresentationModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BettersTournamentsPresentationModel extends ViewPagerPresentationModel implements Serializable {
        public static final int $stable = 8;
        private final List<InLeadBoardPresentationModel> inLeadBoardPresentationModel;
        private final OverViewData overViewData;
        private final TournamentPresentationModel tournament;
        private final WinTournamentPresentationModel winModel;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BettersTournamentsPresentationModel copy$default(BettersTournamentsPresentationModel bettersTournamentsPresentationModel, OverViewData overViewData, TournamentPresentationModel tournamentPresentationModel, List list, WinTournamentPresentationModel winTournamentPresentationModel, int i, Object obj) {
            if ((i & 1) != 0) {
                overViewData = bettersTournamentsPresentationModel.overViewData;
            }
            if ((i & 2) != 0) {
                tournamentPresentationModel = bettersTournamentsPresentationModel.tournament;
            }
            if ((i & 4) != 0) {
                list = bettersTournamentsPresentationModel.inLeadBoardPresentationModel;
            }
            if ((i & 8) != 0) {
                winTournamentPresentationModel = bettersTournamentsPresentationModel.winModel;
            }
            return bettersTournamentsPresentationModel.copy(overViewData, tournamentPresentationModel, list, winTournamentPresentationModel);
        }

        public final OverViewData component1() {
            return this.overViewData;
        }

        public final TournamentPresentationModel component2() {
            return this.tournament;
        }

        public final List<InLeadBoardPresentationModel> component3() {
            return this.inLeadBoardPresentationModel;
        }

        public final WinTournamentPresentationModel component4() {
            return this.winModel;
        }

        public final BettersTournamentsPresentationModel copy(OverViewData overViewData, TournamentPresentationModel tournamentPresentationModel, List<InLeadBoardPresentationModel> list, WinTournamentPresentationModel winTournamentPresentationModel) {
            Intrinsics.checkNotNullParameter(overViewData, "overViewData");
            return new BettersTournamentsPresentationModel(overViewData, tournamentPresentationModel, list, winTournamentPresentationModel);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof BettersTournamentsPresentationModel) {
                BettersTournamentsPresentationModel bettersTournamentsPresentationModel = (BettersTournamentsPresentationModel) obj;
                return Intrinsics.areEqual(this.overViewData, bettersTournamentsPresentationModel.overViewData) && Intrinsics.areEqual(this.tournament, bettersTournamentsPresentationModel.tournament) && Intrinsics.areEqual(this.inLeadBoardPresentationModel, bettersTournamentsPresentationModel.inLeadBoardPresentationModel) && Intrinsics.areEqual(this.winModel, bettersTournamentsPresentationModel.winModel);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.overViewData.hashCode() * 31;
            TournamentPresentationModel tournamentPresentationModel = this.tournament;
            int hashCode2 = (hashCode + (tournamentPresentationModel == null ? 0 : tournamentPresentationModel.hashCode())) * 31;
            List<InLeadBoardPresentationModel> list = this.inLeadBoardPresentationModel;
            int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            WinTournamentPresentationModel winTournamentPresentationModel = this.winModel;
            return hashCode3 + (winTournamentPresentationModel != null ? winTournamentPresentationModel.hashCode() : 0);
        }

        public String toString() {
            OverViewData overViewData = this.overViewData;
            TournamentPresentationModel tournamentPresentationModel = this.tournament;
            List<InLeadBoardPresentationModel> list = this.inLeadBoardPresentationModel;
            WinTournamentPresentationModel winTournamentPresentationModel = this.winModel;
            return "BettersTournamentsPresentationModel(overViewData=" + overViewData + ", tournament=" + tournamentPresentationModel + ", inLeadBoardPresentationModel=" + list + ", winModel=" + winTournamentPresentationModel + ")";
        }

        public final OverViewData getOverViewData() {
            return this.overViewData;
        }

        public final TournamentPresentationModel getTournament() {
            return this.tournament;
        }

        public final List<InLeadBoardPresentationModel> getInLeadBoardPresentationModel() {
            return this.inLeadBoardPresentationModel;
        }

        public final WinTournamentPresentationModel getWinModel() {
            return this.winModel;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BettersTournamentsPresentationModel(OverViewData overViewData, TournamentPresentationModel tournamentPresentationModel, List<InLeadBoardPresentationModel> list, WinTournamentPresentationModel winTournamentPresentationModel) {
            super(null);
            Intrinsics.checkNotNullParameter(overViewData, "overViewData");
            this.overViewData = overViewData;
            this.tournament = tournamentPresentationModel;
            this.inLeadBoardPresentationModel = list;
            this.winModel = winTournamentPresentationModel;
        }
    }

    /* compiled from: ViewPagerPresentationModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$VipSportWidget;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class VipSportWidget extends ViewPagerPresentationModel {
        public static final int $stable = 0;
        public static final VipSportWidget INSTANCE = new VipSportWidget();

        private VipSportWidget() {
            super(null);
        }
    }

    /* compiled from: ViewPagerPresentationModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel$VipCasinoWidget;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class VipCasinoWidget extends ViewPagerPresentationModel {
        public static final int $stable = 0;
        public static final VipCasinoWidget INSTANCE = new VipCasinoWidget();

        private VipCasinoWidget() {
            super(null);
        }
    }
}
