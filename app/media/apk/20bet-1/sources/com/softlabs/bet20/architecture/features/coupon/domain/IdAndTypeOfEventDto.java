package com.softlabs.bet20.architecture.features.coupon.domain;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: MapToDomain.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/IdAndTypeOfEventDto;", "", "()V", GlobalKt.ARG_EVENT_ID, "", "eventType", "", "(JI)V", "getEventId", "()J", "getEventType", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class IdAndTypeOfEventDto {
    public static final int $stable = 0;
    private final long eventId;
    private final int eventType;

    public static /* synthetic */ IdAndTypeOfEventDto copy$default(IdAndTypeOfEventDto idAndTypeOfEventDto, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = idAndTypeOfEventDto.eventId;
        }
        if ((i2 & 2) != 0) {
            i = idAndTypeOfEventDto.eventType;
        }
        return idAndTypeOfEventDto.copy(j, i);
    }

    public final long component1() {
        return this.eventId;
    }

    public final int component2() {
        return this.eventType;
    }

    public final IdAndTypeOfEventDto copy(long j, int i) {
        return new IdAndTypeOfEventDto(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IdAndTypeOfEventDto) {
            IdAndTypeOfEventDto idAndTypeOfEventDto = (IdAndTypeOfEventDto) obj;
            return this.eventId == idAndTypeOfEventDto.eventId && this.eventType == idAndTypeOfEventDto.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.eventType;
    }

    public String toString() {
        long j = this.eventId;
        int i = this.eventType;
        return "IdAndTypeOfEventDto(eventId=" + j + ", eventType=" + i + ")";
    }

    public IdAndTypeOfEventDto(long j, int i) {
        this.eventId = j;
        this.eventType = i;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getEventType() {
        return this.eventType;
    }

    public IdAndTypeOfEventDto() {
        this(-1L, 0);
    }
}
