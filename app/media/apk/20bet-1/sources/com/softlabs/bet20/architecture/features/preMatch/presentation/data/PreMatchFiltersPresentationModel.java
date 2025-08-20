package com.softlabs.bet20.architecture.features.preMatch.presentation.data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilter;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterNameData;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchFilterType;
import com.softlabs.bet20.architecture.features.preMatch.data.models.filters.PreMatchMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchFiltersPresentationModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012(\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J+\u0010\u0016\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\rHÆ\u0003JO\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032*\b\u0002\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R3\u0010\u0005\u001a$\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/PreMatchFiltersPresentationModel;", "", "filters", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilter;", "clickFilterAction", "Lkotlin/Function4;", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "", "screenState", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "(Ljava/util/List;Lkotlin/jvm/functions/Function4;Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;)V", "getClickFilterAction", "()Lkotlin/jvm/functions/Function4;", "getFilters", "()Ljava/util/List;", "getScreenState", "()Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFiltersPresentationModel {
    public static final int $stable = 8;
    private final Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> clickFilterAction;
    private final List<PreMatchFilter> filters;
    private final ScreenState screenState;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreMatchFiltersPresentationModel copy$default(PreMatchFiltersPresentationModel preMatchFiltersPresentationModel, List list, Function4 function4, ScreenState screenState, int i, Object obj) {
        if ((i & 1) != 0) {
            list = preMatchFiltersPresentationModel.filters;
        }
        if ((i & 2) != 0) {
            function4 = preMatchFiltersPresentationModel.clickFilterAction;
        }
        if ((i & 4) != 0) {
            screenState = preMatchFiltersPresentationModel.screenState;
        }
        return preMatchFiltersPresentationModel.copy(list, function4, screenState);
    }

    public final List<PreMatchFilter> component1() {
        return this.filters;
    }

    public final Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> component2() {
        return this.clickFilterAction;
    }

    public final ScreenState component3() {
        return this.screenState;
    }

    public final PreMatchFiltersPresentationModel copy(List<PreMatchFilter> filters, Function4<? super Integer, ? super PreMatchMode, ? super PreMatchFilterType, ? super PreMatchFilterNameData, Unit> function4, ScreenState screenState) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new PreMatchFiltersPresentationModel(filters, function4, screenState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreMatchFiltersPresentationModel) {
            PreMatchFiltersPresentationModel preMatchFiltersPresentationModel = (PreMatchFiltersPresentationModel) obj;
            return Intrinsics.areEqual(this.filters, preMatchFiltersPresentationModel.filters) && Intrinsics.areEqual(this.clickFilterAction, preMatchFiltersPresentationModel.clickFilterAction) && this.screenState == preMatchFiltersPresentationModel.screenState;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.filters.hashCode() * 31;
        Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> function4 = this.clickFilterAction;
        return ((hashCode + (function4 == null ? 0 : function4.hashCode())) * 31) + this.screenState.hashCode();
    }

    public String toString() {
        List<PreMatchFilter> list = this.filters;
        Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> function4 = this.clickFilterAction;
        ScreenState screenState = this.screenState;
        return "PreMatchFiltersPresentationModel(filters=" + list + ", clickFilterAction=" + function4 + ", screenState=" + screenState + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreMatchFiltersPresentationModel(List<PreMatchFilter> filters, Function4<? super Integer, ? super PreMatchMode, ? super PreMatchFilterType, ? super PreMatchFilterNameData, Unit> function4, ScreenState screenState) {
        Intrinsics.checkNotNullParameter(filters, "filters");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.filters = filters;
        this.clickFilterAction = function4;
        this.screenState = screenState;
    }

    public final List<PreMatchFilter> getFilters() {
        return this.filters;
    }

    public final Function4<Integer, PreMatchMode, PreMatchFilterType, PreMatchFilterNameData, Unit> getClickFilterAction() {
        return this.clickFilterAction;
    }

    public final ScreenState getScreenState() {
        return this.screenState;
    }
}
