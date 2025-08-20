package com.softlabs.bet20.architecture.core.socket;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.coroutines.RootCoroutineScope;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.socket.SocketDataStore;
import com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.model.response.events.EventStatus;
import com.softlabs.socket.SocketChannelType;
import com.softlabs.socket.SocketMessage;
import com.softlabs.socket.domain.events.SocketEvent;
import com.softlabs.socket.domain.model.BroadcastState;
import com.softlabs.socket.domain.model.SportApiStatus;
import com.softlabs.socket.domain.model.SportsBookSocketEvents;
import com.softlabs.socket.domain.model.payload.AccountBalanceChangedPayload;
import com.softlabs.socket.domain.model.payload.BasePayload;
import com.softlabs.socket.domain.model.payload.CashOutPayload;
import com.softlabs.socket.domain.model.payload.CouponStatusPayload;
import com.softlabs.socket.domain.model.payload.EventChangedPayload;
import com.softlabs.socket.domain.model.payload.EventStatusData;
import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import com.softlabs.socket.domain.model.payload.TipsPayload;
import com.softlabs.socket.logger.SocketLogger;
import com.softlabs.socket.manager.SocketManager;
import io.sentry.android.okhttp.SentryOkHttpEventListener;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import timber.log.Timber;
/* compiled from: SocketDataStore.kt */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0011\u0010 \u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\"J\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020!H\u0016J\b\u0010*\u001a\u00020!H\u0016J\u0010\u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020\u001cH\u0016J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J&\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u00101\u001a\u00020\u001cH\u0016J\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00122\u0006\u00104\u001a\u00020&H\u0016J \u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0016\u00107\u001a\b\u0012\u0004\u0012\u0002080\u00122\u0006\u00104\u001a\u00020&H\u0016J\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00122\u0006\u00104\u001a\u00020&H\u0016J&\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u00101\u001a\u00020\u001cH\u0016J\u0018\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\u00122\u0006\u00101\u001a\u00020\u001cH\u0016J \u0010?\u001a\u00020@2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u00101\u001a\u00020\u001cH\u0016J&\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u00101\u001a\u00020\u001cH\u0016J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\u00122\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010G\u001a\u00020!H\u0002J\u0010\u0010H\u001a\u00020!2\u0006\u0010I\u001a\u00020$H\u0016J\u0018\u0010J\u001a\u00020!2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0015\u0010K\u001a\u00020!*\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010LR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0014R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006M"}, d2 = {"Lcom/softlabs/bet20/architecture/core/socket/SocketDataStoreImpl;", "Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "socketManager", "Lcom/softlabs/socket/manager/SocketManager;", "socketLogger", "Lcom/softlabs/socket/logger/SocketLogger;", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/socket/manager/SocketManager;Lcom/softlabs/socket/logger/SocketLogger;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "_apiStatusFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/socket/domain/model/SportApiStatus;", "apiStatus", "getApiStatus", "()Lcom/softlabs/socket/domain/model/SportApiStatus;", "apiStatusFlow", "Lkotlinx/coroutines/flow/Flow;", "getApiStatusFlow", "()Lkotlinx/coroutines/flow/Flow;", "coroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "getCoroutineScope", "()Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "jobDuringConnection", "Lkotlinx/coroutines/Job;", "reloadAllFlow", "", "getReloadAllFlow", "repository", "Lcom/softlabs/bet20/architecture/core/sse/data/WebSocketRepository;", "createAndConnectSocket", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSportBookEventChannel", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "pauseConnection", "reconnectSocket", "restartConnection", "withDelay", "subscribeEventChanged", "Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "subscribeEventStatusChanged", "Lcom/softlabs/socket/domain/model/payload/EventStatusData;", "autoDispose", "subscribeForBalanceChanged", "Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "userId", "subscribeForBroadcast", "Lcom/softlabs/socket/domain/model/BroadcastState;", "subscribeForCouponStatus", "Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "subscribeForMyBetCashOut", "Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "subscribeForOddsChange", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "subscribeForSportApiStatus", "Lcom/softlabs/socket/SocketMessage;", "subscribeForSportBookAllEvents", "Lcom/softlabs/socket/domain/model/SportsBookSocketEvents;", "subscribeForSportStatusChanged", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "subscribeForTips", "Lcom/softlabs/socket/domain/model/payload/TipsPayload;", "subscribeForUpdateBet", "Lcom/softlabs/socket/domain/model/payload/BasePayload;", "subscribeSportApiStatus", "unsubscribeChannel", "channelName", "unsubscribeSportBookEvents", SentryOkHttpEventListener.CONNECT_EVENT, "(Lcom/softlabs/socket/manager/SocketManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SocketDataStoreImpl implements SocketDataStore {
    public static final int $stable = 8;
    private final MutableStateFlow<SportApiStatus> _apiStatusFlow;
    private final RootCoroutineScope coroutineScope;
    private Job jobDuringConnection;
    private final WebSocketRepository repository;
    private final SocketLogger socketLogger;
    private final SocketManager socketManager;

    /* compiled from: SocketDataStore.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SocketEvent.values().length];
            try {
                iArr[SocketEvent.EVENT_CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocketEvent.EVENT_ENDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocketEvent.EVENT_STOPPED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SocketEvent.EVENT_START_LIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SocketDataStoreImpl(SocketManager socketManager, SocketLogger socketLogger, UserAlreadyLoggedInManager userAlreadyLoggedInManager, AppDispatchers dispatchers) {
        Intrinsics.checkNotNullParameter(socketManager, "socketManager");
        Intrinsics.checkNotNullParameter(socketLogger, "socketLogger");
        Intrinsics.checkNotNullParameter(userAlreadyLoggedInManager, "userAlreadyLoggedInManager");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.socketManager = socketManager;
        this.socketLogger = socketLogger;
        this.repository = new WebSocketRepository(userAlreadyLoggedInManager);
        this._apiStatusFlow = StateFlowKt.MutableStateFlow(new SportApiStatus(1, 1, 1));
        Intrinsics.checkNotNullExpressionValue("SocketDataStoreImpl", "getSimpleName(...)");
        this.coroutineScope = new RootCoroutineScope("SocketDataStoreImpl", dispatchers, new Function1<Throwable, Unit>() { // from class: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$coroutineScope$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Timber.Forest.e(ExceptionsKt.stackTraceToString(it), it);
            }
        });
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<SportApiStatus> getApiStatusFlow() {
        return FlowKt.filterNotNull(this._apiStatusFlow);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<Boolean> getReloadAllFlow() {
        return this.socketManager.getReloadAllFlow();
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public SportApiStatus getApiStatus() {
        return this._apiStatusFlow.getValue();
    }

    public final RootCoroutineScope getCoroutineScope() {
        return this.coroutineScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0079 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createAndConnectSocket(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$createAndConnectSocket$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$createAndConnectSocket$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$createAndConnectSocket$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$createAndConnectSocket$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$createAndConnectSocket$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4a
            if (r2 == r5) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            kotlin.ResultKt.throwOnFailure(r7)
            goto L86
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl r2 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7a
        L40:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl r2 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl) r2
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L48
            goto L60
        L48:
            r7 = move-exception
            goto L66
        L4a:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.socket.manager.SocketManager r7 = r6.socketManager     // Catch: java.lang.Exception -> L64
            r7.pauseConnection()     // Catch: java.lang.Exception -> L64
            com.softlabs.socket.manager.SocketManager r7 = r6.socketManager     // Catch: java.lang.Exception -> L64
            r0.L$0 = r6     // Catch: java.lang.Exception -> L64
            r0.label = r5     // Catch: java.lang.Exception -> L64
            java.lang.Object r7 = r6.connect(r7, r0)     // Catch: java.lang.Exception -> L64
            if (r7 != r1) goto L5f
            return r1
        L5f:
            r2 = r6
        L60:
            r2.subscribeSportApiStatus()     // Catch: java.lang.Exception -> L48
            goto L86
        L64:
            r7 = move-exception
            r2 = r6
        L66:
            timber.log.Timber$Forest r5 = timber.log.Timber.Forest
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            r5.e(r7)
            r0.L$0 = r2
            r0.label = r4
            r4 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r0)
            if (r7 != r1) goto L7a
            return r1
        L7a:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = r2.createAndConnectSocket(r0)
            if (r7 != r1) goto L86
            return r1
        L86:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl.createAndConnectSocket(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object connect(com.softlabs.socket.manager.SocketManager r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$1
            r0.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L76
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            java.lang.Object r8 = r0.L$1
            com.softlabs.socket.manager.SocketManager r8 = (com.softlabs.socket.manager.SocketManager) r8
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl r2 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L54
        L41:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.bet20.architecture.core.sse.data.WebSocketRepository r9 = r7.repository
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r4
            java.lang.Object r9 = r9.getToken(r0)
            if (r9 != r1) goto L53
            return r1
        L53:
            r2 = r7
        L54:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L5a
            java.lang.String r9 = ""
        L5a:
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$tokenRefreshCallback$1 r4 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$tokenRefreshCallback$1
            r5 = 0
            r4.<init>(r2, r5)
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$2 r6 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$connect$2
            r6.<init>()
            kotlin.jvm.functions.Function0 r6 = (kotlin.jvm.functions.Function0) r6
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r8 = r8.connectSocket(r9, r4, r6, r0)
            if (r8 != r1) goto L76
            return r1
        L76:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl.connect(com.softlabs.socket.manager.SocketManager, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public void restartConnection(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new SocketDataStoreImpl$restartConnection$1(z, this, null), 3, null);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public void reconnectSocket() {
        Job launch$default;
        Job job = this.jobDuringConnection;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        launch$default = BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new SocketDataStoreImpl$reconnectSocket$1(this, null), 3, null);
        this.jobDuringConnection = launch$default;
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public void pauseConnection() {
        Job job = this.jobDuringConnection;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.socketManager.pauseConnection();
    }

    private final void subscribeSportApiStatus() {
        FlowKt.launchIn(FlowKt.onEach(SocketDataStore.DefaultImpls.subscribeForSportApiStatus$default(this, false, 1, null), new SocketDataStoreImpl$subscribeSportApiStatus$1(this, null)), this.coroutineScope);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<SocketMessage> subscribeForSportApiStatus(boolean z) {
        String id = SocketChannelType.SPORTS_BOOK.getId();
        this.socketManager.subscribeForChannel(id);
        return this.socketManager.subscribeForSportApiStatus(id, z);
    }

    private final String getSportBookEventChannel(long j, int i) {
        String id;
        if (i == 0) {
            id = SocketChannelType.SB_EVENTS.getId();
        } else if (i == 1) {
            id = SocketChannelType.SB_LEAGUES.getId();
        } else if (i == 2) {
            id = SocketChannelType.SB_SEASONS.getId();
        } else if (i == 3) {
            id = SocketChannelType.SB_STAGES.getId();
        } else {
            throw new Exception("eventType cannot be mapped to a channel");
        }
        return id + j;
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public void unsubscribeSportBookEvents(long j, int i) {
        this.socketManager.unsubscribeChannel(getSportBookEventChannel(j, i));
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public void unsubscribeChannel(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.socketManager.unsubscribeChannel(channelName);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<TipsPayload> subscribeForTips(long j, int i) {
        return this.socketManager.subscribeForTips(getSportBookEventChannel(j, i), true);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<BroadcastState> subscribeForBroadcast(long j, int i) {
        return this.socketManager.subscribeForBroadcast(getSportBookEventChannel(j, i), true);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public SportsBookSocketEvents subscribeForSportBookAllEvents(final long j, final int i, boolean z) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        Flow<OddsChangePayload> subscribeForOddsChange = this.socketManager.subscribeForOddsChange(sportBookEventChannel, z);
        Flow<SportStatusChangedPayload> subscribeForSportStatusChanged = this.socketManager.subscribeForSportStatusChanged(sportBookEventChannel, z);
        final Flow<SocketEvent> subscribeEventStatusChanged = this.socketManager.subscribeEventStatusChanged(sportBookEventChannel, z);
        final Flow<EventStatus> flow = new Flow<EventStatus>() { // from class: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventStatus> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2", f = "SocketDataStore.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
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
                        boolean r0 = r6 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L66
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
                        com.softlabs.socket.domain.events.SocketEvent r5 = (com.softlabs.socket.domain.events.SocketEvent) r5
                        int[] r2 = com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl.WhenMappings.$EnumSwitchMapping$0
                        int r5 = r5.ordinal()
                        r5 = r2[r5]
                        if (r5 == r3) goto L5b
                        r2 = 2
                        if (r5 == r2) goto L58
                        r2 = 3
                        if (r5 == r2) goto L55
                        r2 = 4
                        if (r5 == r2) goto L52
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.UNDEFINED
                        goto L5d
                    L52:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.ONLINE
                        goto L5d
                    L55:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.STOPPED
                        goto L5d
                    L58:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.ENDED
                        goto L5d
                    L5b:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.CLOSED
                    L5d:
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L66
                        return r1
                    L66:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        return new SportsBookSocketEvents(sportBookEventChannel, subscribeForOddsChange, subscribeForSportStatusChanged, new Flow<EventStatusData>() { // from class: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventStatusData> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, j, i), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ long $eventId$inlined;
                final /* synthetic */ int $eventType$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2", f = "SocketDataStore.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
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

                public AnonymousClass2(FlowCollector flowCollector, long j, int i) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$eventId$inlined = j;
                    this.$eventType$inlined = i;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r9
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r9 = r0.label
                        int r9 = r9 - r2
                        r0.label = r9
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2$2$1
                        r0.<init>(r9)
                    L19:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L4e
                    L2a:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L32:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        com.softlabs.network.model.response.events.EventStatus r8 = (com.softlabs.network.model.response.events.EventStatus) r8
                        com.softlabs.socket.domain.model.payload.EventStatusData r2 = new com.softlabs.socket.domain.model.payload.EventStatusData
                        long r4 = r7.$eventId$inlined
                        int r6 = r7.$eventType$inlined
                        r2.<init>(r4, r8, r6)
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r2, r0)
                        if (r8 != r1) goto L4e
                        return r1
                    L4e:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeForSportBookAllEvents$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, this.socketManager.subscribeEventChanged(sportBookEventChannel, z), this.socketManager.subscribeForUpdateBet(sportBookEventChannel, z));
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<OddsChangePayload> subscribeForOddsChange(long j, int i, boolean z) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        return this.socketManager.subscribeForOddsChange(sportBookEventChannel, z);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<SportStatusChangedPayload> subscribeForSportStatusChanged(long j, int i, boolean z) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        return this.socketManager.subscribeForSportStatusChanged(sportBookEventChannel, z);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<EventStatusData> subscribeEventStatusChanged(final long j, final int i, boolean z) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        final Flow<SocketEvent> subscribeEventStatusChanged = this.socketManager.subscribeEventStatusChanged(sportBookEventChannel, z);
        final Flow<EventStatus> flow = new Flow<EventStatus>() { // from class: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventStatus> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2", f = "SocketDataStore.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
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
                        boolean r0 = r6 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L66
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
                        com.softlabs.socket.domain.events.SocketEvent r5 = (com.softlabs.socket.domain.events.SocketEvent) r5
                        int[] r2 = com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl.WhenMappings.$EnumSwitchMapping$0
                        int r5 = r5.ordinal()
                        r5 = r2[r5]
                        if (r5 == r3) goto L5b
                        r2 = 2
                        if (r5 == r2) goto L58
                        r2 = 3
                        if (r5 == r2) goto L55
                        r2 = 4
                        if (r5 == r2) goto L52
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.UNDEFINED
                        goto L5d
                    L52:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.ONLINE
                        goto L5d
                    L55:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.STOPPED
                        goto L5d
                    L58:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.ENDED
                        goto L5d
                    L5b:
                        com.softlabs.network.model.response.events.EventStatus r5 = com.softlabs.network.model.response.events.EventStatus.CLOSED
                    L5d:
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L66
                        return r1
                    L66:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
        return new Flow<EventStatusData>() { // from class: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super EventStatusData> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, j, i), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ long $eventId$inlined;
                final /* synthetic */ int $eventType$inlined;
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2", f = "SocketDataStore.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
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

                public AnonymousClass2(FlowCollector flowCollector, long j, int i) {
                    this.$this_unsafeFlow = flowCollector;
                    this.$eventId$inlined = j;
                    this.$eventType$inlined = i;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r9
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2$1 r0 = (com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r9 = r0.label
                        int r9 = r9 - r2
                        r0.label = r9
                        goto L19
                    L14:
                        com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2$1 r0 = new com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2$2$1
                        r0.<init>(r9)
                    L19:
                        java.lang.Object r9 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r9)
                        goto L4e
                    L2a:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L32:
                        kotlin.ResultKt.throwOnFailure(r9)
                        kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        com.softlabs.network.model.response.events.EventStatus r8 = (com.softlabs.network.model.response.events.EventStatus) r8
                        com.softlabs.socket.domain.model.payload.EventStatusData r2 = new com.softlabs.socket.domain.model.payload.EventStatusData
                        long r4 = r7.$eventId$inlined
                        int r6 = r7.$eventType$inlined
                        r2.<init>(r4, r8, r6)
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r2, r0)
                        if (r8 != r1) goto L4e
                        return r1
                    L4e:
                        kotlin.Unit r8 = kotlin.Unit.INSTANCE
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.socket.SocketDataStoreImpl$subscribeEventStatusChanged$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        };
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<EventChangedPayload> subscribeEventChanged(long j, int i) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        return this.socketManager.subscribeEventChanged(sportBookEventChannel, true);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<CouponStatusPayload> subscribeForCouponStatus(long j) {
        String str = SocketChannelType.USER_COMMON.getId() + j;
        this.socketManager.subscribeForChannel(str);
        return this.socketManager.subscribeForCouponStatus(str, true);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<CashOutPayload> subscribeForMyBetCashOut(long j) {
        String str = SocketChannelType.USER_MY_BETS_CASH_OUT.getId() + j;
        this.socketManager.subscribeForChannel(str);
        return this.socketManager.subscribeForMyBetCashOut(str, false);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<BasePayload> subscribeForUpdateBet(long j, int i) {
        String sportBookEventChannel = getSportBookEventChannel(j, i);
        this.socketManager.subscribeForChannel(sportBookEventChannel);
        return this.socketManager.subscribeForUpdateBet(sportBookEventChannel, true);
    }

    @Override // com.softlabs.bet20.architecture.core.socket.SocketDataStore
    public Flow<AccountBalanceChangedPayload> subscribeForBalanceChanged(long j) {
        String str = SocketChannelType.USER_COMMON.getId() + j;
        this.socketManager.subscribeForChannel(str);
        return this.socketManager.subscribeForBalanceChanged(str, true);
    }
}
