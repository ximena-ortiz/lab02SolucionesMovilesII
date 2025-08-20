package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain;

import com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ChangeParticipationUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationUseCase;", "bettorTournamentRepository", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;", "(Lcom/softlabs/bet20/architecture/features/more/bettorTournament/data/BettorsTournamentRepository;)V", "execute", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/starts/domain/ChangeParticipationState;", "input", "Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;", "(Lcom/softlabs/network/model/request/bettorTournament/TournamentParticipationInfoRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ChangeParticipationUseCaseImpl implements ChangeParticipationUseCase {
    public static final int $stable = 8;
    private final BettorsTournamentRepository bettorTournamentRepository;

    public ChangeParticipationUseCaseImpl(BettorsTournamentRepository bettorTournamentRepository) {
        Intrinsics.checkNotNullParameter(bettorTournamentRepository, "bettorTournamentRepository");
        this.bettorTournamentRepository = bettorTournamentRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest r5, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.more.bettorTournament.data.BettorsTournamentRepository r6 = r4.bettorTournamentRepository
            r0.label = r3
            java.lang.Object r6 = r6.changeTournamentsParticipationInfo(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r5 == 0) goto L4b
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState$Success r5 = com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState.Success.INSTANCE
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState r5 = (com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState) r5
            goto L53
        L4b:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L54
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState$Error r5 = com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState.Error.INSTANCE
            com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState r5 = (com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationState) r5
        L53:
            return r5
        L54:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.more.bettorTournament.presentation.starts.domain.ChangeParticipationUseCaseImpl.execute(com.softlabs.network.model.request.bettorTournament.TournamentParticipationInfoRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
