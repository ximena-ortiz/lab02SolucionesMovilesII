package com.softlabs.bet20.architecture.features.lobby.presentation.epoxy;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LiveViewItem.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/presentation/epoxy/EventBannerData;", "", GlobalKt.ARG_TITLE, "", "eventsCount", FullLeagueRepositoryKt.RELATION_SPORTS, "", "", "(IILjava/util/List;)V", "getEventsCount", "()I", "getSports", "()Ljava/util/List;", "getTitle", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventBannerData {
    public static final int $stable = 8;
    private final int eventsCount;
    private final List<Long> sports;
    private final int title;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventBannerData copy$default(EventBannerData eventBannerData, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = eventBannerData.title;
        }
        if ((i3 & 2) != 0) {
            i2 = eventBannerData.eventsCount;
        }
        if ((i3 & 4) != 0) {
            list = eventBannerData.sports;
        }
        return eventBannerData.copy(i, i2, list);
    }

    public final int component1() {
        return this.title;
    }

    public final int component2() {
        return this.eventsCount;
    }

    public final List<Long> component3() {
        return this.sports;
    }

    public final EventBannerData copy(int i, int i2, List<Long> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        return new EventBannerData(i, i2, sports);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventBannerData) {
            EventBannerData eventBannerData = (EventBannerData) obj;
            return this.title == eventBannerData.title && this.eventsCount == eventBannerData.eventsCount && Intrinsics.areEqual(this.sports, eventBannerData.sports);
        }
        return false;
    }

    public int hashCode() {
        return (((this.title * 31) + this.eventsCount) * 31) + this.sports.hashCode();
    }

    public String toString() {
        int i = this.title;
        int i2 = this.eventsCount;
        List<Long> list = this.sports;
        return "EventBannerData(title=" + i + ", eventsCount=" + i2 + ", sports=" + list + ")";
    }

    public EventBannerData(int i, int i2, List<Long> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        this.title = i;
        this.eventsCount = i2;
        this.sports = sports;
    }

    public final int getEventsCount() {
        return this.eventsCount;
    }

    public final List<Long> getSports() {
        return this.sports;
    }

    public final int getTitle() {
        return this.title;
    }
}
