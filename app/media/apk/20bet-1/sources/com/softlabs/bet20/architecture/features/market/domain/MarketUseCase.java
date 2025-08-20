package com.softlabs.bet20.architecture.features.market.domain;

import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.market.data.MarketDescriptionRepository;
import com.softlabs.bet20.architecture.features.market.data.MarketGroupSortingRepository;
import com.softlabs.bet20.architecture.features.market.data.MarketSortingOrderRepository;
import com.softlabs.bet20.architecture.features.market.data.MatchStatusesRepository;
import com.softlabs.bet20.architecture.features.market.data.OutcomesDescriptionRepository;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.model.response.market.MarketGroupRow;
import com.softlabs.network.model.response.market.MatchStatus;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: MarketUseCase.kt */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\u0011\u0010*\u001a\u00020+H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0011\u0010-\u001a\u00020+H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,J#\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001a0\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010,J-\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020&0\u0019j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020&`\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010,J\u001d\u00100\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$0\u0013H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0011\u00101\u001a\u00020+H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0011\u00102\u001a\u00020+H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,J\u0011\u00103\u001a\u00020+H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R?\u0010\u0018\u001a0\u0012,\u0012*\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019j\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a`\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001a\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020$\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R3\u0010%\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020&0\u0019j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020&`\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R3\u0010(\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f0\u0019j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u001f`\u001c0\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/softlabs/bet20/architecture/features/market/domain/MarketUseCase;", "", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "marketDescriptionRepository", "Lcom/softlabs/bet20/architecture/features/market/data/MarketDescriptionRepository;", "marketGroupSortingRepository", "Lcom/softlabs/bet20/architecture/features/market/data/MarketGroupSortingRepository;", "marketSortingOrderRepository", "Lcom/softlabs/bet20/architecture/features/market/data/MarketSortingOrderRepository;", "matchStatusesRepository", "Lcom/softlabs/bet20/architecture/features/market/data/MatchStatusesRepository;", "outcomesDescriptionRepository", "Lcom/softlabs/bet20/architecture/features/market/data/OutcomesDescriptionRepository;", "(Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/bet20/architecture/features/market/data/MarketDescriptionRepository;Lcom/softlabs/bet20/architecture/features/market/data/MarketGroupSortingRepository;Lcom/softlabs/bet20/architecture/features/market/data/MarketSortingOrderRepository;Lcom/softlabs/bet20/architecture/features/market/data/MatchStatusesRepository;Lcom/softlabs/bet20/architecture/features/market/data/OutcomesDescriptionRepository;)V", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "marketDescriptionMapFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "Lcom/softlabs/network/model/response/market/MarketDescription;", "getMarketDescriptionMapFlow", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "marketGroupSortingFlow", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/market/MarketGroupRow;", "Lkotlin/collections/HashMap;", "getMarketGroupSortingFlow", "marketNetworkError", "", "getMarketNetworkError", "marketsOrder", "", "marketsWithMain", "", "matchStatusesFlow", "Lcom/softlabs/network/model/response/market/MatchStatus;", "getMatchStatusesFlow", "outcomeTypesFlow", "getOutcomeTypesFlow", "getMarketDescription", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMarketGroupSorting", "getMarketSortingOrder", "getMarketStatuses", "getMarketsWithMain", "getMatchStatuses", "getOutcomesDescription", "loadData", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketUseCase {
    public static final int $stable = 8;
    private final AppLanguageManager appLanguageManager;
    private final RootCoroutineScope coroutineScope;
    private final MutableStateFlow<Map<Long, MarketDescription>> marketDescriptionMapFlow;
    private final MarketDescriptionRepository marketDescriptionRepository;
    private final MutableStateFlow<HashMap<Long, List<MarketGroupRow>>> marketGroupSortingFlow;
    private final MarketGroupSortingRepository marketGroupSortingRepository;
    private final MutableStateFlow<String> marketNetworkError;
    private final MarketSortingOrderRepository marketSortingOrderRepository;
    private Map<Integer, ? extends List<Integer>> marketsOrder;
    private Map<Integer, Boolean> marketsWithMain;
    private final MutableStateFlow<HashMap<Long, MatchStatus>> matchStatusesFlow;
    private final MatchStatusesRepository matchStatusesRepository;
    private final MutableStateFlow<HashMap<Long, String>> outcomeTypesFlow;
    private final OutcomesDescriptionRepository outcomesDescriptionRepository;

    public MarketUseCase(AppLanguageManager appLanguageManager, MarketDescriptionRepository marketDescriptionRepository, MarketGroupSortingRepository marketGroupSortingRepository, MarketSortingOrderRepository marketSortingOrderRepository, MatchStatusesRepository matchStatusesRepository, OutcomesDescriptionRepository outcomesDescriptionRepository) {
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(marketDescriptionRepository, "marketDescriptionRepository");
        Intrinsics.checkNotNullParameter(marketGroupSortingRepository, "marketGroupSortingRepository");
        Intrinsics.checkNotNullParameter(marketSortingOrderRepository, "marketSortingOrderRepository");
        Intrinsics.checkNotNullParameter(matchStatusesRepository, "matchStatusesRepository");
        Intrinsics.checkNotNullParameter(outcomesDescriptionRepository, "outcomesDescriptionRepository");
        this.appLanguageManager = appLanguageManager;
        this.marketDescriptionRepository = marketDescriptionRepository;
        this.marketGroupSortingRepository = marketGroupSortingRepository;
        this.marketSortingOrderRepository = marketSortingOrderRepository;
        this.matchStatusesRepository = matchStatusesRepository;
        this.outcomesDescriptionRepository = outcomesDescriptionRepository;
        Intrinsics.checkNotNullExpressionValue("MarketUseCase", "getSimpleName(...)");
        RootCoroutineScope rootCoroutineScope = new RootCoroutineScope("MarketUseCase", null, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$coroutineScope$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                MarketUseCase.this.getMarketNetworkError().setValue(it.toString());
            }
        });
        this.coroutineScope = rootCoroutineScope;
        BuildersKt__Builders_commonKt.launch$default(rootCoroutineScope, null, null, new AnonymousClass1(null), 3, null);
        this.marketNetworkError = StateFlowKt.MutableStateFlow(null);
        this.marketDescriptionMapFlow = StateFlowKt.MutableStateFlow(new HashMap());
        this.outcomeTypesFlow = StateFlowKt.MutableStateFlow(new HashMap());
        this.matchStatusesFlow = StateFlowKt.MutableStateFlow(new HashMap());
        this.marketGroupSortingFlow = StateFlowKt.MutableStateFlow(new HashMap());
    }

    /* compiled from: MarketUseCase.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$1", f = "MarketUseCase.kt", i = {}, l = {35, 35}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = FlowKt.stateIn(MarketUseCase.this.appLanguageManager.getLanguageFlow(), MarketUseCase.this.coroutineScope, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                throw new KotlinNothingValueException();
            } else {
                ResultKt.throwOnFailure(obj);
            }
            final MarketUseCase marketUseCase = MarketUseCase.this;
            this.label = 2;
            if (((StateFlow) obj).collect(new FlowCollector<ApplicationLanguageData>() { // from class: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(ApplicationLanguageData applicationLanguageData, Continuation continuation) {
                    return emit2(applicationLanguageData, (Continuation<? super Unit>) continuation);
                }

                /* renamed from: emit  reason: avoid collision after fix types in other method */
                public final Object emit2(ApplicationLanguageData applicationLanguageData, Continuation<? super Unit> continuation) {
                    Object loadData = MarketUseCase.this.loadData(continuation);
                    return loadData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? loadData : Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    public final MutableStateFlow<String> getMarketNetworkError() {
        return this.marketNetworkError;
    }

    public final MutableStateFlow<Map<Long, MarketDescription>> getMarketDescriptionMapFlow() {
        return this.marketDescriptionMapFlow;
    }

    public final MutableStateFlow<HashMap<Long, String>> getOutcomeTypesFlow() {
        return this.outcomeTypesFlow;
    }

    public final MutableStateFlow<HashMap<Long, MatchStatus>> getMatchStatusesFlow() {
        return this.matchStatusesFlow;
    }

    public final MutableStateFlow<HashMap<Long, List<MarketGroupRow>>> getMarketGroupSortingFlow() {
        return this.marketGroupSortingFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadData(Continuation<? super Unit> continuation) {
        Deferred async$default;
        Deferred async$default2;
        Deferred async$default3;
        Deferred async$default4;
        async$default = BuildersKt__Builders_commonKt.async$default(this.coroutineScope, null, null, new MarketUseCase$loadData$initialJob$1(this, null), 3, null);
        async$default2 = BuildersKt__Builders_commonKt.async$default(this.coroutineScope, null, null, new MarketUseCase$loadData$initialJob$2(this, null), 3, null);
        async$default3 = BuildersKt__Builders_commonKt.async$default(this.coroutineScope, null, null, new MarketUseCase$loadData$initialJob$3(this, null), 3, null);
        async$default4 = BuildersKt__Builders_commonKt.async$default(this.coroutineScope, null, null, new MarketUseCase$loadData$initialJob$4(this, null), 3, null);
        Object awaitAll = AwaitKt.awaitAll(CollectionsKt.listOf((Object[]) new Deferred[]{async$default, async$default2, async$default3, async$default4}), continuation);
        return awaitAll == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? awaitAll : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMarketsWithMain(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.Integer, java.lang.Boolean>> r10) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMarketsWithMain(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMarketSortingOrder(kotlin.coroutines.Continuation<? super java.util.Map<java.lang.Integer, ? extends java.util.List<java.lang.Integer>>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketSortingOrder$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketSortingOrder$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketSortingOrder$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketSortingOrder$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketSortingOrder$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L57
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.Map<java.lang.Integer, ? extends java.util.List<java.lang.Integer>> r5 = r4.marketsOrder
            if (r5 != 0) goto Lc2
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r5 == 0) goto L49
            goto Lc2
        L49:
            com.softlabs.bet20.architecture.features.market.data.MarketSortingOrderRepository r5 = r4.marketSortingOrderRepository
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getMarketSortingOrder(r0)
            if (r5 != r1) goto L56
            return r1
        L56:
            r0 = r4
        L57:
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            boolean r1 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto Lb3
            com.softlabs.network.retrofit.ApiResult$Success r5 = (com.softlabs.network.retrofit.ApiResult.Success) r5
            java.lang.Object r5 = r5.getValue()
            com.softlabs.network.model.response.market.Rows r5 = (com.softlabs.network.model.response.market.Rows) r5
            java.util.Map r5 = r5.getRows()
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r5.size()
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L7c:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L9e
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r2 = r2.getValue()
            com.softlabs.network.model.response.market.Rows$Order r2 = (com.softlabs.network.model.response.market.Rows.Order) r2
            java.util.List r2 = r2.getMarketOrder()
            kotlin.Pair r2 = kotlin.TuplesKt.to(r3, r2)
            r1.add(r2)
            goto L7c
        L9e:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Map r5 = kotlin.collections.MapsKt.toMap(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r5)
            java.util.Map r1 = (java.util.Map) r1
            r0.marketsOrder = r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            goto Lc7
        Lb3:
            boolean r5 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto Lbc
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            goto Lc7
        Lbc:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        Lc2:
            java.util.Map<java.lang.Integer, ? extends java.util.List<java.lang.Integer>> r1 = r4.marketsOrder
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
        Lc7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMarketSortingOrder(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMarketDescription(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketDescription$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketDescription$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketDescription$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketDescription$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketDescription$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.market.data.MarketDescriptionRepository r6 = r5.marketDescriptionRepository
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r2 = r5.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r2 = r2.getCurrentAppLanguageSynchronously()
            java.lang.String r2 = r2.getLang()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getMarketDescription(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r0 = r5
        L51:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto La1
            kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.Long, com.softlabs.network.model.response.market.MarketDescription>> r0 = r0.marketDescriptionMapFlow
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.softlabs.network.model.response.ItemListResponse r6 = (com.softlabs.network.model.response.ItemListResponse) r6
            java.util.List r6 = r6.getItems()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
        L78:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r6.next()
            com.softlabs.network.model.response.market.MarketDescription r2 = (com.softlabs.network.model.response.market.MarketDescription) r2
            int r3 = r2.getId()
            long r3 = (long) r3
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r3, r2)
            r1.add(r2)
            goto L78
        L95:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Map r6 = kotlin.collections.MapsKt.toMap(r1)
            r0.setValue(r6)
            goto Lb0
        La1:
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto Lb0
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> r0 = r0.marketNetworkError
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r0.setValue(r6)
        Lb0:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMarketDescription(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getOutcomesDescription(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getOutcomesDescription$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getOutcomesDescription$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getOutcomesDescription$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getOutcomesDescription$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getOutcomesDescription$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.market.data.OutcomesDescriptionRepository r6 = r5.outcomesDescriptionRepository
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r2 = r5.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r2 = r2.getCurrentAppLanguageSynchronously()
            java.lang.String r2 = r2.getLang()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getOutcomesDescription(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r0 = r5
        L51:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto Laa
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.Long, java.lang.String>> r0 = r0.outcomeTypesFlow
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.softlabs.network.model.response.market.SseMarketData r6 = (com.softlabs.network.model.response.market.SseMarketData) r6
            java.util.List r6 = r6.getItems()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r6 = r6.iterator()
        L78:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L99
            java.lang.Object r2 = r6.next()
            com.softlabs.network.model.response.market.MarketDescription r2 = (com.softlabs.network.model.response.market.MarketDescription) r2
            int r3 = r2.getId()
            long r3 = (long) r3
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            java.lang.String r2 = r2.getName()
            kotlin.Pair r2 = kotlin.TuplesKt.to(r3, r2)
            r1.add(r2)
            goto L78
        L99:
            java.util.List r1 = (java.util.List) r1
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Map r6 = kotlin.collections.MapsKt.toMap(r1)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>(r6)
            r0.setValue(r1)
            goto Lb9
        Laa:
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto Lb9
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> r0 = r0.marketNetworkError
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r0.setValue(r6)
        Lb9:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getOutcomesDescription(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMatchStatuses(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMatchStatuses$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMatchStatuses$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMatchStatuses$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMatchStatuses$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMatchStatuses$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.market.data.MatchStatusesRepository r6 = r5.matchStatusesRepository
            com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager r2 = r5.appLanguageManager
            com.softlabs.core.data.models.ApplicationLanguageData r2 = r2.getCurrentAppLanguageSynchronously()
            java.lang.String r2 = r2.getLang()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.getMatchStatuses(r2, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            r0 = r5
        L51:
            com.softlabs.network.retrofit.ApiResult r6 = (com.softlabs.network.retrofit.ApiResult) r6
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto L89
            com.softlabs.network.retrofit.ApiResult$Success r6 = (com.softlabs.network.retrofit.ApiResult.Success) r6
            java.lang.Object r6 = r6.getValue()
            com.softlabs.network.model.response.market.MatchStatusData r6 = (com.softlabs.network.model.response.market.MatchStatusData) r6
            java.util.List r6 = r6.getItems()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L69:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L98
            java.lang.Object r1 = r6.next()
            com.softlabs.network.model.response.market.MatchStatus r1 = (com.softlabs.network.model.response.market.MatchStatus) r1
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.Long, com.softlabs.network.model.response.market.MatchStatus>> r2 = r0.matchStatusesFlow
            java.lang.Object r2 = r2.getValue()
            java.util.Map r2 = (java.util.Map) r2
            long r3 = r1.getId()
            java.lang.Long r3 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r3)
            r2.put(r3, r1)
            goto L69
        L89:
            boolean r1 = r6 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto L98
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> r0 = r0.marketNetworkError
            com.softlabs.network.retrofit.ApiResult$Error r6 = (com.softlabs.network.retrofit.ApiResult.Error) r6
            java.lang.String r6 = r6.getMessage()
            r0.setValue(r6)
        L98:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMatchStatuses(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMarketGroupSorting(kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketGroupSorting$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketGroupSorting$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketGroupSorting$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketGroupSorting$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketGroupSorting$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.market.data.MarketGroupSortingRepository r5 = r4.marketGroupSortingRepository
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.getMarketGroupSorting(r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            r0 = r4
        L47:
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            boolean r1 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r1 == 0) goto L5f
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.Long, java.util.List<com.softlabs.network.model.response.market.MarketGroupRow>>> r0 = r0.marketGroupSortingFlow
            com.softlabs.network.retrofit.ApiResult$Success r5 = (com.softlabs.network.retrofit.ApiResult.Success) r5
            java.lang.Object r5 = r5.getValue()
            com.softlabs.network.model.response.market.MarketGroupSortingData r5 = (com.softlabs.network.model.response.market.MarketGroupSortingData) r5
            java.util.HashMap r5 = r5.getRows()
            r0.setValue(r5)
            goto L6e
        L5f:
            boolean r1 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto L6e
            kotlinx.coroutines.flow.MutableStateFlow<java.lang.String> r0 = r0.marketNetworkError
            com.softlabs.network.retrofit.ApiResult$Error r5 = (com.softlabs.network.retrofit.ApiResult.Error) r5
            java.lang.String r5 = r5.getMessage()
            r0.setValue(r5)
        L6e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMarketGroupSorting(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getMarketStatuses(kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.Long, com.softlabs.network.model.response.market.MatchStatus>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketStatuses$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketStatuses$1 r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketStatuses$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketStatuses$1 r0 = new com.softlabs.bet20.architecture.features.market.domain.MarketUseCase$getMarketStatuses$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            com.softlabs.bet20.architecture.features.market.domain.MarketUseCase r0 = (com.softlabs.bet20.architecture.features.market.domain.MarketUseCase) r0
            kotlin.ResultKt.throwOnFailure(r5)
            goto L53
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.Long, com.softlabs.network.model.response.market.MatchStatus>> r5 = r4.matchStatusesFlow
            java.lang.Object r5 = r5.getValue()
            java.util.HashMap r5 = (java.util.HashMap) r5
            boolean r2 = r5.isEmpty()
            if (r2 == 0) goto L59
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r4.getMatchStatuses(r0)
            if (r5 != r1) goto L52
            return r1
        L52:
            r0 = r4
        L53:
            kotlinx.coroutines.flow.MutableStateFlow<java.util.HashMap<java.lang.Long, com.softlabs.network.model.response.market.MatchStatus>> r5 = r0.matchStatusesFlow
            java.lang.Object r5 = r5.getValue()
        L59:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.market.domain.MarketUseCase.getMarketStatuses(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
