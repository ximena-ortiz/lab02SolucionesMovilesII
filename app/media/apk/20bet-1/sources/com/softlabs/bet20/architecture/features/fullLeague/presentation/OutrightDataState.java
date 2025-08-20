package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState;", "", "()V", "EmptyMarkets", "NoDataFound", "Success", "TotalError", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$EmptyMarkets;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$NoDataFound;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$Success;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$TotalError;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public abstract class OutrightDataState {
    public static final int $stable = 0;

    public /* synthetic */ OutrightDataState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OutrightDataState() {
    }

    /* compiled from: FullLeaguePresentationModel.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$Success;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState;", "markets", "", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightMarketPresentationModel;", "leagueStaticData", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;)V", "getLeagueStaticData", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "getMarkets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Success extends OutrightDataState {
        public static final int $stable = 8;
        private final LeagueStaticData leagueStaticData;
        private final List<OutrightMarketPresentationModel> markets;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, LeagueStaticData leagueStaticData, int i, Object obj) {
            if ((i & 1) != 0) {
                list = success.markets;
            }
            if ((i & 2) != 0) {
                leagueStaticData = success.leagueStaticData;
            }
            return success.copy(list, leagueStaticData);
        }

        public final List<OutrightMarketPresentationModel> component1() {
            return this.markets;
        }

        public final LeagueStaticData component2() {
            return this.leagueStaticData;
        }

        public final Success copy(List<OutrightMarketPresentationModel> markets, LeagueStaticData leagueStaticData) {
            Intrinsics.checkNotNullParameter(markets, "markets");
            Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
            return new Success(markets, leagueStaticData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Success) {
                Success success = (Success) obj;
                return Intrinsics.areEqual(this.markets, success.markets) && Intrinsics.areEqual(this.leagueStaticData, success.leagueStaticData);
            }
            return false;
        }

        public int hashCode() {
            return (this.markets.hashCode() * 31) + this.leagueStaticData.hashCode();
        }

        public String toString() {
            List<OutrightMarketPresentationModel> list = this.markets;
            LeagueStaticData leagueStaticData = this.leagueStaticData;
            return "Success(markets=" + list + ", leagueStaticData=" + leagueStaticData + ")";
        }

        public final List<OutrightMarketPresentationModel> getMarkets() {
            return this.markets;
        }

        public final LeagueStaticData getLeagueStaticData() {
            return this.leagueStaticData;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<OutrightMarketPresentationModel> markets, LeagueStaticData leagueStaticData) {
            super(null);
            Intrinsics.checkNotNullParameter(markets, "markets");
            Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
            this.markets = markets;
            this.leagueStaticData = leagueStaticData;
        }
    }

    /* compiled from: FullLeaguePresentationModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$EmptyMarkets;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState;", "leagueStaticData", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "(Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;)V", "getLeagueStaticData", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class EmptyMarkets extends OutrightDataState {
        public static final int $stable = 0;
        private final LeagueStaticData leagueStaticData;

        public static /* synthetic */ EmptyMarkets copy$default(EmptyMarkets emptyMarkets, LeagueStaticData leagueStaticData, int i, Object obj) {
            if ((i & 1) != 0) {
                leagueStaticData = emptyMarkets.leagueStaticData;
            }
            return emptyMarkets.copy(leagueStaticData);
        }

        public final LeagueStaticData component1() {
            return this.leagueStaticData;
        }

        public final EmptyMarkets copy(LeagueStaticData leagueStaticData) {
            Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
            return new EmptyMarkets(leagueStaticData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EmptyMarkets) && Intrinsics.areEqual(this.leagueStaticData, ((EmptyMarkets) obj).leagueStaticData);
        }

        public int hashCode() {
            return this.leagueStaticData.hashCode();
        }

        public String toString() {
            LeagueStaticData leagueStaticData = this.leagueStaticData;
            return "EmptyMarkets(leagueStaticData=" + leagueStaticData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyMarkets(LeagueStaticData leagueStaticData) {
            super(null);
            Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
            this.leagueStaticData = leagueStaticData;
        }

        public final LeagueStaticData getLeagueStaticData() {
            return this.leagueStaticData;
        }
    }

    /* compiled from: FullLeaguePresentationModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$NoDataFound;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState;", "()V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class NoDataFound extends OutrightDataState {
        public static final int $stable = 0;
        public static final NoDataFound INSTANCE = new NoDataFound();

        private NoDataFound() {
            super(null);
        }
    }

    /* compiled from: FullLeaguePresentationModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState$TotalError;", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightDataState;", "errorText", "", "(Ljava/lang/String;)V", "getErrorText", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class TotalError extends OutrightDataState {
        public static final int $stable = 0;
        private final String errorText;

        public static /* synthetic */ TotalError copy$default(TotalError totalError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = totalError.errorText;
            }
            return totalError.copy(str);
        }

        public final String component1() {
            return this.errorText;
        }

        public final TotalError copy(String errorText) {
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            return new TotalError(errorText);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TotalError) && Intrinsics.areEqual(this.errorText, ((TotalError) obj).errorText);
        }

        public int hashCode() {
            return this.errorText.hashCode();
        }

        public String toString() {
            String str = this.errorText;
            return "TotalError(errorText=" + str + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TotalError(String errorText) {
            super(null);
            Intrinsics.checkNotNullParameter(errorText, "errorText");
            this.errorText = errorText;
        }

        public final String getErrorText() {
            return this.errorText;
        }
    }
}
