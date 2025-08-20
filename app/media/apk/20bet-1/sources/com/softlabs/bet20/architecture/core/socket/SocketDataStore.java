package com.softlabs.bet20.architecture.core.socket;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.socket.SocketMessage;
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
import kotlin.Metadata;
import kotlinx.coroutines.flow.Flow;
/* compiled from: SocketDataStore.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u000eH&J\u0012\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000bH&J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u000bH&J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00072\u0006\u0010\u001d\u001a\u00020\u0015H&J \u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00072\u0006\u0010\u001d\u001a\u00020\u0015H&J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00072\u0006\u0010\u001d\u001a\u00020\u0015H&J(\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u000bH&J\u001a\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u000bH&J\"\u0010(\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u000bH&J(\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u000bH&J\u001e\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u000202H&J\u0018\u00103\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\t¨\u00064"}, d2 = {"Lcom/softlabs/bet20/architecture/core/socket/SocketDataStore;", "", "apiStatus", "Lcom/softlabs/socket/domain/model/SportApiStatus;", "getApiStatus", "()Lcom/softlabs/socket/domain/model/SportApiStatus;", "apiStatusFlow", "Lkotlinx/coroutines/flow/Flow;", "getApiStatusFlow", "()Lkotlinx/coroutines/flow/Flow;", "reloadAllFlow", "", "getReloadAllFlow", "pauseConnection", "", "reconnectSocket", "restartConnection", "withDelay", "subscribeEventChanged", "Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "subscribeEventStatusChanged", "Lcom/softlabs/socket/domain/model/payload/EventStatusData;", "autoDispose", "subscribeForBalanceChanged", "Lcom/softlabs/socket/domain/model/payload/AccountBalanceChangedPayload;", "userId", "subscribeForBroadcast", "Lcom/softlabs/socket/domain/model/BroadcastState;", "subscribeForCouponStatus", "Lcom/softlabs/socket/domain/model/payload/CouponStatusPayload;", "subscribeForMyBetCashOut", "Lcom/softlabs/socket/domain/model/payload/CashOutPayload;", "subscribeForOddsChange", "Lcom/softlabs/socket/domain/model/payload/OddsChangePayload;", "subscribeForSportApiStatus", "Lcom/softlabs/socket/SocketMessage;", "subscribeForSportBookAllEvents", "Lcom/softlabs/socket/domain/model/SportsBookSocketEvents;", "subscribeForSportStatusChanged", "Lcom/softlabs/socket/domain/model/payload/SportStatusChangedPayload;", "subscribeForTips", "Lcom/softlabs/socket/domain/model/payload/TipsPayload;", "subscribeForUpdateBet", "Lcom/softlabs/socket/domain/model/payload/BasePayload;", "unsubscribeChannel", "channelName", "", "unsubscribeSportBookEvents", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface SocketDataStore {
    SportApiStatus getApiStatus();

    Flow<SportApiStatus> getApiStatusFlow();

    Flow<Boolean> getReloadAllFlow();

    void pauseConnection();

    void reconnectSocket();

    void restartConnection(boolean z);

    Flow<EventChangedPayload> subscribeEventChanged(long j, int i);

    Flow<EventStatusData> subscribeEventStatusChanged(long j, int i, boolean z);

    Flow<AccountBalanceChangedPayload> subscribeForBalanceChanged(long j);

    Flow<BroadcastState> subscribeForBroadcast(long j, int i);

    Flow<CouponStatusPayload> subscribeForCouponStatus(long j);

    Flow<CashOutPayload> subscribeForMyBetCashOut(long j);

    Flow<OddsChangePayload> subscribeForOddsChange(long j, int i, boolean z);

    Flow<SocketMessage> subscribeForSportApiStatus(boolean z);

    SportsBookSocketEvents subscribeForSportBookAllEvents(long j, int i, boolean z);

    Flow<SportStatusChangedPayload> subscribeForSportStatusChanged(long j, int i, boolean z);

    Flow<TipsPayload> subscribeForTips(long j, int i);

    Flow<BasePayload> subscribeForUpdateBet(long j, int i);

    void unsubscribeChannel(String str);

    void unsubscribeSportBookEvents(long j, int i);

    /* compiled from: SocketDataStore.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ void restartConnection$default(SocketDataStore socketDataStore, boolean z, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: restartConnection");
            }
            if ((i & 1) != 0) {
                z = false;
            }
            socketDataStore.restartConnection(z);
        }

        public static /* synthetic */ Flow subscribeForSportApiStatus$default(SocketDataStore socketDataStore, boolean z, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    z = true;
                }
                return socketDataStore.subscribeForSportApiStatus(z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeForSportApiStatus");
        }

        public static /* synthetic */ SportsBookSocketEvents subscribeForSportBookAllEvents$default(SocketDataStore socketDataStore, long j, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    z = false;
                }
                return socketDataStore.subscribeForSportBookAllEvents(j, i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeForSportBookAllEvents");
        }

        public static /* synthetic */ Flow subscribeForOddsChange$default(SocketDataStore socketDataStore, long j, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    z = false;
                }
                return socketDataStore.subscribeForOddsChange(j, i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeForOddsChange");
        }

        public static /* synthetic */ Flow subscribeForSportStatusChanged$default(SocketDataStore socketDataStore, long j, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    z = false;
                }
                return socketDataStore.subscribeForSportStatusChanged(j, i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeForSportStatusChanged");
        }

        public static /* synthetic */ Flow subscribeEventStatusChanged$default(SocketDataStore socketDataStore, long j, int i, boolean z, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    z = false;
                }
                return socketDataStore.subscribeEventStatusChanged(j, i, z);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: subscribeEventStatusChanged");
        }
    }
}
