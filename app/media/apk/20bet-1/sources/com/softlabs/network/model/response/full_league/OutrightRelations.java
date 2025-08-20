package com.softlabs.network.model.response.full_league;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import com.softlabs.core.data.models.SportBackground;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDataModel.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÏ\u0001\u0012.\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007\u0012j\u0010\b\u001af\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003\u0018\u00010\u0003jB\u0012\u0004\u0012\u00020\u0004\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b`\u0007\u0018\u0001`\u0007\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0002\u0010\u0012J1\u0010\u001a\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u0007HÆ\u0003Jm\u0010\u001b\u001af\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003\u0018\u00010\u0003jB\u0012\u0004\u0012\u00020\u0004\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b`\u0007\u0018\u0001`\u0007HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005HÆ\u0003JÝ\u0001\u0010\u001f\u001a\u00020\u000020\b\u0002\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00072l\b\u0002\u0010\b\u001af\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003\u0018\u00010\u0003jB\u0012\u0004\u0012\u00020\u0004\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b`\u0007\u0018\u0001`\u00072\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00052\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00052\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R>\u0010\u0002\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0003j\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005`\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016Ru\u0010\b\u001af\u0012\u0004\u0012\u00020\u0004\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003\u0018\u00010\u0003jB\u0012\u0004\u0012\u00020\u0004\u00126\u00124\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0003j\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b`\u0007\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u0006&"}, d2 = {"Lcom/softlabs/network/model/response/full_league/OutrightRelations;", "", FullLeagueRepositoryKt.RELATION_MARKET_ORDERS, "Ljava/util/HashMap;", "", "", "", "Lkotlin/collections/HashMap;", FullLeagueRepositoryKt.RELATION_ODDS, "Ljava/util/ArrayList;", "Lcom/softlabs/network/model/response/full_league/OutrightLeagueDataModel;", "Lkotlin/collections/ArrayList;", "variants", "Lcom/softlabs/network/model/response/full_league/Variant;", FullLeagueRepositoryKt.RELATION_SPORTS, "Lcom/softlabs/core/data/models/SportBackground;", "competitors", "Lcom/softlabs/network/model/response/full_league/OutrightCompetitor;", "(Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getCompetitors", "()Ljava/util/List;", "getMarketOrder", "()Ljava/util/HashMap;", "getOdds", "getSports", "getVariants", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightRelations {
    private final List<OutrightCompetitor> competitors;
    @SerializedName(FullLeagueRepositoryKt.RELATION_MARKET_ORDERS)
    private final HashMap<String, List<Long>> marketOrder;
    private final HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> odds;
    private final List<SportBackground> sports;
    private final List<Variant> variants;

    public static /* synthetic */ OutrightRelations copy$default(OutrightRelations outrightRelations, HashMap hashMap, HashMap hashMap2, List list, List list2, List list3, int i, Object obj) {
        HashMap<String, List<Long>> hashMap3 = hashMap;
        if ((i & 1) != 0) {
            hashMap3 = outrightRelations.marketOrder;
        }
        HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> hashMap4 = hashMap2;
        if ((i & 2) != 0) {
            hashMap4 = outrightRelations.odds;
        }
        HashMap hashMap5 = hashMap4;
        List<Variant> list4 = list;
        if ((i & 4) != 0) {
            list4 = outrightRelations.variants;
        }
        List list5 = list4;
        List<SportBackground> list6 = list2;
        if ((i & 8) != 0) {
            list6 = outrightRelations.sports;
        }
        List list7 = list6;
        List<OutrightCompetitor> list8 = list3;
        if ((i & 16) != 0) {
            list8 = outrightRelations.competitors;
        }
        return outrightRelations.copy(hashMap3, hashMap5, list5, list7, list8);
    }

    public final HashMap<String, List<Long>> component1() {
        return this.marketOrder;
    }

    public final HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> component2() {
        return this.odds;
    }

    public final List<Variant> component3() {
        return this.variants;
    }

    public final List<SportBackground> component4() {
        return this.sports;
    }

    public final List<OutrightCompetitor> component5() {
        return this.competitors;
    }

    public final OutrightRelations copy(HashMap<String, List<Long>> marketOrder, HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> hashMap, List<Variant> list, List<SportBackground> list2, List<OutrightCompetitor> competitors) {
        Intrinsics.checkNotNullParameter(marketOrder, "marketOrder");
        Intrinsics.checkNotNullParameter(competitors, "competitors");
        return new OutrightRelations(marketOrder, hashMap, list, list2, competitors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightRelations) {
            OutrightRelations outrightRelations = (OutrightRelations) obj;
            return Intrinsics.areEqual(this.marketOrder, outrightRelations.marketOrder) && Intrinsics.areEqual(this.odds, outrightRelations.odds) && Intrinsics.areEqual(this.variants, outrightRelations.variants) && Intrinsics.areEqual(this.sports, outrightRelations.sports) && Intrinsics.areEqual(this.competitors, outrightRelations.competitors);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.marketOrder.hashCode() * 31;
        HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> hashMap = this.odds;
        int hashCode2 = (hashCode + (hashMap == null ? 0 : hashMap.hashCode())) * 31;
        List<Variant> list = this.variants;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SportBackground> list2 = this.sports;
        return ((hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.competitors.hashCode();
    }

    public String toString() {
        HashMap<String, List<Long>> hashMap = this.marketOrder;
        HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> hashMap2 = this.odds;
        List<Variant> list = this.variants;
        List<SportBackground> list2 = this.sports;
        List<OutrightCompetitor> list3 = this.competitors;
        return "OutrightRelations(marketOrder=" + hashMap + ", odds=" + hashMap2 + ", variants=" + list + ", sports=" + list2 + ", competitors=" + list3 + ")";
    }

    public OutrightRelations(HashMap<String, List<Long>> marketOrder, HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> hashMap, List<Variant> list, List<SportBackground> list2, List<OutrightCompetitor> competitors) {
        Intrinsics.checkNotNullParameter(marketOrder, "marketOrder");
        Intrinsics.checkNotNullParameter(competitors, "competitors");
        this.marketOrder = marketOrder;
        this.odds = hashMap;
        this.variants = list;
        this.sports = list2;
        this.competitors = competitors;
    }

    public final HashMap<String, List<Long>> getMarketOrder() {
        return this.marketOrder;
    }

    public final HashMap<String, HashMap<String, ArrayList<OutrightLeagueDataModel>>> getOdds() {
        return this.odds;
    }

    public final List<Variant> getVariants() {
        return this.variants;
    }

    public final List<SportBackground> getSports() {
        return this.sports;
    }

    public final List<OutrightCompetitor> getCompetitors() {
        return this.competitors;
    }
}
