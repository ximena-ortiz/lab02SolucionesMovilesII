package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/FullLeaguePresentationModel;", "", "leagueStaticData", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "markets", "", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightMarketPresentationModel;", "(Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;Ljava/util/List;)V", "getLeagueStaticData", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LeagueStaticData;", "getMarkets", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullLeaguePresentationModel {
    public static final int $stable = 8;
    private final LeagueStaticData leagueStaticData;
    private final List<OutrightMarketPresentationModel> markets;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FullLeaguePresentationModel copy$default(FullLeaguePresentationModel fullLeaguePresentationModel, LeagueStaticData leagueStaticData, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            leagueStaticData = fullLeaguePresentationModel.leagueStaticData;
        }
        if ((i & 2) != 0) {
            list = fullLeaguePresentationModel.markets;
        }
        return fullLeaguePresentationModel.copy(leagueStaticData, list);
    }

    public final LeagueStaticData component1() {
        return this.leagueStaticData;
    }

    public final List<OutrightMarketPresentationModel> component2() {
        return this.markets;
    }

    public final FullLeaguePresentationModel copy(LeagueStaticData leagueStaticData, List<OutrightMarketPresentationModel> markets) {
        Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
        Intrinsics.checkNotNullParameter(markets, "markets");
        return new FullLeaguePresentationModel(leagueStaticData, markets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullLeaguePresentationModel) {
            FullLeaguePresentationModel fullLeaguePresentationModel = (FullLeaguePresentationModel) obj;
            return Intrinsics.areEqual(this.leagueStaticData, fullLeaguePresentationModel.leagueStaticData) && Intrinsics.areEqual(this.markets, fullLeaguePresentationModel.markets);
        }
        return false;
    }

    public int hashCode() {
        return (this.leagueStaticData.hashCode() * 31) + this.markets.hashCode();
    }

    public String toString() {
        LeagueStaticData leagueStaticData = this.leagueStaticData;
        List<OutrightMarketPresentationModel> list = this.markets;
        return "FullLeaguePresentationModel(leagueStaticData=" + leagueStaticData + ", markets=" + list + ")";
    }

    public FullLeaguePresentationModel(LeagueStaticData leagueStaticData, List<OutrightMarketPresentationModel> markets) {
        Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
        Intrinsics.checkNotNullParameter(markets, "markets");
        this.leagueStaticData = leagueStaticData;
        this.markets = markets;
    }

    public final LeagueStaticData getLeagueStaticData() {
        return this.leagueStaticData;
    }

    public final List<OutrightMarketPresentationModel> getMarkets() {
        return this.markets;
    }
}
