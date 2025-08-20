package com.softlabs.socket;

import androidx.core.app.NotificationCompat;
import com.softlabs.socket.domain.events.SocketEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SoftLabSocket.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/softlabs/socket/SocketMessage;", "", "channelName", "", "payload", NotificationCompat.CATEGORY_EVENT, "Lcom/softlabs/socket/domain/events/SocketEvent;", "(Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/socket/domain/events/SocketEvent;)V", "getChannelName", "()Ljava/lang/String;", "getEvent", "()Lcom/softlabs/socket/domain/events/SocketEvent;", "getPayload", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SocketMessage {
    private final String channelName;
    private final SocketEvent event;
    private final String payload;

    public static /* synthetic */ SocketMessage copy$default(SocketMessage socketMessage, String str, String str2, SocketEvent socketEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = socketMessage.channelName;
        }
        if ((i & 2) != 0) {
            str2 = socketMessage.payload;
        }
        if ((i & 4) != 0) {
            socketEvent = socketMessage.event;
        }
        return socketMessage.copy(str, str2, socketEvent);
    }

    public final String component1() {
        return this.channelName;
    }

    public final String component2() {
        return this.payload;
    }

    public final SocketEvent component3() {
        return this.event;
    }

    public final SocketMessage copy(String str, String str2, SocketEvent socketEvent) {
        return new SocketMessage(str, str2, socketEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SocketMessage) {
            SocketMessage socketMessage = (SocketMessage) obj;
            return Intrinsics.areEqual(this.channelName, socketMessage.channelName) && Intrinsics.areEqual(this.payload, socketMessage.payload) && this.event == socketMessage.event;
        }
        return false;
    }

    public int hashCode() {
        String str = this.channelName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.payload;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SocketEvent socketEvent = this.event;
        return hashCode2 + (socketEvent != null ? socketEvent.hashCode() : 0);
    }

    public String toString() {
        String str = this.channelName;
        String str2 = this.payload;
        SocketEvent socketEvent = this.event;
        return "SocketMessage(channelName=" + str + ", payload=" + str2 + ", event=" + socketEvent + ")";
    }

    public SocketMessage(String str, String str2, SocketEvent socketEvent) {
        this.channelName = str;
        this.payload = str2;
        this.event = socketEvent;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final SocketEvent getEvent() {
        return this.event;
    }
}
