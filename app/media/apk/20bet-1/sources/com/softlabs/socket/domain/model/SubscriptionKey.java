package com.softlabs.socket.domain.model;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: SubscriptionKey.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/socket/domain/model/SubscriptionKey;", "", "id", "", "eventType", "", "(JI)V", "getEventType", "()I", "getId", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SubscriptionKey {
    private final int eventType;
    private final long id;

    public static /* synthetic */ SubscriptionKey copy$default(SubscriptionKey subscriptionKey, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = subscriptionKey.id;
        }
        if ((i2 & 2) != 0) {
            i = subscriptionKey.eventType;
        }
        return subscriptionKey.copy(j, i);
    }

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.eventType;
    }

    public final SubscriptionKey copy(long j, int i) {
        return new SubscriptionKey(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SubscriptionKey) {
            SubscriptionKey subscriptionKey = (SubscriptionKey) obj;
            return this.id == subscriptionKey.id && this.eventType == subscriptionKey.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.eventType;
    }

    public String toString() {
        long j = this.id;
        int i = this.eventType;
        return "SubscriptionKey(id=" + j + ", eventType=" + i + ")";
    }

    public SubscriptionKey(long j, int i) {
        this.id = j;
        this.eventType = i;
    }

    public final long getId() {
        return this.id;
    }

    public final int getEventType() {
        return this.eventType;
    }
}
