package com.softlabs.socket.domain.model.payload;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.events.EventStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventStatusData.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/EventStatusData;", "", GlobalKt.ARG_EVENT_ID, "", "eventStatus", "Lcom/softlabs/network/model/response/events/EventStatus;", "eventType", "", "(JLcom/softlabs/network/model/response/events/EventStatus;I)V", "getEventId", "()J", "getEventStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getEventType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventStatusData {
    private final long eventId;
    private final EventStatus eventStatus;
    private final int eventType;

    public static /* synthetic */ EventStatusData copy$default(EventStatusData eventStatusData, long j, EventStatus eventStatus, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = eventStatusData.eventId;
        }
        if ((i2 & 2) != 0) {
            eventStatus = eventStatusData.eventStatus;
        }
        if ((i2 & 4) != 0) {
            i = eventStatusData.eventType;
        }
        return eventStatusData.copy(j, eventStatus, i);
    }

    public final long component1() {
        return this.eventId;
    }

    public final EventStatus component2() {
        return this.eventStatus;
    }

    public final int component3() {
        return this.eventType;
    }

    public final EventStatusData copy(long j, EventStatus eventStatus, int i) {
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        return new EventStatusData(j, eventStatus, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventStatusData) {
            EventStatusData eventStatusData = (EventStatusData) obj;
            return this.eventId == eventStatusData.eventId && this.eventStatus == eventStatusData.eventStatus && this.eventType == eventStatusData.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventStatus.hashCode()) * 31) + this.eventType;
    }

    public String toString() {
        long j = this.eventId;
        EventStatus eventStatus = this.eventStatus;
        int i = this.eventType;
        return "EventStatusData(eventId=" + j + ", eventStatus=" + eventStatus + ", eventType=" + i + ")";
    }

    public EventStatusData(long j, EventStatus eventStatus, int i) {
        Intrinsics.checkNotNullParameter(eventStatus, "eventStatus");
        this.eventId = j;
        this.eventStatus = eventStatus;
        this.eventType = i;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final EventStatus getEventStatus() {
        return this.eventStatus;
    }

    public final int getEventType() {
        return this.eventType;
    }
}
