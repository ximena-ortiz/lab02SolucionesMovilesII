package com.softlabs.socket.domain.model.payload;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BroadcastPayload.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/BroadcastPayload;", "", GlobalKt.ARG_EVENT_ID, "", "link", "", "(JLjava/lang/String;)V", "getEventId", "()J", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BroadcastPayload {
    private final long eventId;
    private final String link;

    public static /* synthetic */ BroadcastPayload copy$default(BroadcastPayload broadcastPayload, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = broadcastPayload.eventId;
        }
        if ((i & 2) != 0) {
            str = broadcastPayload.link;
        }
        return broadcastPayload.copy(j, str);
    }

    public final long component1() {
        return this.eventId;
    }

    public final String component2() {
        return this.link;
    }

    public final BroadcastPayload copy(long j, String str) {
        return new BroadcastPayload(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BroadcastPayload) {
            BroadcastPayload broadcastPayload = (BroadcastPayload) obj;
            return this.eventId == broadcastPayload.eventId && Intrinsics.areEqual(this.link, broadcastPayload.link);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
        String str = this.link;
        return m + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        long j = this.eventId;
        String str = this.link;
        return "BroadcastPayload(eventId=" + j + ", link=" + str + ")";
    }

    public BroadcastPayload(long j, String str) {
        this.eventId = j;
        this.link = str;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final String getLink() {
        return this.link;
    }
}
