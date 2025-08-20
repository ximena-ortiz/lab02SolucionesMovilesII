package com.softlabs.socket.domain.model.payload;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BasePayload.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/BasePayload;", "", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(Ljava/lang/Long;Ljava/lang/Integer;)V", "getEventId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEventType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;)Lcom/softlabs/socket/domain/model/payload/BasePayload;", "equals", "", "other", "hashCode", "toString", "", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BasePayload {
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private final Long eventId;
    @SerializedName("eventType")
    private final Integer eventType;

    public static /* synthetic */ BasePayload copy$default(BasePayload basePayload, Long l, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            l = basePayload.eventId;
        }
        if ((i & 2) != 0) {
            num = basePayload.eventType;
        }
        return basePayload.copy(l, num);
    }

    public final Long component1() {
        return this.eventId;
    }

    public final Integer component2() {
        return this.eventType;
    }

    public final BasePayload copy(Long l, Integer num) {
        return new BasePayload(l, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BasePayload) {
            BasePayload basePayload = (BasePayload) obj;
            return Intrinsics.areEqual(this.eventId, basePayload.eventId) && Intrinsics.areEqual(this.eventType, basePayload.eventType);
        }
        return false;
    }

    public int hashCode() {
        Long l = this.eventId;
        int hashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.eventType;
        return hashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        Long l = this.eventId;
        Integer num = this.eventType;
        return "BasePayload(eventId=" + l + ", eventType=" + num + ")";
    }

    public BasePayload(Long l, Integer num) {
        this.eventId = l;
        this.eventType = num;
    }

    public final Long getEventId() {
        return this.eventId;
    }

    public final Integer getEventType() {
        return this.eventType;
    }
}
