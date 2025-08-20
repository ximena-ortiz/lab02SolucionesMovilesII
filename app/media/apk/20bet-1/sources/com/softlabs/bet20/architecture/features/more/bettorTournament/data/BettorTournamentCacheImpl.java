package com.softlabs.bet20.architecture.features.more.bettorTournament.data;

import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
/* compiled from: BettorTournamentCacheImpl.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCacheImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;", "()V", "tournamentsList", "", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "getTournamentsCacheById", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTournamentCacheItem", "", "tournament", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTournamentsCache", "list", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettorTournamentCacheImpl implements BettorTournamentCache {
    public static final int $stable = 8;
    private final List<TournamentPresentationModel> tournamentsList = new ArrayList();

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache
    public Object getTournamentsCacheById(int i, Continuation<? super TournamentPresentationModel> continuation) {
        boolean z;
        for (Object obj : this.tournamentsList) {
            if (((TournamentPresentationModel) obj).getId() == i) {
                z = true;
                continue;
            } else {
                z = false;
                continue;
            }
            if (z) {
                return obj;
            }
        }
        return null;
    }

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache
    public Object updateTournamentCacheItem(TournamentPresentationModel tournamentPresentationModel, Continuation<? super Unit> continuation) {
        Iterator<TournamentPresentationModel> it = this.tournamentsList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (it.next().getId() == tournamentPresentationModel.getId()) {
                break;
            }
            i++;
        }
        if (i != -1) {
            this.tournamentsList.remove(i);
            this.tournamentsList.add(i, tournamentPresentationModel);
        }
        return Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache
    public Object updateTournamentsCache(List<TournamentPresentationModel> list, Continuation<? super Unit> continuation) {
        this.tournamentsList.clear();
        this.tournamentsList.addAll(list);
        return Unit.INSTANCE;
    }
}
