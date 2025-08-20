package com.softlabs.bet20.architecture.core.common.eventlist.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventListPresentationDataEpoxy.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0006HÆ\u0003J%\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationDataEpoxy;", "", "list", "", "Lcom/softlabs/bet20/architecture/core/common/eventlist/presentation/EventListPresentationData;", "isErrorShow", "", "(Ljava/util/List;Z)V", "()Z", "getList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventListPresentationDataEpoxy {
    public static final int $stable = 8;
    private final boolean isErrorShow;
    private final List<EventListPresentationData> list;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventListPresentationDataEpoxy copy$default(EventListPresentationDataEpoxy eventListPresentationDataEpoxy, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eventListPresentationDataEpoxy.list;
        }
        if ((i & 2) != 0) {
            z = eventListPresentationDataEpoxy.isErrorShow;
        }
        return eventListPresentationDataEpoxy.copy(list, z);
    }

    public final List<EventListPresentationData> component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.isErrorShow;
    }

    public final EventListPresentationDataEpoxy copy(List<EventListPresentationData> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        return new EventListPresentationDataEpoxy(list, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventListPresentationDataEpoxy) {
            EventListPresentationDataEpoxy eventListPresentationDataEpoxy = (EventListPresentationDataEpoxy) obj;
            return Intrinsics.areEqual(this.list, eventListPresentationDataEpoxy.list) && this.isErrorShow == eventListPresentationDataEpoxy.isErrorShow;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.list.hashCode() * 31;
        boolean z = this.isErrorShow;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        List<EventListPresentationData> list = this.list;
        boolean z = this.isErrorShow;
        return "EventListPresentationDataEpoxy(list=" + list + ", isErrorShow=" + z + ")";
    }

    public EventListPresentationDataEpoxy(List<EventListPresentationData> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.list = list;
        this.isErrorShow = z;
    }

    public /* synthetic */ EventListPresentationDataEpoxy(List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? false : z);
    }

    public final List<EventListPresentationData> getList() {
        return this.list;
    }

    public final boolean isErrorShow() {
        return this.isErrorShow;
    }
}
