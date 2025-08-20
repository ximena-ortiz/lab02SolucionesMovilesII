package com.softlabs.bet20.architecture.features.fullLeague.domain;

import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventMarket;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepository;
import com.softlabs.bet20.architecture.features.fullLeague.domain.OutrightDomainState;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.market.domain.MarketUseCase;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import timber.log.Timber;
/* compiled from: FullLeagueUseCase.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001bJ$\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/domain/FullLeagueUseCase;", "", "fullLeagueRepository", "Lcom/softlabs/bet20/architecture/features/fullLeague/data/FullLeagueRepository;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "marketUseCase", "Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "(Lcom/softlabs/bet20/architecture/features/fullLeague/data/FullLeagueRepository;Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;)V", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "errorMessage", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "getErrorMessage", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "outrightFlow", "Lcom/softlabs/bet20/architecture/features/fullLeague/domain/OutrightDomainState;", "getOutrightFlow", "getOutright", "", "leagueId", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOdds", FullLeagueFragmentKt.OUTRIGHT_ID, "sseMarkets", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventMarket;", "eventType", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullLeagueUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final AppTranslationsManager appTranslationsManager;
    private final RootCoroutineScope coroutineScope;
    private final MutableStateFlow<String> errorMessage;
    private final FullLeagueRepository fullLeagueRepository;
    private final MarketUseCase marketUseCase;
    private final MutableStateFlow<OutrightDomainState> outrightFlow;
    private final ResourceProvider resourceProvider;

    public FullLeagueUseCase(FullLeagueRepository fullLeagueRepository, ResourceProvider resourceProvider, AppLanguageManager appLanguageManager, MarketUseCase marketUseCase, AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(fullLeagueRepository, "fullLeagueRepository");
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(marketUseCase, "marketUseCase");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        this.fullLeagueRepository = fullLeagueRepository;
        this.resourceProvider = resourceProvider;
        this.appLanguageManager = appLanguageManager;
        this.marketUseCase = marketUseCase;
        this.appTranslationsManager = appTranslationsManager;
        Intrinsics.checkNotNullExpressionValue("FullLeagueUseCase", "getSimpleName(...)");
        this.coroutineScope = new RootCoroutineScope("FullLeagueUseCase", null, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueUseCase$coroutineScope$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Timber.Forest.tag(RootCoroutineScope.COROUTINE_SCOPE_EXCEPTION).i(it, ExceptionsKt.stackTraceToString(it), new Object[0]);
            }
        });
        this.errorMessage = StateFlowKt.MutableStateFlow(null);
        this.outrightFlow = StateFlowKt.MutableStateFlow(OutrightDomainState.Default.INSTANCE);
    }

    public final MutableStateFlow<String> getErrorMessage() {
        return this.errorMessage;
    }

    public final MutableStateFlow<OutrightDomainState> getOutrightFlow() {
        return this.outrightFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOutright(long r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.fullLeague.domain.FullLeagueUseCase.getOutright(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void updateOdds(long j, List<FullEventMarket> sseMarkets, int i) {
        LeagueStaticDataDomainModel leagueStaticData;
        Intrinsics.checkNotNullParameter(sseMarkets, "sseMarkets");
        OutrightDomainState value = this.outrightFlow.getValue();
        if (value instanceof OutrightDomainState.Success) {
            OutrightDomainState.Success success = (OutrightDomainState.Success) value;
            FullLeagueDomainModel fullLeagueDomainModel = success.getFullLeagueDomainModel();
            boolean z = false;
            if (fullLeagueDomainModel != null && (leagueStaticData = fullLeagueDomainModel.getLeagueStaticData()) != null && leagueStaticData.getOutrightId() == j) {
                z = true;
            }
            if (z && success.getFullLeagueDomainModel().getLeagueStaticData().getEventType() == i) {
                this.outrightFlow.setValue(new OutrightDomainState.Success(MapToDomainKt.updateOdds(success.getFullLeagueDomainModel(), sseMarkets)));
            }
        }
    }
}
