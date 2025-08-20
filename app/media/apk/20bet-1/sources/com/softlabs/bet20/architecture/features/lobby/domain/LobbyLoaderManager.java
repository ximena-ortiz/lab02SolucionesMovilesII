package com.softlabs.bet20.architecture.features.lobby.domain;

import com.softlabs.bet20.architecture.features.stories.domain.SmallStoryList;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: LobbyLoaderManager.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005J\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/domain/LobbyLoaderManager;", "", "loadSportMenuLineWithAttempts", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSportMenuLiveWithAttempts", "loadStoriesWithAttempts", "Lcom/softlabs/bet20/architecture/features/stories/domain/SmallStoryList;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface LobbyLoaderManager {
    Object loadSportMenuLineWithAttempts(Continuation<? super OperationStatus<NumberOfSports>> continuation);

    Object loadSportMenuLiveWithAttempts(Continuation<? super OperationStatus<NumberOfSports>> continuation);

    Object loadStoriesWithAttempts(Continuation<? super OperationStatus<SmallStoryList>> continuation);
}
