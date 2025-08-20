package com.softlabs.bet20.architecture.features.preMatch.domain.data;

import com.softlabs.bet20.architecture.features.preMatch.data.models.SportLeague;
import com.softlabs.bet20.architecture.features.preMatch.presentation.data.ScreenState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TopLeagueDomainModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/TopLeagueDomainModel;", "", "topLeagueList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "screenState", "Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;)V", "getScreenState", "()Lcom/softlabs/bet20/architecture/features/preMatch/presentation/data/ScreenState;", "getTopLeagueList", "()Ljava/util/List;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TopLeagueDomainModel {
    public static final int $stable = 8;
    private final ScreenState screenState;
    private final List<SportLeague> topLeagueList;

    public TopLeagueDomainModel(List<SportLeague> topLeagueList, ScreenState screenState) {
        Intrinsics.checkNotNullParameter(topLeagueList, "topLeagueList");
        Intrinsics.checkNotNullParameter(screenState, "screenState");
        this.topLeagueList = topLeagueList;
        this.screenState = screenState;
    }

    public final List<SportLeague> getTopLeagueList() {
        return this.topLeagueList;
    }

    public final ScreenState getScreenState() {
        return this.screenState;
    }
}
