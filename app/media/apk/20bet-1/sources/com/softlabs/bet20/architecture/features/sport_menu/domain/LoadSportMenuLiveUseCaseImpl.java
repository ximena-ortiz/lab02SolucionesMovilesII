package com.softlabs.bet20.architecture.features.sport_menu.domain;

import com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports;
import com.softlabs.bet20.architecture.features.sport_menu.data.SportMenuRepository;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadSportMenuLiveUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLiveUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/sport_menu/domain/LoadSportMenuLiveUseCase;", "sportMenuRepository", "Lcom/softlabs/bet20/architecture/features/sport_menu/data/SportMenuRepository;", "(Lcom/softlabs/bet20/architecture/features/sport_menu/data/SportMenuRepository;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "input", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadSportMenuLiveUseCaseImpl implements LoadSportMenuLiveUseCase {
    public static final int $stable = 8;
    private final SportMenuRepository sportMenuRepository;

    public LoadSportMenuLiveUseCaseImpl(SportMenuRepository sportMenuRepository) {
        Intrinsics.checkNotNullParameter(sportMenuRepository, "sportMenuRepository");
        this.sportMenuRepository = sportMenuRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(String str, Continuation<? super OperationStatus<? extends NumberOfSports>> continuation) {
        return execute2(str, (Continuation<? super OperationStatus<NumberOfSports>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(java.lang.String r5, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl$execute$1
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
            com.softlabs.bet20.architecture.features.sport_menu.data.SportMenuRepository r6 = r4.sportMenuRepository
            r0.label = r3
            java.lang.Object r6 = r6.loadSportMenuLive(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r5 == 0) goto L6b
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r5 = r6.getValue()
            com.softlabs.network.model.response.sport_menu.SportLeagueData r5 = (com.softlabs.network.model.response.sport_menu.SportLeagueData) r5
            java.util.List r5 = r5.getSports()
            com.softlabs.bet20.architecture.features.sport_menu.util.CountOfSports r5 = com.softlabs.bet20.architecture.features.sport_menu.util.CounterKt.countOfSports(r5)
            com.softlabs.core.domain.OperationStatus$Success r6 = new com.softlabs.core.domain.OperationStatus$Success
            com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports r0 = new com.softlabs.bet20.architecture.features.lobby.domain.NumberOfSports
            int r1 = r5.getCount()
            java.util.List r5 = r5.getSportIds()
            r0.<init>(r1, r5)
            r6.<init>(r0)
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
            goto L7d
        L6b:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L7e
            com.softlabs.core.domain.OperationStatus$Error r5 = new com.softlabs.core.domain.OperationStatus$Error
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r5.<init>(r6)
            r6 = r5
            com.softlabs.core.domain.OperationStatus r6 = (com.softlabs.core.domain.OperationStatus) r6
        L7d:
            return r6
        L7e:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.sport_menu.domain.LoadSportMenuLiveUseCaseImpl.execute2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
