package com.softlabs.socket.manager;

import com.softlabs.socket.SocketLifeCycleState;
import com.softlabs.socket.SocketMessage;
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
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
/* compiled from: SocketManager.kt */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0007\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH&JE\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u001c\u0010\u000e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u0011\u0010\u0014\u001a\u00020\u0015H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\b\u0010\u0016\u001a\u00020\nH&J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH&J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J \u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\rH&J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J \u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00032\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0004H&J\u000e\u00101\u001a\b\u0012\u0004\u0012\u00020\u00150\u0003H&J\u0010\u00102\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/softlabs/socket/manager/SocketManager;", "", "reloadAllFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getReloadAllFlow", "()Lkotlinx/coroutines/flow/Flow;", "checkConnecting", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeConnection", "", "connectSocket", "token", "", "tokenRefreshCallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onNeedReconnect", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentSocketLifecycleState", "Lcom/softlabs/socket/SocketLifeCycleState;", "pauseConnection", "reconnectSocket", "subscribeEventChanged", "Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "channelName", "autoDispose", "subscribeEventStatusChanged", "Lcom/softlabs/socket/domain/events/SocketEvent;", "subscribeForBalanceChanged", "Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "subscribeForBroadcast", "Lcom/softlabs/socket/domain/model/BroadcastState;", "subscribeForChannel", "subscribeForCouponStatus", "Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "subscribeForMyBetCashOut", "Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "subscribeForOddsChange", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "subscribeForSportApiStatus", "Lcom/softlabs/socket/SocketMessage;", "subscribeForSportStatusChanged", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "subscribeForTips", "Lcom/softlabs/socket/domain/model/payload/TipsPayload;", "subscribeForUpdateBet", "Lcom/softlabs/socket/domain/model/payload/BasePayload;", "subscribeOnSocketLifecycleStateChanges", "unsubscribeChannel", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SocketManager {
    Object checkConnecting(Continuation<? super Boolean> continuation);

    void closeConnection();

    Object connectSocket(String str, Function1<? super Continuation<? super String>, ? extends Object> function1, Function0<Unit> function0, Continuation<? super Unit> continuation);

    Object getCurrentSocketLifecycleState(Continuation<? super SocketLifeCycleState> continuation);

    Flow<Boolean> getReloadAllFlow();

    void pauseConnection();

    void reconnectSocket(String str);

    Flow<EventChangedPayload> subscribeEventChanged(String str, boolean z);

    Flow<SocketEvent> subscribeEventStatusChanged(String str, boolean z);

    Flow<AccountBalanceChangedPayload> subscribeForBalanceChanged(String str, boolean z);

    Flow<BroadcastState> subscribeForBroadcast(String str, boolean z);

    void subscribeForChannel(String str);

    Flow<CouponStatusPayload> subscribeForCouponStatus(String str, boolean z);

    Flow<CashOutPayload> subscribeForMyBetCashOut(String str, boolean z);

    Flow<OddsChangePayload> subscribeForOddsChange(String str, boolean z);

    Flow<SocketMessage> subscribeForSportApiStatus(String str, boolean z);

    Flow<SportStatusChangedPayload> subscribeForSportStatusChanged(String str, boolean z);

    Flow<TipsPayload> subscribeForTips(String str, boolean z);

    Flow<BasePayload> subscribeForUpdateBet(String str, boolean z);

    Flow<SocketLifeCycleState> subscribeOnSocketLifecycleStateChanges();

    void unsubscribeChannel(String str);
}
