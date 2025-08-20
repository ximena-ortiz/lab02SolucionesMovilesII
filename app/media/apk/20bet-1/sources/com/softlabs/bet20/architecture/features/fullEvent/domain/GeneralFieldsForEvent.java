package com.softlabs.bet20.architecture.features.fullEvent.domain;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDomainModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/domain/GeneralFieldsForEvent;", "", GlobalKt.ARG_EVENT_ID, "", GlobalKt.ARG_SPORT_ID, "competitor1", "", "competitor2", "eventType", "", "(JJLjava/lang/String;Ljava/lang/String;I)V", "getCompetitor1", "()Ljava/lang/String;", "getCompetitor2", "getEventId", "()J", "getEventType", "()I", "getSportId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GeneralFieldsForEvent {
    public static final int $stable = 0;
    private final String competitor1;
    private final String competitor2;
    private final long eventId;
    private final int eventType;
    private final long sportId;

    public GeneralFieldsForEvent() {
        this(0L, 0L, null, null, 0, 31, null);
    }

    public final long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.sportId;
    }

    public final String component3() {
        return this.competitor1;
    }

    public final String component4() {
        return this.competitor2;
    }

    public final int component5() {
        return this.eventType;
    }

    public final GeneralFieldsForEvent copy(long j, long j2, String competitor1, String competitor2, int i) {
        Intrinsics.checkNotNullParameter(competitor1, "competitor1");
        Intrinsics.checkNotNullParameter(competitor2, "competitor2");
        return new GeneralFieldsForEvent(j, j2, competitor1, competitor2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GeneralFieldsForEvent) {
            GeneralFieldsForEvent generalFieldsForEvent = (GeneralFieldsForEvent) obj;
            return this.eventId == generalFieldsForEvent.eventId && this.sportId == generalFieldsForEvent.sportId && Intrinsics.areEqual(this.competitor1, generalFieldsForEvent.competitor1) && Intrinsics.areEqual(this.competitor2, generalFieldsForEvent.competitor2) && this.eventType == generalFieldsForEvent.eventType;
        }
        return false;
    }

    public int hashCode() {
        return (((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + this.competitor1.hashCode()) * 31) + this.competitor2.hashCode()) * 31) + this.eventType;
    }

    public String toString() {
        long j = this.eventId;
        long j2 = this.sportId;
        String str = this.competitor1;
        String str2 = this.competitor2;
        int i = this.eventType;
        return "GeneralFieldsForEvent(eventId=" + j + ", sportId=" + j2 + ", competitor1=" + str + ", competitor2=" + str2 + ", eventType=" + i + ")";
    }

    public GeneralFieldsForEvent(long j, long j2, String competitor1, String competitor2, int i) {
        Intrinsics.checkNotNullParameter(competitor1, "competitor1");
        Intrinsics.checkNotNullParameter(competitor2, "competitor2");
        this.eventId = j;
        this.sportId = j2;
        this.competitor1 = competitor1;
        this.competitor2 = competitor2;
        this.eventType = i;
    }

    public /* synthetic */ GeneralFieldsForEvent(long j, long j2, String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1L : j, (i2 & 2) == 0 ? j2 : -1L, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? 0 : i);
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final String getCompetitor1() {
        return this.competitor1;
    }

    public final String getCompetitor2() {
        return this.competitor2;
    }

    public final int getEventType() {
        return this.eventType;
    }
}
