package com.softlabs.bet20.architecture.core.common.eventlist.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListDomainData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0006HÆ\u0003J%\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListWrapper;", "", "eventList", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventListDomainData;", "isFastReload", "", "(Ljava/util/List;Z)V", "getEventList", "()Ljava/util/List;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListWrapper {
    public static final int $stable = 8;
    private final List<EventListDomainData> eventList;
    private final boolean isFastReload;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventListWrapper copy$default(EventListWrapper eventListWrapper, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eventListWrapper.eventList;
        }
        if ((i & 2) != 0) {
            z = eventListWrapper.isFastReload;
        }
        return eventListWrapper.copy(list, z);
    }

    public final List<EventListDomainData> component1() {
        return this.eventList;
    }

    public final boolean component2() {
        return this.isFastReload;
    }

    public final EventListWrapper copy(List<EventListDomainData> eventList, boolean z) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        return new EventListWrapper(eventList, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventListWrapper) {
            EventListWrapper eventListWrapper = (EventListWrapper) obj;
            return Intrinsics.areEqual(this.eventList, eventListWrapper.eventList) && this.isFastReload == eventListWrapper.isFastReload;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.eventList.hashCode() * 31;
        boolean z = this.isFastReload;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        List<EventListDomainData> list = this.eventList;
        boolean z = this.isFastReload;
        return "EventListWrapper(eventList=" + list + ", isFastReload=" + z + ")";
    }

    public EventListWrapper(List<EventListDomainData> eventList, boolean z) {
        Intrinsics.checkNotNullParameter(eventList, "eventList");
        this.eventList = eventList;
        this.isFastReload = z;
    }

    public final List<EventListDomainData> getEventList() {
        return this.eventList;
    }

    public final boolean isFastReload() {
        return this.isFastReload;
    }
}
