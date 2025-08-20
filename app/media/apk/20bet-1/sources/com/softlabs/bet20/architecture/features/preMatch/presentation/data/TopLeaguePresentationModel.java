package com.softlabs.bet20.architecture.features.preMatch.presentation.data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeague;
import com.softlabs.bet20.architecture.features.preMatch.presentation.view_models.SportExListViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TopLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\nHÆ\u0003J=\u0010\u0015\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/TopLeaguePresentationModel;", "", "topLeagueList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "topLeagueClick", "Lkotlin/Function1;", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/view_models/SportExListViewModel$Navigation$NavToEventsFragmentFromTopLeague;", "", "screenState", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;)V", "getScreenState", "()Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "getTopLeagueClick", "()Lkotlin/jvm/functions/Function1;", "getTopLeagueList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TopLeaguePresentationModel {
    public static final int $stable = 8;
    private final ScreenState screenState;
    private final Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> topLeagueClick;
    private final List<SportLeague> topLeagueList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TopLeaguePresentationModel copy$default(TopLeaguePresentationModel topLeaguePresentationModel, List list, Function1 function1, ScreenState screenState, int i, Object obj) {
        if ((i & 1) != 0) {
            list = topLeaguePresentationModel.topLeagueList;
        }
        if ((i & 2) != 0) {
            function1 = topLeaguePresentationModel.topLeagueClick;
        }
        if ((i & 4) != 0) {
            screenState = topLeaguePresentationModel.screenState;
        }
        return topLeaguePresentationModel.copy(list, function1, screenState);
    }

    public final List<SportLeague> component1() {
        return this.topLeagueList;
    }

    public final Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> component2() {
        return this.topLeagueClick;
    }

    public final ScreenState component3() {
        return this.screenState;
    }

    public final TopLeaguePresentationModel copy(List<SportLeague> list, Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1, ScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        return new TopLeaguePresentationModel(list, function1, screenState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopLeaguePresentationModel) {
            TopLeaguePresentationModel topLeaguePresentationModel = (TopLeaguePresentationModel) obj;
            return Intrinsics.areEqual(this.topLeagueList, topLeaguePresentationModel.topLeagueList) && Intrinsics.areEqual(this.topLeagueClick, topLeaguePresentationModel.topLeagueClick) && this.screenState == topLeaguePresentationModel.screenState;
        }
        return false;
    }

    public int hashCode() {
        List<SportLeague> list = this.topLeagueList;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1 = this.topLeagueClick;
        return ((hashCode + (function1 != null ? function1.hashCode() : 0)) * 31) + this.screenState.hashCode();
    }

    public String toString() {
        List<SportLeague> list = this.topLeagueList;
        Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1 = this.topLeagueClick;
        ScreenState screenState = this.screenState;
        return "TopLeaguePresentationModel(topLeagueList=" + list + ", topLeagueClick=" + function1 + ", screenState=" + screenState + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TopLeaguePresentationModel(List<SportLeague> list, Function1<? super SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> function1, ScreenState screenState) {
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.topLeagueList = list;
        this.topLeagueClick = function1;
        this.screenState = screenState;
    }

    public /* synthetic */ TopLeaguePresentationModel(List list, Function1 function1, ScreenState screenState, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : function1, screenState);
    }

    public final List<SportLeague> getTopLeagueList() {
        return this.topLeagueList;
    }

    public final Function1<SportExListViewModel.Navigation.NavToEventsFragmentFromTopLeague, Unit> getTopLeagueClick() {
        return this.topLeagueClick;
    }

    public final ScreenState getScreenState() {
        return this.screenState;
    }
}
