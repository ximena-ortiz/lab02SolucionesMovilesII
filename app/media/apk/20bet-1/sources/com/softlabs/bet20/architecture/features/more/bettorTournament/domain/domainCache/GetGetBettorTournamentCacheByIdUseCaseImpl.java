package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache;

import com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache;
import com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetGetBettorTournamentCacheByIdUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainCache/GetGetBettorTournamentCacheByIdUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainCache/GetBettorTournamentCacheByIdUseCase;", "bettorTournamentCache", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;)V", "execute", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "input", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetGetBettorTournamentCacheByIdUseCaseImpl implements GetBettorTournamentCacheByIdUseCase {
    public static final int $stable = 8;
    private BettorTournamentCache bettorTournamentCache;

    public GetGetBettorTournamentCacheByIdUseCaseImpl(BettorTournamentCache bettorTournamentCache) {
        Intrinsics.checkNotNullParameter(bettorTournamentCache, "bettorTournamentCache");
        this.bettorTournamentCache = bettorTournamentCache;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Integer num, Continuation<? super TournamentPresentationModel> continuation) {
        return execute(num.intValue(), continuation);
    }

    public Object execute(int i, Continuation<? super TournamentPresentationModel> continuation) {
        return this.bettorTournamentCache.getTournamentsCacheById(i, continuation);
    }
}
