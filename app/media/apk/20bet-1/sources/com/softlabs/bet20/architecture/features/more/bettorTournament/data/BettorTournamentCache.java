package com.softlabs.bet20.architecture.features.more.bettorTournament.data;

import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: BettorTournamentCacheImpl.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;", "", "getTournamentsCacheById", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTournamentCacheItem", "", "tournament", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTournamentsCache", "list", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface BettorTournamentCache {
    Object getTournamentsCacheById(int i, Continuation<? super TournamentPresentationModel> continuation);

    Object updateTournamentCacheItem(TournamentPresentationModel tournamentPresentationModel, Continuation<? super Unit> continuation);

    Object updateTournamentsCache(List<TournamentPresentationModel> list, Continuation<? super Unit> continuation);
}
