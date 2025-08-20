package com.softlabs.socket;

import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.softlabs.socket.domain.events.SocketEvent;
import com.softlabs.socket.domain.model.BroadcastState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;
/* compiled from: SoftLabSocket.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0007\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH&JL\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u001c\u0010\u000f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H&ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH&J\u0011\u0010\u0017\u001a\u00020\u0018H¦@ø\u0001\u0000¢\u0006\u0002\u0010\bJ\b\u0010\u0019\u001a\u00020\nH&J\u0010\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH&J*\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0003\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001c0 H&J2\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0003\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001c0 H&J&\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00032\u0006\u0010\u0016\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$H&J8\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u001c0\u0003\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0016\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u001c0 H&J$\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\u0006\u0010\u0016\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$H&J&\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u00032\u0006\u0010\u0016\u001a\u00020\r2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0$H&J\u0010\u0010(\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH&J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180\u0003H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Lcom/softlabs/socket/SoftLabSocket;", "", "reloadAllFlow", "Lkotlinx/coroutines/flow/Flow;", "", "getReloadAllFlow", "()Lkotlinx/coroutines/flow/Flow;", "checkConnecting", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "closeConnection", "", "connectSocket", "endpoint", "", "token", "tokenRefreshCallback", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "onNeedReconnect", "Lkotlin/Function0;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "disposeChannel", "channelName", "getCurrentSocketState", "Lcom/softlabs/socket/SocketLifeCycleState;", "pauseConnection", "reconnectSocket", "subscribeForEvent", ExifInterface.GPS_DIRECTION_TRUE, NotificationCompat.CATEGORY_EVENT, "Lcom/softlabs/socket/domain/events/SocketEvent;", "clazz", "Ljava/lang/Class;", "subscribeForEvents", "Lcom/softlabs/socket/SocketMessage;", "events", "", "subscribeForEventsBroadcast", "Lcom/softlabs/socket/domain/model/BroadcastState;", "subscribeForSportApiStatus", "subscribeOnChannel", "subscribeOnSocketStateChanges", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface SoftLabSocket {
    Object checkConnecting(Continuation<? super Boolean> continuation);

    void closeConnection();

    void connectSocket(String str, String str2, Function1<? super Continuation<? super String>, ? extends Object> function1, Function0<Unit> function0);

    void disposeChannel(String str);

    Object getCurrentSocketState(Continuation<? super SocketLifeCycleState> continuation);

    Flow<Boolean> getReloadAllFlow();

    void pauseConnection();

    void reconnectSocket(String str);

    <T> Flow<T> subscribeForEvent(SocketEvent socketEvent, Class<T> cls);

    <T> Flow<T> subscribeForEvent(String str, SocketEvent socketEvent, Class<T> cls);

    Flow<SocketMessage> subscribeForEvents(String str, List<? extends SocketEvent> list);

    <T> Flow<T> subscribeForEvents(String str, List<? extends SocketEvent> list, Class<T> cls);

    Flow<BroadcastState> subscribeForEventsBroadcast(String str, List<? extends SocketEvent> list);

    Flow<SocketMessage> subscribeForSportApiStatus(String str, List<? extends SocketEvent> list);

    void subscribeOnChannel(String str);

    Flow<SocketLifeCycleState> subscribeOnSocketStateChanges();
}
