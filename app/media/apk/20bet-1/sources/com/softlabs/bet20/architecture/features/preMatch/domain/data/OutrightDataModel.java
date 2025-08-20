package com.softlabs.bet20.architecture.features.preMatch.domain.data;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OutrightsDataModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J?\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightDataModel;", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightSportDataModel;", "leagues", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightLeagueDataModel;", "sportCategories", "Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightSportCategoriesDataModel;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getLeagues", "()Ljava/util/List;", "getSportCategories", "getSports", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightDataModel {
    public static final int $stable = 8;
    private final List<OutrightLeagueDataModel> leagues;
    private final List<OutrightSportCategoriesDataModel> sportCategories;
    private final List<OutrightSportDataModel> sports;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OutrightDataModel copy$default(OutrightDataModel outrightDataModel, List list, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = outrightDataModel.sports;
        }
        if ((i & 2) != 0) {
            list2 = outrightDataModel.leagues;
        }
        if ((i & 4) != 0) {
            list3 = outrightDataModel.sportCategories;
        }
        return outrightDataModel.copy(list, list2, list3);
    }

    public final List<OutrightSportDataModel> component1() {
        return this.sports;
    }

    public final List<OutrightLeagueDataModel> component2() {
        return this.leagues;
    }

    public final List<OutrightSportCategoriesDataModel> component3() {
        return this.sportCategories;
    }

    public final OutrightDataModel copy(List<OutrightSportDataModel> list, List<OutrightLeagueDataModel> list2, List<OutrightSportCategoriesDataModel> list3) {
        return new OutrightDataModel(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightDataModel) {
            OutrightDataModel outrightDataModel = (OutrightDataModel) obj;
            return Intrinsics.areEqual(this.sports, outrightDataModel.sports) && Intrinsics.areEqual(this.leagues, outrightDataModel.leagues) && Intrinsics.areEqual(this.sportCategories, outrightDataModel.sportCategories);
        }
        return false;
    }

    public int hashCode() {
        List<OutrightSportDataModel> list = this.sports;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<OutrightLeagueDataModel> list2 = this.leagues;
        int hashCode2 = (hashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<OutrightSportCategoriesDataModel> list3 = this.sportCategories;
        return hashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        List<OutrightSportDataModel> list = this.sports;
        List<OutrightLeagueDataModel> list2 = this.leagues;
        List<OutrightSportCategoriesDataModel> list3 = this.sportCategories;
        return "OutrightDataModel(sports=" + list + ", leagues=" + list2 + ", sportCategories=" + list3 + ")";
    }

    public OutrightDataModel(List<OutrightSportDataModel> list, List<OutrightLeagueDataModel> list2, List<OutrightSportCategoriesDataModel> list3) {
        this.sports = list;
        this.leagues = list2;
        this.sportCategories = list3;
    }

    public final List<OutrightSportDataModel> getSports() {
        return this.sports;
    }

    public final List<OutrightLeagueDataModel> getLeagues() {
        return this.leagues;
    }

    public final List<OutrightSportCategoriesDataModel> getSportCategories() {
        return this.sportCategories;
    }
}
