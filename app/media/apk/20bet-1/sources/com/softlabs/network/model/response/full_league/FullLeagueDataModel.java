package com.softlabs.network.model.response.full_league;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDataModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/network/model/response/full_league/FullLeagueDataModel;", "", FirebaseAnalytics.Param.ITEMS, "", "Lcom/softlabs/network/model/response/full_league/OutrightItem;", "relations", "Lcom/softlabs/network/model/response/full_league/OutrightRelations;", "(Ljava/util/List;Lcom/softlabs/network/model/response/full_league/OutrightRelations;)V", "getItems", "()Ljava/util/List;", "getRelations", "()Lcom/softlabs/network/model/response/full_league/OutrightRelations;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FullLeagueDataModel {
    private final List<OutrightItem> items;
    private final OutrightRelations relations;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FullLeagueDataModel copy$default(FullLeagueDataModel fullLeagueDataModel, List list, OutrightRelations outrightRelations, int i, Object obj) {
        if ((i & 1) != 0) {
            list = fullLeagueDataModel.items;
        }
        if ((i & 2) != 0) {
            outrightRelations = fullLeagueDataModel.relations;
        }
        return fullLeagueDataModel.copy(list, outrightRelations);
    }

    public final List<OutrightItem> component1() {
        return this.items;
    }

    public final OutrightRelations component2() {
        return this.relations;
    }

    public final FullLeagueDataModel copy(List<OutrightItem> list, OutrightRelations outrightRelations) {
        return new FullLeagueDataModel(list, outrightRelations);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullLeagueDataModel) {
            FullLeagueDataModel fullLeagueDataModel = (FullLeagueDataModel) obj;
            return Intrinsics.areEqual(this.items, fullLeagueDataModel.items) && Intrinsics.areEqual(this.relations, fullLeagueDataModel.relations);
        }
        return false;
    }

    public int hashCode() {
        List<OutrightItem> list = this.items;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        OutrightRelations outrightRelations = this.relations;
        return hashCode + (outrightRelations != null ? outrightRelations.hashCode() : 0);
    }

    public String toString() {
        List<OutrightItem> list = this.items;
        OutrightRelations outrightRelations = this.relations;
        return "FullLeagueDataModel(items=" + list + ", relations=" + outrightRelations + ")";
    }

    public FullLeagueDataModel(List<OutrightItem> list, OutrightRelations outrightRelations) {
        this.items = list;
        this.relations = outrightRelations;
    }

    public final List<OutrightItem> getItems() {
        return this.items;
    }

    public final OutrightRelations getRelations() {
        return this.relations;
    }
}
