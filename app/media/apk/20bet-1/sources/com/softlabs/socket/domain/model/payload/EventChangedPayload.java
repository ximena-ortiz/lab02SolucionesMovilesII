package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventChangedPayload.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(JLjava/lang/Integer;)V", "getEventId", "()J", "getEventType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(JLjava/lang/Integer;)Lcom/softlabs/socket/domain/model/payload/EventChangedPayload;", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventChangedPayload {
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final long eventId;
    @SerializedName("eventType")
    private final Integer eventType;

    public static /* synthetic */ EventChangedPayload copy$default(EventChangedPayload eventChangedPayload, long j, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            j = eventChangedPayload.eventId;
        }
        if ((i & 2) != 0) {
            num = eventChangedPayload.eventType;
        }
        return eventChangedPayload.copy(j, num);
    }

    public final long component1() {
        return this.eventId;
    }

    public final Integer component2() {
        return this.eventType;
    }

    public final EventChangedPayload copy(long j, Integer num) {
        return new EventChangedPayload(j, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventChangedPayload) {
            EventChangedPayload eventChangedPayload = (EventChangedPayload) obj;
            return this.eventId == eventChangedPayload.eventId && Intrinsics.areEqual(this.eventType, eventChangedPayload.eventType);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
        Integer num = this.eventType;
        return m + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        long j = this.eventId;
        Integer num = this.eventType;
        return "EventChangedPayload(eventId=" + j + ", eventType=" + num + ")";
    }

    public EventChangedPayload(long j, Integer num) {
        this.eventId = j;
        this.eventType = num;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final Integer getEventType() {
        return this.eventType;
    }
}
