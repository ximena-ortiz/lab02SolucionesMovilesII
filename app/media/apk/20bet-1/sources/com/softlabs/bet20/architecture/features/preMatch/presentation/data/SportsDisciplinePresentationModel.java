package com.softlabs.bet20.architecture.features.preMatch.presentation.data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeague;
import com.softlabs.bet20.architecture.features.preMatch.data.models.SportsDiscipline;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportsDisciplinePresentationModel.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\nJ\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u0015\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003JE\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/SportsDisciplinePresentationModel;", "", "sportsDisciplineList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDiscipline;", "expandClick", "Lkotlin/Function1;", "", "innerClick", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getExpandClick", "()Lkotlin/jvm/functions/Function1;", "getInnerClick", "getSportsDisciplineList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportsDisciplinePresentationModel {
    public static final int $stable = 8;
    private final Function1<SportsDiscipline, Unit> expandClick;
    private final Function1<SportLeague, Unit> innerClick;
    private final List<SportsDiscipline> sportsDisciplineList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportsDisciplinePresentationModel copy$default(SportsDisciplinePresentationModel sportsDisciplinePresentationModel, List list, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sportsDisciplinePresentationModel.sportsDisciplineList;
        }
        if ((i & 2) != 0) {
            function1 = sportsDisciplinePresentationModel.expandClick;
        }
        if ((i & 4) != 0) {
            function12 = sportsDisciplinePresentationModel.innerClick;
        }
        return sportsDisciplinePresentationModel.copy(list, function1, function12);
    }

    public final List<SportsDiscipline> component1() {
        return this.sportsDisciplineList;
    }

    public final Function1<SportsDiscipline, Unit> component2() {
        return this.expandClick;
    }

    public final Function1<SportLeague, Unit> component3() {
        return this.innerClick;
    }

    public final SportsDisciplinePresentationModel copy(List<SportsDiscipline> sportsDisciplineList, Function1<? super SportsDiscipline, Unit> expandClick, Function1<? super SportLeague, Unit> innerClick) {
        Intrinsics.checkNotNullParameter(sportsDisciplineList, "sportsDisciplineList");
        Intrinsics.checkNotNullParameter(expandClick, "expandClick");
        Intrinsics.checkNotNullParameter(innerClick, "innerClick");
        return new SportsDisciplinePresentationModel(sportsDisciplineList, expandClick, innerClick);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportsDisciplinePresentationModel) {
            SportsDisciplinePresentationModel sportsDisciplinePresentationModel = (SportsDisciplinePresentationModel) obj;
            return Intrinsics.areEqual(this.sportsDisciplineList, sportsDisciplinePresentationModel.sportsDisciplineList) && Intrinsics.areEqual(this.expandClick, sportsDisciplinePresentationModel.expandClick) && Intrinsics.areEqual(this.innerClick, sportsDisciplinePresentationModel.innerClick);
        }
        return false;
    }

    public int hashCode() {
        return (((this.sportsDisciplineList.hashCode() * 31) + this.expandClick.hashCode()) * 31) + this.innerClick.hashCode();
    }

    public String toString() {
        List<SportsDiscipline> list = this.sportsDisciplineList;
        Function1<SportsDiscipline, Unit> function1 = this.expandClick;
        Function1<SportLeague, Unit> function12 = this.innerClick;
        return "SportsDisciplinePresentationModel(sportsDisciplineList=" + list + ", expandClick=" + function1 + ", innerClick=" + function12 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SportsDisciplinePresentationModel(List<SportsDiscipline> sportsDisciplineList, Function1<? super SportsDiscipline, Unit> expandClick, Function1<? super SportLeague, Unit> innerClick) {
        Intrinsics.checkNotNullParameter(sportsDisciplineList, "sportsDisciplineList");
        Intrinsics.checkNotNullParameter(expandClick, "expandClick");
        Intrinsics.checkNotNullParameter(innerClick, "innerClick");
        this.sportsDisciplineList = sportsDisciplineList;
        this.expandClick = expandClick;
        this.innerClick = innerClick;
    }

    public final List<SportsDiscipline> getSportsDisciplineList() {
        return this.sportsDisciplineList;
    }

    public final Function1<SportsDiscipline, Unit> getExpandClick() {
        return this.expandClick;
    }

    public final Function1<SportLeague, Unit> getInnerClick() {
        return this.innerClick;
    }
}
