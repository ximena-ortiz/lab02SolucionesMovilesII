package com.softlabs.bet20.architecture.features.betslip.domain.bet;

import com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository;
import com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase;
import com.softlabs.bet20.architecture.features.betslip.domain.map.RiskFreeBetUIMapper;
import com.softlabs.bet20.architecture.features.betslip.domain.map.SportRulesRiskFreeBetUIMapper;
import com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository;
import com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.core.domain.enums.RelationTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetRiskFreeBetsUseCase.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u001f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0010H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u001dR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/GetRiskFreeBetsUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/GetRiskFreeBetsUseCase;", "eventListRepository", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRepository;", "riskFreeBetUIMapper", "Lcom/softlabs/bet20/architecture/features/betslip/domain/map/RiskFreeBetUIMapper;", "sportRulesRiskFreeBetUIMapper", "Lcom/softlabs/bet20/architecture/features/betslip/domain/map/SportRulesRiskFreeBetUIMapper;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "(Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRepository;Lcom/softlabs/bet20/architecture/features/betslip/domain/map/RiskFreeBetUIMapper;Lcom/softlabs/bet20/architecture/features/betslip/domain/map/SportRulesRiskFreeBetUIMapper;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;)V", "betRepository", "Lcom/softlabs/bet20/architecture/features/betslip/data/bet/BetRepository;", "createEventListRequestData", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventListRequestData;", "eventIdList", "", "", "execute", "Lcom/softlabs/bet20/architecture/features/betslip/domain/bet/BetUseCase$Stakes$BonusStake;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadEvents", "Lcom/softlabs/bet20/architecture/features/risk_free_bet/model/RiskFreeBetEventRequirement;", "eventsIds", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadSports", "Lcom/softlabs/network/model/response/sport_menu/Sport;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetRiskFreeBetsUseCaseImpl implements GetRiskFreeBetsUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final BetRepository betRepository;
    private final EventListRepository eventListRepository;
    private final RiskFreeBetUIMapper riskFreeBetUIMapper;
    private final SportRulesRiskFreeBetUIMapper sportRulesRiskFreeBetUIMapper;

    public GetRiskFreeBetsUseCaseImpl(EventListRepository eventListRepository, RiskFreeBetUIMapper riskFreeBetUIMapper, SportRulesRiskFreeBetUIMapper sportRulesRiskFreeBetUIMapper, AppLanguageManager appLanguageManager) {
        Intrinsics.checkNotNullParameter(eventListRepository, "eventListRepository");
        Intrinsics.checkNotNullParameter(riskFreeBetUIMapper, "riskFreeBetUIMapper");
        Intrinsics.checkNotNullParameter(sportRulesRiskFreeBetUIMapper, "sportRulesRiskFreeBetUIMapper");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        this.eventListRepository = eventListRepository;
        this.riskFreeBetUIMapper = riskFreeBetUIMapper;
        this.sportRulesRiskFreeBetUIMapper = sportRulesRiskFreeBetUIMapper;
        this.appLanguageManager = appLanguageManager;
        this.betRepository = new BetRepository();
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super List<? extends BetUseCase.Stakes.BonusStake>> continuation) {
        return execute2(unit, (Continuation<? super List<BetUseCase.Stakes.BonusStake>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0109 A[LOOP:0: B:40:0x0103->B:42:0x0109, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0139  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(kotlin.Unit r10, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.bet20.architecture.features.betslip.domain.bet.BetUseCase.Stakes.BonusStake>> r11) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl.execute2(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadSports(kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.sport_menu.Sport>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadSports$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadSports$1 r0 = (com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadSports$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadSports$1 r0 = new com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadSports$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4a
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.betslip.data.bet.BetRepository r5 = r4.betRepository
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r2 = r4.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r2 = r2.getCurrentAppLanguageSynchronously()
            java.lang.String r2 = r2.getLang()
            r0.label = r3
            java.lang.Object r5 = r5.getSports(r2, r0)
            if (r5 != r1) goto L4a
            return r1
        L4a:
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            boolean r0 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto L5d
            com.softlabs.network.retrofit.ApiResult$Success r5 = (com.softlabs.network.retrofit.ApiResult.Success) r5
            java.lang.Object r5 = r5.getValue()
            com.softlabs.network.model.response.sport_menu.Sports r5 = (com.softlabs.network.model.response.sport_menu.Sports) r5
            java.util.List r5 = r5.getSports()
            goto L70
        L5d:
            boolean r0 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r0 == 0) goto L71
            timber.log.Timber$Forest r0 = timber.log.Timber.Forest
            com.softlabs.network.retrofit.ApiResult$Error r5 = (com.softlabs.network.retrofit.ApiResult.Error) r5
            java.lang.Throwable r5 = r5.getThrowable()
            r0.e(r5)
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L70:
            return r5
        L71:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl.loadSports(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadEvents(java.util.List<java.lang.Long> r5, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.bet20.architecture.features.risk_free_bet.model.RiskFreeBetEventRequirement>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadEvents$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadEvents$1 r0 = (com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadEvents$1 r0 = new com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl$loadEvents$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl r5 = (com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5.isEmpty()
            if (r6 == 0) goto L44
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L44:
            com.softlabs.bet20.architecture.features.eventlist.data.EventListRequestData r5 = r4.createEventListRequestData(r5)
            com.softlabs.bet20.architecture.features.eventlist.data.EventListRepository r6 = r4.eventListRepository
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.getEventList(r5, r0)
            if (r6 != r1) goto L55
            return r1
        L55:
            r5 = r4
        L56:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r0 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto L7e
            com.softlabs.bet20.architecture.features.betslip.domain.map.SportRulesRiskFreeBetUIMapper r5 = r5.sportRulesRiskFreeBetUIMapper
            com.softlabs.bet20.architecture.features.betslip.domain.map.SportRulesRiskFreeBetUIMapper$SportInputData r0 = new com.softlabs.bet20.architecture.features.betslip.domain.map.SportRulesRiskFreeBetUIMapper$SportInputData
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r1 = r6.getValue()
            com.softlabs.bet20.architecture.features.eventlist.data.EventData r1 = (com.softlabs.bet20.architecture.features.eventlist.data.EventData) r1
            com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations r1 = r1.getRelations()
            java.lang.Object r6 = r6.getValue()
            com.softlabs.bet20.architecture.features.eventlist.data.EventData r6 = (com.softlabs.bet20.architecture.features.eventlist.data.EventData) r6
            java.util.List r6 = r6.getEvents()
            r0.<init>(r1, r6)
            java.util.List r5 = r5.map(r0)
            return r5
        L7e:
            boolean r5 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L92
            timber.log.Timber$Forest r5 = timber.log.Timber.Forest
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.Throwable r6 = r6.getThrowable()
            r5.e(r6)
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
            return r5
        L92:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.betslip.domain.bet.GetRiskFreeBetsUseCaseImpl.loadEvents(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final EventListRequestData createEventListRequestData(List<Long> list) {
        return new EventListRequestData(null, null, null, null, null, null, null, null, null, null, null, null, null, list, null, null, null, null, null, CollectionsKt.listOf((Object[]) new String[]{RelationTypes.ODDS.getValue(), RelationTypes.LEAGUE.getValue(), RelationTypes.SPORT_CATEGORIES.getValue(), RelationTypes.COMPETITORS.getValue(), RelationTypes.SPORT.getValue(), RelationTypes.TIPS.getValue(), RelationTypes.ADDITIONAL_INFO.getValue()}), null, null, this.appLanguageManager.getCurrentAppLanguageSynchronously().getLang(), null, 12050295, null);
    }
}
