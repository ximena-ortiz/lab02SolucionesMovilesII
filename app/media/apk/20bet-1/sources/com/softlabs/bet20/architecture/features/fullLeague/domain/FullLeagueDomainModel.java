package com.softlabs.bet20.architecture.features.fullLeague.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDomainModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/FullLeagueDomainModel;", "", "leagueStaticData", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/LeagueStaticDataDomainModel;", "markets", "", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightMarketDomainModel;", "marketsOrders", "", "(Lcom/softlabs/bet20/architecture/features/fullLeague/domain/LeagueStaticDataDomainModel;Ljava/util/List;Ljava/util/List;)V", "getLeagueStaticData", "()Lcom/softlabs/bet20/architecture/features/fullLeague/domain/LeagueStaticDataDomainModel;", "getMarkets", "()Ljava/util/List;", "getMarketsOrders", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullLeagueDomainModel {
    public static final int $stable = 8;
    private final LeagueStaticDataDomainModel leagueStaticData;
    private final List<OutrightMarketDomainModel> markets;
    private final List<Long> marketsOrders;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FullLeagueDomainModel copy$default(FullLeagueDomainModel fullLeagueDomainModel, LeagueStaticDataDomainModel leagueStaticDataDomainModel, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            leagueStaticDataDomainModel = fullLeagueDomainModel.leagueStaticData;
        }
        if ((i & 2) != 0) {
            list = fullLeagueDomainModel.markets;
        }
        if ((i & 4) != 0) {
            list2 = fullLeagueDomainModel.marketsOrders;
        }
        return fullLeagueDomainModel.copy(leagueStaticDataDomainModel, list, list2);
    }

    public final LeagueStaticDataDomainModel component1() {
        return this.leagueStaticData;
    }

    public final List<OutrightMarketDomainModel> component2() {
        return this.markets;
    }

    public final List<Long> component3() {
        return this.marketsOrders;
    }

    public final FullLeagueDomainModel copy(LeagueStaticDataDomainModel leagueStaticData, List<OutrightMarketDomainModel> list, List<Long> marketsOrders) {
        Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
        Intrinsics.checkNotNullParameter(marketsOrders, "marketsOrders");
        return new FullLeagueDomainModel(leagueStaticData, list, marketsOrders);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullLeagueDomainModel) {
            FullLeagueDomainModel fullLeagueDomainModel = (FullLeagueDomainModel) obj;
            return Intrinsics.areEqual(this.leagueStaticData, fullLeagueDomainModel.leagueStaticData) && Intrinsics.areEqual(this.markets, fullLeagueDomainModel.markets) && Intrinsics.areEqual(this.marketsOrders, fullLeagueDomainModel.marketsOrders);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.leagueStaticData.hashCode() * 31;
        List<OutrightMarketDomainModel> list = this.markets;
        return ((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.marketsOrders.hashCode();
    }

    public String toString() {
        LeagueStaticDataDomainModel leagueStaticDataDomainModel = this.leagueStaticData;
        List<OutrightMarketDomainModel> list = this.markets;
        List<Long> list2 = this.marketsOrders;
        return "FullLeagueDomainModel(leagueStaticData=" + leagueStaticDataDomainModel + ", markets=" + list + ", marketsOrders=" + list2 + ")";
    }

    public FullLeagueDomainModel(LeagueStaticDataDomainModel leagueStaticData, List<OutrightMarketDomainModel> list, List<Long> marketsOrders) {
        Intrinsics.checkNotNullParameter(leagueStaticData, "leagueStaticData");
        Intrinsics.checkNotNullParameter(marketsOrders, "marketsOrders");
        this.leagueStaticData = leagueStaticData;
        this.markets = list;
        this.marketsOrders = marketsOrders;
    }

    public final LeagueStaticDataDomainModel getLeagueStaticData() {
        return this.leagueStaticData;
    }

    public final List<OutrightMarketDomainModel> getMarkets() {
        return this.markets;
    }

    public final List<Long> getMarketsOrders() {
        return this.marketsOrders;
    }
}
