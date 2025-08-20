package com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets;

import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagingSource;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.core.view.utils.DateUtil;
import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.bet20.architecture.features.market.domain.MarketUseCase;
import com.softlabs.bet20.architecture.features.my_bets.data.MyBetsRemoteRepository;
import com.softlabs.bet20.architecture.features.my_bets.domain.map.MapToDomainKt;
import com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetViewState;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetsDomainModel;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetsMultiBetDomainOverview;
import com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetsTypeDomain;
import com.softlabs.bet20.model.bet.BetStatus;
import com.softlabs.bet20.model.events.Relations;
import com.softlabs.core.data.models.ApplicationLanguageData;
import com.softlabs.network.model.response.Cashout;
import com.softlabs.network.model.response.MyBetsResponseDataModel;
import com.softlabs.network.model.response.common.Detail;
import com.softlabs.network.model.response.events.Event;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.network.model.response.market.MarketDescription;
import com.softlabs.network.model.response.market.MatchStatus;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.preferences.AppPrefs;
import com.softlabs.socket.domain.model.payload.CashOutPayload;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.objectweb.asm.Opcodes;
/* compiled from: MyBetsUseCase.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Landroidx/paging/PagingSource$LoadResult;", "", "Lcom/softlabs/bet20/architecture/features/my_bets/domain/model/MyBetViewState;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2", f = "MyBetsUseCase.kt", i = {0, 0}, l = {Opcodes.F2D}, m = "invokeSuspend", n = {"statuses", GlobalKt.STORY_POSITION}, s = {"L$0", "I$0"})
/* loaded from: classes6.dex */
final class LoadMyBetsPagingSource$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PagingSource.LoadResult<Integer, MyBetViewState>>, Object> {
    final /* synthetic */ PagingSource.LoadParams<Integer> $params;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ LoadMyBetsPagingSource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMyBetsPagingSource$load$2(PagingSource.LoadParams<Integer> loadParams, LoadMyBetsPagingSource loadMyBetsPagingSource, Continuation<? super LoadMyBetsPagingSource$load$2> continuation) {
        super(2, continuation);
        this.$params = loadParams;
        this.this$0 = loadMyBetsPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadMyBetsPagingSource$load$2(this.$params, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PagingSource.LoadResult<Integer, MyBetViewState>> continuation) {
        return ((LoadMyBetsPagingSource$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        String valueOf;
        MyBetsRemoteRepository myBetsRemoteRepository;
        AppLanguageManager appLanguageManager;
        Object myBets;
        int i3;
        String str;
        ResourceProvider resourceProvider;
        MarketUseCase marketUseCase;
        MarketUseCase marketUseCase2;
        MarketUseCase marketUseCase3;
        AppTranslationsManager appTranslationsManager;
        AppLanguageManager appLanguageManager2;
        AppPrefs appPrefs;
        final Flow emptyFlow;
        SocketDataStore socketDataStore;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        int i5 = 2;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            Integer key = this.$params.getKey();
            int intValue = key != null ? key.intValue() : 1;
            Calendar calendar = Calendar.getInstance();
            DateUtil.Companion companion = DateUtil.Companion;
            Date time = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
            long dateToTimestamp = companion.dateToTimestamp(time);
            calendar.add(2, -3);
            DateUtil.Companion companion2 = DateUtil.Companion;
            Date time2 = calendar.getTime();
            Intrinsics.checkNotNullExpressionValue(time2, "getTime(...)");
            long dateToTimestamp2 = companion2.dateToTimestamp(time2);
            i = this.this$0.betStatus;
            if (i != BetStatus.ALL.getValue()) {
                i2 = this.this$0.betStatus;
                valueOf = String.valueOf(i2);
            } else {
                valueOf = BetStatus.WIN.getValue() + "-" + BetStatus.LOSE.getValue() + "-" + BetStatus.CASHOUTED.getValue() + "-" + BetStatus.RETURN.getValue() + "-" + BetStatus.PROCESSING.getValue() + "-" + BetStatus.NOT_CALC.getValue();
            }
            String str2 = valueOf;
            myBetsRemoteRepository = this.this$0.repository;
            int i6 = (int) dateToTimestamp;
            appLanguageManager = this.this$0.appLanguageManager;
            this.L$0 = str2;
            this.I$0 = intValue;
            this.label = 1;
            myBets = myBetsRemoteRepository.getMyBets(intValue, (int) dateToTimestamp2, i6, 20, str2, appLanguageManager.getCurrentAppLanguageSynchronously().getLang(), this);
            if (myBets == coroutine_suspended) {
                return coroutine_suspended;
            }
            i3 = intValue;
            str = str2;
        } else if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            i3 = this.I$0;
            ResultKt.throwOnFailure(obj);
            myBets = obj;
            str = (String) this.L$0;
        }
        ApiResult apiResult = (ApiResult) myBets;
        if (apiResult instanceof ApiResult.Error) {
            return new PagingSource.LoadResult.Error(((ApiResult.Error) apiResult).getThrowable());
        }
        if (apiResult instanceof ApiResult.Success) {
            boolean isForMultiBet = this.this$0.isForMultiBet();
            MyBetsResponseDataModel myBetsResponseDataModel = (MyBetsResponseDataModel) ((ApiResult.Success) apiResult).getValue();
            resourceProvider = this.this$0.resourceProvider;
            marketUseCase = this.this$0.marketUseCase;
            Map<Long, MarketDescription> value = marketUseCase.getMarketDescriptionMapFlow().getValue();
            marketUseCase2 = this.this$0.marketUseCase;
            HashMap<Long, String> value2 = marketUseCase2.getOutcomeTypesFlow().getValue();
            marketUseCase3 = this.this$0.marketUseCase;
            HashMap<Long, MatchStatus> value3 = marketUseCase3.getMatchStatusesFlow().getValue();
            appTranslationsManager = this.this$0.appTranslationsManager;
            appLanguageManager2 = this.this$0.appLanguageManager;
            ApplicationLanguageData currentAppLanguageSynchronously = appLanguageManager2.getCurrentAppLanguageSynchronously();
            appPrefs = this.this$0.appPrefs;
            MyBetsDomainModel mapToDomain = MapToDomainKt.mapToDomain(i3, isForMultiBet, myBetsResponseDataModel, null, resourceProvider, str, value, value2, value3, appTranslationsManager, currentAppLanguageSynchronously, appPrefs.getOddsFormat().get());
            EventStatus eventStatus = null;
            MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(null);
            List<MyBetsDomainModel.MyBetsDomainModelBets> bets = mapToDomain != null ? mapToDomain.getBets() : null;
            if (bets == null) {
                bets = CollectionsKt.emptyList();
            }
            List<MyBetsDomainModel.MyBetsDomainModelBets> list = bets;
            LoadMyBetsPagingSource loadMyBetsPagingSource = this.this$0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final MyBetsDomainModel.MyBetsDomainModelBets myBetsDomainModelBets = (MyBetsDomainModel.MyBetsDomainModelBets) it.next();
                Event event = myBetsDomainModelBets.getEvent();
                if ((event != null ? event.getStatus() : eventStatus) == EventStatus.ONLINE) {
                    socketDataStore = loadMyBetsPagingSource.socketDataStore;
                    emptyFlow = SocketDataStore.DefaultImpls.subscribeForSportStatusChanged$default(socketDataStore, myBetsDomainModelBets.getEvent().getId(), myBetsDomainModelBets.getEvent().getType(), false, 4, null);
                } else {
                    emptyFlow = FlowKt.emptyFlow();
                }
                long betId = myBetsDomainModelBets.getBetId();
                int type = myBetsDomainModelBets.getType();
                MyBetsTypeDomain myBetType = myBetsDomainModelBets.getMyBetType();
                MyBetsMultiBetDomainOverview myBetsMultiBetOverview = myBetsDomainModelBets.getMyBetsMultiBetOverview();
                String betText = myBetsDomainModelBets.getBetText();
                String dateText = myBetsDomainModelBets.getDateText();
                Event event2 = myBetsDomainModelBets.getEvent();
                boolean isFreeBet = myBetsDomainModelBets.isFreeBet();
                Cashout cashout = myBetsDomainModelBets.getCashout();
                String currencyCode = myBetsDomainModelBets.getCurrencyCode();
                Relations relations = myBetsDomainModelBets.getRelations();
                Detail detail = myBetsDomainModelBets.getDetails().isEmpty() ^ true ? myBetsDomainModelBets.getDetails().get(0) : null;
                boolean isShareable = myBetsDomainModelBets.isShareable();
                Float win = myBetsDomainModelBets.getWin();
                Flow[] flowArr = new Flow[i5];
                flowArr[0] = loadMyBetsPagingSource.getCashOutFlow();
                flowArr[1] = MutableStateFlow;
                final Flow merge = FlowKt.merge(flowArr);
                final Flow<CashOutPayload> flow = new Flow<CashOutPayload>() { // from class: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super CashOutPayload> flowCollector, Continuation continuation) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, myBetsDomainModelBets), continuation);
                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                    }

                    /* compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$filter$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2  reason: invalid class name */
                    /* loaded from: classes6.dex */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ MyBetsDomainModel.MyBetsDomainModelBets $from$inlined;
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2", f = "MyBetsUseCase.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                        /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2$1  reason: invalid class name */
                        /* loaded from: classes6.dex */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, MyBetsDomainModel.MyBetsDomainModelBets myBetsDomainModelBets) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$from$inlined = myBetsDomainModelBets;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
                            /*
                                r9 = this;
                                boolean r0 = r11 instanceof com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L14
                                r0 = r11
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2$1 r0 = (com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r1 = r1 & r2
                                if (r1 == 0) goto L14
                                int r11 = r0.label
                                int r11 = r11 - r2
                                r0.label = r11
                                goto L19
                            L14:
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2$1 r0 = new com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1$2$1
                                r0.<init>(r11)
                            L19:
                                java.lang.Object r11 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L32
                                if (r2 != r3) goto L2a
                                kotlin.ResultKt.throwOnFailure(r11)
                                goto L5a
                            L2a:
                                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                                r10.<init>(r11)
                                throw r10
                            L32:
                                kotlin.ResultKt.throwOnFailure(r11)
                                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                                r2 = r0
                                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                                r2 = r10
                                com.softlabs.socket.domain.model.payload.CashOutPayload r2 = (com.softlabs.socket.domain.model.payload.CashOutPayload) r2
                                r4 = 0
                                if (r2 == 0) goto L4f
                                long r5 = r2.getBetId()
                                com.softlabs.bet20.architecture.features.my_bets.domain.model.MyBetsDomainModel$MyBetsDomainModelBets r2 = r9.$from$inlined
                                long r7 = r2.getBetId()
                                int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                                if (r2 != 0) goto L4f
                                r4 = r3
                            L4f:
                                if (r4 == 0) goto L5a
                                r0.label = r3
                                java.lang.Object r10 = r11.emit(r10, r0)
                                if (r10 != r1) goto L5a
                                return r1
                            L5a:
                                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                                return r10
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                Iterator it2 = it;
                StateFlow stateIn = FlowKt.stateIn(new Flow<Float>() { // from class: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super Float> flowCollector, Continuation continuation) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                    }

                    /* compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2  reason: invalid class name */
                    /* loaded from: classes6.dex */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2", f = "MyBetsUseCase.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                        /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2$1  reason: invalid class name */
                        /* loaded from: classes6.dex */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L14
                                r0 = r6
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2$1 r0 = (com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r1 = r1 & r2
                                if (r1 == 0) goto L14
                                int r6 = r0.label
                                int r6 = r6 - r2
                                r0.label = r6
                                goto L19
                            L14:
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2$1 r0 = new com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1$2$1
                                r0.<init>(r6)
                            L19:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L32
                                if (r2 != r3) goto L2a
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L4d
                            L2a:
                                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                                r5.<init>(r6)
                                throw r5
                            L32:
                                kotlin.ResultKt.throwOnFailure(r6)
                                kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                                r2 = r0
                                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                                com.softlabs.socket.domain.model.payload.CashOutPayload r5 = (com.softlabs.socket.domain.model.payload.CashOutPayload) r5
                                if (r5 == 0) goto L43
                                java.lang.Float r5 = r5.getAmount()
                                goto L44
                            L43:
                                r5 = 0
                            L44:
                                r0.label = r3
                                java.lang.Object r5 = r6.emit(r5, r0)
                                if (r5 != r1) goto L4d
                                return r1
                            L4d:
                                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                                return r5
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, loadMyBetsPagingSource.getCoroutineScope(), SharingStarted.Companion.getEagerly(), myBetsDomainModelBets.getCashout().getAmount());
                MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(Boxing.boxBoolean(false));
                MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(myBetsDomainModelBets.getMyBetStatus());
                Flow<TeamsScores> flow2 = new Flow<TeamsScores>() { // from class: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2
                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector<? super TeamsScores> flowCollector, Continuation continuation) {
                        Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                    }

                    /* compiled from: Emitters.kt */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2  reason: invalid class name */
                    /* loaded from: classes6.dex */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* compiled from: Emitters.kt */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2", f = "MyBetsUseCase.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                        /* renamed from: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2$1  reason: invalid class name */
                        /* loaded from: classes6.dex */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector) {
                            this.$this_unsafeFlow = flowCollector;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                        /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                            /*
                                r11 = this;
                                boolean r0 = r13 instanceof com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L14
                                r0 = r13
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2$1 r0 = (com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r1 = r1 & r2
                                if (r1 == 0) goto L14
                                int r13 = r0.label
                                int r13 = r13 - r2
                                r0.label = r13
                                goto L19
                            L14:
                                com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2$1 r0 = new com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2$2$1
                                r0.<init>(r13)
                            L19:
                                java.lang.Object r13 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L32
                                if (r2 != r3) goto L2a
                                kotlin.ResultKt.throwOnFailure(r13)
                                goto L68
                            L2a:
                                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                                r12.<init>(r13)
                                throw r12
                            L32:
                                kotlin.ResultKt.throwOnFailure(r13)
                                kotlinx.coroutines.flow.FlowCollector r13 = r11.$this_unsafeFlow
                                r2 = r0
                                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                                com.softlabs.socket.domain.model.payload.SportStatusChangedPayload r12 = (com.softlabs.socket.domain.model.payload.SportStatusChangedPayload) r12
                                com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores r2 = new com.softlabs.bet20.architecture.features.my_bets.domain.map.TeamsScores
                                com.softlabs.network.model.response.sport_status.SportStatus r4 = r12.getStatus()
                                int r4 = r4.getTeam1Score()
                                java.lang.String r5 = java.lang.String.valueOf(r4)
                                com.softlabs.network.model.response.sport_status.SportStatus r12 = r12.getStatus()
                                int r12 = r12.getTeam2Score()
                                java.lang.String r6 = java.lang.String.valueOf(r12)
                                r7 = 0
                                r8 = 0
                                r9 = 12
                                r10 = 0
                                r4 = r2
                                r4.<init>(r5, r6, r7, r8, r9, r10)
                                r0.label = r3
                                java.lang.Object r12 = r13.emit(r2, r0)
                                if (r12 != r1) goto L68
                                return r1
                            L68:
                                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                                return r12
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.my_bets.domain.loadMyBets.LoadMyBetsPagingSource$load$2$invokeSuspend$lambda$3$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                };
                CoroutineScope coroutineScope = loadMyBetsPagingSource.getCoroutineScope();
                SharingStarted eagerly = SharingStarted.Companion.getEagerly();
                MyBetsTypeDomain myBetType2 = myBetsDomainModelBets.getMyBetType();
                ArrayList arrayList2 = arrayList;
                arrayList2.add(new MyBetViewState(betId, type, myBetType, myBetsMultiBetOverview, betText, dateText, event2, isFreeBet, cashout, currencyCode, relations, detail, isShareable, win, stateIn, MutableStateFlow, MutableStateFlow2, MutableStateFlow3, FlowKt.stateIn(flow2, coroutineScope, eagerly, myBetType2 != null ? myBetType2.getTeamsScores() : null), myBetsDomainModelBets.getRiskFreeBet()));
                arrayList = arrayList2;
                loadMyBetsPagingSource = loadMyBetsPagingSource;
                it = it2;
                i5 = 2;
                eventStatus = null;
            }
            ArrayList arrayList3 = arrayList;
            return new PagingSource.LoadResult.Page(arrayList3, null, arrayList3.isEmpty() ? null : Boxing.boxInt(i3 + 1));
        }
        throw new NoWhenBranchMatchedException();
    }
}
