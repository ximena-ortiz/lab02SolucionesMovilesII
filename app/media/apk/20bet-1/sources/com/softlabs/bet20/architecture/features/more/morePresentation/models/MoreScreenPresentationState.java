package com.softlabs.bet20.architecture.features.more.morePresentation.models;

import com.softlabs.bet20.architecture.features.more.morePresentation.adapter.model.ViewPagerPresentationModel;
import com.softlabs.network.model.response.bettorTournaments.ActiveTournamentsResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MoreScreenPresentationState.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "", "()V", "ActiveTournamentSuccess", "BannerSuccess", "Error", "Loading", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$ActiveTournamentSuccess;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$BannerSuccess;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$Error;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$Loading;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class MoreScreenPresentationState {
    public static final int $stable = 0;

    public /* synthetic */ MoreScreenPresentationState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MoreScreenPresentationState() {
    }

    /* compiled from: MoreScreenPresentationState.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$BannerSuccess;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "viewPagerPresentationModelList", "", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/adapter/model/ViewPagerPresentationModel;", "(Ljava/util/List;)V", "getViewPagerPresentationModelList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BannerSuccess extends MoreScreenPresentationState {
        public static final int $stable = 8;
        private final List<ViewPagerPresentationModel> viewPagerPresentationModelList;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BannerSuccess copy$default(BannerSuccess bannerSuccess, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bannerSuccess.viewPagerPresentationModelList;
            }
            return bannerSuccess.copy(list);
        }

        public final List<ViewPagerPresentationModel> component1() {
            return this.viewPagerPresentationModelList;
        }

        public final BannerSuccess copy(List<? extends ViewPagerPresentationModel> viewPagerPresentationModelList) {
            Intrinsics.checkNotNullParameter(viewPagerPresentationModelList, "viewPagerPresentationModelList");
            return new BannerSuccess(viewPagerPresentationModelList);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof BannerSuccess) && Intrinsics.areEqual(this.viewPagerPresentationModelList, ((BannerSuccess) obj).viewPagerPresentationModelList);
        }

        public int hashCode() {
            return this.viewPagerPresentationModelList.hashCode();
        }

        public String toString() {
            List<ViewPagerPresentationModel> list = this.viewPagerPresentationModelList;
            return "BannerSuccess(viewPagerPresentationModelList=" + list + ")";
        }

        public final List<ViewPagerPresentationModel> getViewPagerPresentationModelList() {
            return this.viewPagerPresentationModelList;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public BannerSuccess(List<? extends ViewPagerPresentationModel> viewPagerPresentationModelList) {
            super(null);
            Intrinsics.checkNotNullParameter(viewPagerPresentationModelList, "viewPagerPresentationModelList");
            this.viewPagerPresentationModelList = viewPagerPresentationModelList;
        }
    }

    /* compiled from: MoreScreenPresentationState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$ActiveTournamentSuccess;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "activeTournamentData", "Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "(Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;)V", "getActiveTournamentData", "()Lcom/softlabs/network/model/response/bettorTournaments/ActiveTournamentsResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ActiveTournamentSuccess extends MoreScreenPresentationState {
        public static final int $stable = 8;
        private final ActiveTournamentsResponse activeTournamentData;

        public static /* synthetic */ ActiveTournamentSuccess copy$default(ActiveTournamentSuccess activeTournamentSuccess, ActiveTournamentsResponse activeTournamentsResponse, int i, Object obj) {
            if ((i & 1) != 0) {
                activeTournamentsResponse = activeTournamentSuccess.activeTournamentData;
            }
            return activeTournamentSuccess.copy(activeTournamentsResponse);
        }

        public final ActiveTournamentsResponse component1() {
            return this.activeTournamentData;
        }

        public final ActiveTournamentSuccess copy(ActiveTournamentsResponse activeTournamentData) {
            Intrinsics.checkNotNullParameter(activeTournamentData, "activeTournamentData");
            return new ActiveTournamentSuccess(activeTournamentData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ActiveTournamentSuccess) && Intrinsics.areEqual(this.activeTournamentData, ((ActiveTournamentSuccess) obj).activeTournamentData);
        }

        public int hashCode() {
            return this.activeTournamentData.hashCode();
        }

        public String toString() {
            ActiveTournamentsResponse activeTournamentsResponse = this.activeTournamentData;
            return "ActiveTournamentSuccess(activeTournamentData=" + activeTournamentsResponse + ")";
        }

        public final ActiveTournamentsResponse getActiveTournamentData() {
            return this.activeTournamentData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActiveTournamentSuccess(ActiveTournamentsResponse activeTournamentData) {
            super(null);
            Intrinsics.checkNotNullParameter(activeTournamentData, "activeTournamentData");
            this.activeTournamentData = activeTournamentData;
        }
    }

    /* compiled from: MoreScreenPresentationState.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$Error;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "errorMessage", "", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Error extends MoreScreenPresentationState {
        public static final int $stable = 0;
        private final String errorMessage;

        public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = error.errorMessage;
            }
            return error.copy(str);
        }

        public final String component1() {
            return this.errorMessage;
        }

        public final Error copy(String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new Error(errorMessage);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Error) && Intrinsics.areEqual(this.errorMessage, ((Error) obj).errorMessage);
        }

        public int hashCode() {
            return this.errorMessage.hashCode();
        }

        public String toString() {
            String str = this.errorMessage;
            return "Error(errorMessage=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String errorMessage) {
            super(null);
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            this.errorMessage = errorMessage;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }
    }

    /* compiled from: MoreScreenPresentationState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState$Loading;", "Lcom/softlabs/bet20/architecture/features/more/morePresentation/models/MoreScreenPresentationState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Loading extends MoreScreenPresentationState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }
}
