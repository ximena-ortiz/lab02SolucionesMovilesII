package com.softlabs.socket.manager;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.core.domain.provider.BaseUrlProvider;
import com.softlabs.socket.SocketLifeCycleState;
import com.softlabs.socket.SocketMessage;
import com.softlabs.socket.SoftLabSocket;
import com.softlabs.socket.domain.events.SocketEvent;
import com.softlabs.socket.domain.model.BroadcastState;
import com.softlabs.socket.domain.model.payload.AccountBalanceChangedPayload;
import com.softlabs.socket.domain.model.payload.BasePayload;
import com.softlabs.socket.domain.model.payload.CashOutPayload;
import com.softlabs.socket.domain.model.payload.CouponStatusPayload;
import com.softlabs.socket.domain.model.payload.EventChangedPayload;
import com.softlabs.socket.domain.model.payload.OddsChangePayload;
import com.softlabs.socket.domain.model.payload.SportStatusChangedPayload;
import com.softlabs.socket.domain.model.payload.TipsPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: SocketManager.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\f\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016JE\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u001c\u0010\u0013\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00142\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0019J\u0011\u0010\u001a\u001a\u00020\u001bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rJ\b\u0010\u001c\u001a\u00020\u000fH\u0016J\u0010\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u0010\u0010(\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0012H\u0016J\u001e\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J \u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u00101\u001a\b\u0012\u0004\u0012\u0002020\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002040\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u001e\u00105\u001a\b\u0012\u0004\u0012\u0002060\b2\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\tH\u0016J\u000e\u00107\u001a\b\u0012\u0004\u0012\u00020\u001b0\bH\u0016J\u0010\u00108\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lcom/softlabs/socket/manager/SocketManagerImpl;", "Lcom/softlabs/socket/manager/SocketManager;", "environmentProvider", "Lcom/softlabs/core/domain/provider/BaseUrlProvider;", "socket", "Lcom/softlabs/socket/SoftLabSocket;", "(Lcom/softlabs/core/domain/provider/BaseUrlProvider;Lcom/softlabs/socket/SoftLabSocket;)V", "reloadAllFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getReloadAllFlow", "()Lkotlinx/coroutines/flow/Flow;", "checkConnecting", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeConnection", "", "connectSocket", "token", "", "tokenRefreshCallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "onNeedReconnect", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentSocketLifecycleState", "Lcom/softlabs/socket/SocketLifeCycleState;", "pauseConnection", "reconnectSocket", "subscribeEventChanged", "Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "channelName", "autoDispose", "subscribeEventStatusChanged", "Lcom/softlabs/socket/domain/events/SocketEvent;", "subscribeForBalanceChanged", "Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "subscribeForBroadcast", "Lcom/softlabs/socket/domain/model/BroadcastState;", "subscribeForChannel", "subscribeForCouponStatus", "Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "subscribeForMyBetCashOut", "Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "subscribeForOddsChange", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "subscribeForSportApiStatus", "Lcom/softlabs/socket/SocketMessage;", "subscribeForSportStatusChanged", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "subscribeForTips", "Lcom/softlabs/socket/domain/model/payload/TipsPayload;", "subscribeForUpdateBet", "Lcom/softlabs/socket/domain/model/payload/BasePayload;", "subscribeOnSocketLifecycleStateChanges", "unsubscribeChannel", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SocketManagerImpl implements SocketManager {
    private final BaseUrlProvider environmentProvider;
    private final SoftLabSocket socket;

    public SocketManagerImpl(BaseUrlProvider environmentProvider, SoftLabSocket socket) {
        Intrinsics.checkNotNullParameter(environmentProvider, "environmentProvider");
        Intrinsics.checkNotNullParameter(socket, "socket");
        this.environmentProvider = environmentProvider;
        this.socket = socket;
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<Boolean> getReloadAllFlow() {
        return this.socket.getReloadAllFlow();
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Object connectSocket(String str, Function1<? super Continuation<? super String>, ? extends Object> function1, Function0<Unit> function0, Continuation<? super Unit> continuation) {
        SoftLabSocket softLabSocket = this.socket;
        String url = this.environmentProvider.getUrl();
        softLabSocket.connectSocket(url + "/connection/websocket?format=protobuf", str, function1, function0);
        return Unit.INSTANCE;
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public void reconnectSocket(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.socket.reconnectSocket(token);
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public void closeConnection() {
        this.socket.closeConnection();
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public void pauseConnection() {
        this.socket.pauseConnection();
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Object checkConnecting(Continuation<? super Boolean> continuation) {
        return this.socket.checkConnecting(continuation);
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Object getCurrentSocketLifecycleState(Continuation<? super SocketLifeCycleState> continuation) {
        return this.socket.getCurrentSocketState(continuation);
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<SocketLifeCycleState> subscribeOnSocketLifecycleStateChanges() {
        return this.socket.subscribeOnSocketStateChanges();
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public void subscribeForChannel(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.socket.subscribeOnChannel(channelName);
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public void unsubscribeChannel(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        this.socket.disposeChannel(channelName);
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<SocketMessage> subscribeForSportApiStatus(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForSportApiStatus(channelName, CollectionsKt.listOf((Object[]) new SocketEvent[]{SocketEvent.FEED_IS_UP, SocketEvent.FEED_IS_DOWN, SocketEvent.LIVE_ODDS_ENABLED, SocketEvent.LIVE_ODDS_DISABLED, SocketEvent.LIVE_BETS_ENABLED, SocketEvent.LIVE_BETS_DISABLED})), new SocketManagerImpl$subscribeForSportApiStatus$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForSportApiStatus$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<OddsChangePayload> subscribeForOddsChange(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.ODDS_CHANGE, OddsChangePayload.class), new SocketManagerImpl$subscribeForOddsChange$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForOddsChange$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<SportStatusChangedPayload> subscribeForSportStatusChanged(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.EVENT_SPORT_STATUS_CHANGED, SportStatusChangedPayload.class), new SocketManagerImpl$subscribeForSportStatusChanged$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForSportStatusChanged$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<SocketEvent> subscribeEventStatusChanged(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        final Flow<SocketMessage> subscribeForEvents = this.socket.subscribeForEvents(channelName, CollectionsKt.listOf((Object[]) new SocketEvent[]{SocketEvent.EVENT_CLOSED, SocketEvent.EVENT_ENDED, SocketEvent.EVENT_STOPPED, SocketEvent.EVENT_START_LIVE}));
        return FlowKt.m9235catch(FlowKt.onCompletion(new Flow<SocketEvent>() { // from class: com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SocketEvent> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }

            /* compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            /* renamed from: com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes6.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2", f = "SocketManager.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                /* renamed from: com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2$1  reason: invalid class name */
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
                        boolean r0 = r6 instanceof com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2$1 r0 = (com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.label
                        int r6 = r6 - r2
                        r0.label = r6
                        goto L19
                    L14:
                        com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2$1 r0 = new com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4f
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
                        com.softlabs.socket.SocketMessage r5 = (com.softlabs.socket.SocketMessage) r5
                        if (r5 == 0) goto L44
                        com.softlabs.socket.domain.events.SocketEvent r5 = r5.getEvent()
                        if (r5 != 0) goto L46
                    L44:
                        com.softlabs.socket.domain.events.SocketEvent r5 = com.softlabs.socket.domain.events.SocketEvent.UNKNOWN
                    L46:
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4f
                        return r1
                    L4f:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.softlabs.socket.manager.SocketManagerImpl$subscribeEventStatusChanged$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }
        }, new SocketManagerImpl$subscribeEventStatusChanged$2(z, this, channelName, null)), new SocketManagerImpl$subscribeEventStatusChanged$3(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<CouponStatusPayload> subscribeForCouponStatus(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.COUPON_STATUS, CouponStatusPayload.class), new SocketManagerImpl$subscribeForCouponStatus$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForCouponStatus$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<AccountBalanceChangedPayload> subscribeForBalanceChanged(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.ACCOUNT_BALANCE_CHANGED, AccountBalanceChangedPayload.class), new SocketManagerImpl$subscribeForBalanceChanged$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForBalanceChanged$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<CashOutPayload> subscribeForMyBetCashOut(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.CASHOUT_CHANGE, CashOutPayload.class), new SocketManagerImpl$subscribeForMyBetCashOut$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForMyBetCashOut$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<EventChangedPayload> subscribeEventChanged(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvent(channelName, SocketEvent.EVENT_CHANGED, EventChangedPayload.class), new SocketManagerImpl$subscribeEventChanged$1(z, this, channelName, null)), new SocketManagerImpl$subscribeEventChanged$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<BasePayload> subscribeForUpdateBet(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvents(channelName, CollectionsKt.listOf((Object[]) new SocketEvent[]{SocketEvent.BET_CANCEL, SocketEvent.ROLLBACK_BET_CANCEL, SocketEvent.BET_SETTLEMENT}), BasePayload.class), new SocketManagerImpl$subscribeForUpdateBet$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForUpdateBet$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<TipsPayload> subscribeForTips(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEvents(channelName, CollectionsKt.listOf((Object[]) new SocketEvent[]{SocketEvent.EVENT_TIPS_ADDED, SocketEvent.EVENT_TIPS_CHANGED, SocketEvent.EVENT_TIPS_TRANSLATION_CHANGED}), TipsPayload.class), new SocketManagerImpl$subscribeForTips$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForTips$2(null));
    }

    @Override // com.softlabs.socket.manager.SocketManager
    public Flow<BroadcastState> subscribeForBroadcast(String channelName, boolean z) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return FlowKt.m9235catch(FlowKt.onCompletion(this.socket.subscribeForEventsBroadcast(channelName, CollectionsKt.listOf((Object[]) new SocketEvent[]{SocketEvent.EVENT_BROADCAST_ADDED, SocketEvent.EVENT_BROADCAST_UPDATED, SocketEvent.EVENT_BROADCAST_ENABLED, SocketEvent.EVENT_BROADCAST_DISABLED, SocketEvent.EVENT_BROADCAST_REMOVED})), new SocketManagerImpl$subscribeForBroadcast$1(z, this, channelName, null)), new SocketManagerImpl$subscribeForBroadcast$2(null));
    }
}
