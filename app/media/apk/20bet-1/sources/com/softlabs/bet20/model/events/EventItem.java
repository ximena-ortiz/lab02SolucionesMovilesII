package com.softlabs.bet20.model.events;

import com.softlabs.bet20.GlobalKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventItem.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0013JV\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0005HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u000b\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\t\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/model/events/EventItem;", "Ljava/io/Serializable;", GlobalKt.ARG_LINK_BROADCAST, "", "displayMode", "", GlobalKt.ARG_EVENT_ID, "", GlobalKt.ARG_SPORT_ID, "isSelectedLiveTab", "", "isLiveVideo", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getDisplayMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEventId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLinkBroadcast", "()Ljava/lang/String;", "getSportId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/softlabs/bet20/model/events/EventItem;", "equals", "other", "", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventItem implements Serializable {
    public static final int $stable = 0;
    private final Integer displayMode;
    private final Long eventId;
    private final Boolean isLiveVideo;
    private final Boolean isSelectedLiveTab;
    private final String linkBroadcast;
    private final Long sportId;

    public EventItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ EventItem copy$default(EventItem eventItem, String str, Integer num, Long l, Long l2, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventItem.linkBroadcast;
        }
        if ((i & 2) != 0) {
            num = eventItem.displayMode;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            l = eventItem.eventId;
        }
        Long l3 = l;
        if ((i & 8) != 0) {
            l2 = eventItem.sportId;
        }
        Long l4 = l2;
        if ((i & 16) != 0) {
            bool = eventItem.isSelectedLiveTab;
        }
        Boolean bool3 = bool;
        if ((i & 32) != 0) {
            bool2 = eventItem.isLiveVideo;
        }
        return eventItem.copy(str, num2, l3, l4, bool3, bool2);
    }

    public final String component1() {
        return this.linkBroadcast;
    }

    public final Integer component2() {
        return this.displayMode;
    }

    public final Long component3() {
        return this.eventId;
    }

    public final Long component4() {
        return this.sportId;
    }

    public final Boolean component5() {
        return this.isSelectedLiveTab;
    }

    public final Boolean component6() {
        return this.isLiveVideo;
    }

    public final EventItem copy(String str, Integer num, Long l, Long l2, Boolean bool, Boolean bool2) {
        return new EventItem(str, num, l, l2, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventItem) {
            EventItem eventItem = (EventItem) obj;
            return Intrinsics.areEqual(this.linkBroadcast, eventItem.linkBroadcast) && Intrinsics.areEqual(this.displayMode, eventItem.displayMode) && Intrinsics.areEqual(this.eventId, eventItem.eventId) && Intrinsics.areEqual(this.sportId, eventItem.sportId) && Intrinsics.areEqual(this.isSelectedLiveTab, eventItem.isSelectedLiveTab) && Intrinsics.areEqual(this.isLiveVideo, eventItem.isLiveVideo);
        }
        return false;
    }

    public int hashCode() {
        String str = this.linkBroadcast;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.displayMode;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.eventId;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.sportId;
        int hashCode4 = (hashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool = this.isSelectedLiveTab;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isLiveVideo;
        return hashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        String str = this.linkBroadcast;
        Integer num = this.displayMode;
        Long l = this.eventId;
        Long l2 = this.sportId;
        Boolean bool = this.isSelectedLiveTab;
        Boolean bool2 = this.isLiveVideo;
        return "EventItem(linkBroadcast=" + str + ", displayMode=" + num + ", eventId=" + l + ", sportId=" + l2 + ", isSelectedLiveTab=" + bool + ", isLiveVideo=" + bool2 + ")";
    }

    public EventItem(String str, Integer num, Long l, Long l2, Boolean bool, Boolean bool2) {
        this.linkBroadcast = str;
        this.displayMode = num;
        this.eventId = l;
        this.sportId = l2;
        this.isSelectedLiveTab = bool;
        this.isLiveVideo = bool2;
    }

    public final String getLinkBroadcast() {
        return this.linkBroadcast;
    }

    public final Integer getDisplayMode() {
        return this.displayMode;
    }

    public final Long getEventId() {
        return this.eventId;
    }

    public final Long getSportId() {
        return this.sportId;
    }

    public /* synthetic */ EventItem(String str, Integer num, Long l, Long l2, Boolean bool, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : l, (i & 8) == 0 ? l2 : null, (i & 16) != 0 ? false : bool, (i & 32) != 0 ? false : bool2);
    }

    public final Boolean isSelectedLiveTab() {
        return this.isSelectedLiveTab;
    }

    public final Boolean isLiveVideo() {
        return this.isLiveVideo;
    }
}
