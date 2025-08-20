package com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache;

import com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BettorTournamentsUpdateCacheIsNeedJoinBtnImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainCache/BettorTournamentsUpdateCacheIsNeedJoinBtnImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/domain/domainCache/BettorTournamentsUpdateCacheIsNeedJoinBtn;", "bettorTournamentCache", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorTournamentCache;)V", "execute", "", "input", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/TournamentPresentationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BettorTournamentsUpdateCacheIsNeedJoinBtnImpl implements BettorTournamentsUpdateCacheIsNeedJoinBtn {
    public static final int $stable = 8;
    private final BettorTournamentCache bettorTournamentCache;

    public BettorTournamentsUpdateCacheIsNeedJoinBtnImpl(BettorTournamentCache bettorTournamentCache) {
        Intrinsics.checkNotNullParameter(bettorTournamentCache, "bettorTournamentCache");
        this.bettorTournamentCache = bettorTournamentCache;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r13
            com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r13 = r0.label
            int r13 = r13 - r2
            r0.label = r13
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl$execute$1
            r0.<init>(r11, r13)
        L19:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r13)
            goto L4b
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorTournamentCache r13 = r11.bettorTournamentCache
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 7
            r10 = 0
            r4 = r12
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel r12 = com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel.copy$default(r4, r5, r6, r7, r8, r9, r10)
            r0.label = r3
            java.lang.Object r12 = r13.updateTournamentCacheItem(r12, r0)
            if (r12 != r1) goto L4b
            return r1
        L4b:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.bettorTournament.domain.domainCache.BettorTournamentsUpdateCacheIsNeedJoinBtnImpl.execute(com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.TournamentPresentationModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
