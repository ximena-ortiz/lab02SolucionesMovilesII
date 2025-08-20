package com.softlabs.bet20.architecture.features.eventlist.data;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullEvent.data.FullEventRelations;
import com.softlabs.network.model.response.events.EventStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventData.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001(BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\rHÆ\u0003JU\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData;", "", "page", "", "firstPage", "lastPage", "limit", "events", "", "Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData$Event;", "relations", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "timestamp", "", "(IIIILjava/util/List;Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;J)V", "getEvents", "()Ljava/util/List;", "getFirstPage", "()I", "getLastPage", "getLimit", "getPage", "getRelations", "()Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventRelations;", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "", "Event", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventData {
    public static final int $stable = 8;
    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<Event> events;
    private final int firstPage;
    private final int lastPage;
    private final int limit;
    private final int page;
    private final FullEventRelations relations;
    private final long timestamp;

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.firstPage;
    }

    public final int component3() {
        return this.lastPage;
    }

    public final int component4() {
        return this.limit;
    }

    public final List<Event> component5() {
        return this.events;
    }

    public final FullEventRelations component6() {
        return this.relations;
    }

    public final long component7() {
        return this.timestamp;
    }

    public final EventData copy(int i, int i2, int i3, int i4, List<Event> events, FullEventRelations relations, long j) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(relations, "relations");
        return new EventData(i, i2, i3, i4, events, relations, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventData) {
            EventData eventData = (EventData) obj;
            return this.page == eventData.page && this.firstPage == eventData.firstPage && this.lastPage == eventData.lastPage && this.limit == eventData.limit && Intrinsics.areEqual(this.events, eventData.events) && Intrinsics.areEqual(this.relations, eventData.relations) && this.timestamp == eventData.timestamp;
        }
        return false;
    }

    public int hashCode() {
        return (((((((((((this.page * 31) + this.firstPage) * 31) + this.lastPage) * 31) + this.limit) * 31) + this.events.hashCode()) * 31) + this.relations.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.timestamp);
    }

    public String toString() {
        int i = this.page;
        int i2 = this.firstPage;
        int i3 = this.lastPage;
        int i4 = this.limit;
        List<Event> list = this.events;
        FullEventRelations fullEventRelations = this.relations;
        long j = this.timestamp;
        return "EventData(page=" + i + ", firstPage=" + i2 + ", lastPage=" + i3 + ", limit=" + i4 + ", events=" + list + ", relations=" + fullEventRelations + ", timestamp=" + j + ")";
    }

    public EventData(int i, int i2, int i3, int i4, List<Event> events, FullEventRelations relations, long j) {
        Intrinsics.checkNotNullParameter(events, "events");
        Intrinsics.checkNotNullParameter(relations, "relations");
        this.page = i;
        this.firstPage = i2;
        this.lastPage = i3;
        this.limit = i4;
        this.events = events;
        this.relations = relations;
        this.timestamp = j;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getFirstPage() {
        return this.firstPage;
    }

    public final int getLastPage() {
        return this.lastPage;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final List<Event> getEvents() {
        return this.events;
    }

    public final FullEventRelations getRelations() {
        return this.relations;
    }

    public /* synthetic */ EventData(int i, int i2, int i3, int i4, List list, FullEventRelations fullEventRelations, long j, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3, i4, list, fullEventRelations, (i5 & 64) != 0 ? System.currentTimeMillis() : j);
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    /* compiled from: EventData.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0005\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u000b\u0012\u0006\u0010\u0016\u001a\u00020\u000b¢\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u0010HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0005HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u000bHÆ\u0003J\t\u00105\u001a\u00020\u000bHÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\u000bHÆ\u0003J³\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000bHÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\u000bHÖ\u0001J\t\u0010C\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001eR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001eR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001c¨\u0006D"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/EventData$Event;", "", "id", "", "vendorEventId", "", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "leagueId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "isTop", "", "isTopLive", "order", "num", "status", "Lcom/softlabs/network/model/response/events/EventStatus;", "competitor1Id", "competitor2Id", "time", "liveMatchTracker", "type", "statisticExists", "(JLjava/lang/String;JJJLjava/lang/String;IIIILcom/softlabs/network/model/response/events/EventStatus;JJLjava/lang/String;Ljava/lang/String;II)V", "getCompetitor1Id", "()J", "getCompetitor2Id", "getCountryCode", "()Ljava/lang/String;", "getId", "()I", "getLeagueId", "getLiveMatchTracker", "getNum", "getOrder", "getSportCategoryId", "getSportId", "getStatisticExists", "getStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "setStatus", "(Lcom/softlabs/network/model/response/events/EventStatus;)V", "getTime", "getType", "getVendorEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Event {
        public static final int $stable = 8;
        private final long competitor1Id;
        private final long competitor2Id;
        private final String countryCode;
        private final long id;
        private final int isTop;
        private final int isTopLive;
        @SerializedName(alternate = {"league_id"}, value = "leagueId")
        private final long leagueId;
        private final String liveMatchTracker;
        private final int num;
        private final int order;
        private final long sportCategoryId;
        @SerializedName(alternate = {"sport_id"}, value = GlobalKt.ARG_SPORT_ID)
        private final long sportId;
        @SerializedName("statistic_exists")
        private final int statisticExists;
        private EventStatus status;
        private final String time;
        private final int type;
        private final String vendorEventId;

        public final long component1() {
            return this.id;
        }

        public final int component10() {
            return this.num;
        }

        public final EventStatus component11() {
            return this.status;
        }

        public final long component12() {
            return this.competitor1Id;
        }

        public final long component13() {
            return this.competitor2Id;
        }

        public final String component14() {
            return this.time;
        }

        public final String component15() {
            return this.liveMatchTracker;
        }

        public final int component16() {
            return this.type;
        }

        public final int component17() {
            return this.statisticExists;
        }

        public final String component2() {
            return this.vendorEventId;
        }

        public final long component3() {
            return this.sportId;
        }

        public final long component4() {
            return this.sportCategoryId;
        }

        public final long component5() {
            return this.leagueId;
        }

        public final String component6() {
            return this.countryCode;
        }

        public final int component7() {
            return this.isTop;
        }

        public final int component8() {
            return this.isTopLive;
        }

        public final int component9() {
            return this.order;
        }

        public final Event copy(long j, String vendorEventId, long j2, long j3, long j4, String countryCode, int i, int i2, int i3, int i4, EventStatus status, long j5, long j6, String time, String liveMatchTracker, int i5, int i6) {
            Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
            return new Event(j, vendorEventId, j2, j3, j4, countryCode, i, i2, i3, i4, status, j5, j6, time, liveMatchTracker, i5, i6);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Event) {
                Event event = (Event) obj;
                return this.id == event.id && Intrinsics.areEqual(this.vendorEventId, event.vendorEventId) && this.sportId == event.sportId && this.sportCategoryId == event.sportCategoryId && this.leagueId == event.leagueId && Intrinsics.areEqual(this.countryCode, event.countryCode) && this.isTop == event.isTop && this.isTopLive == event.isTopLive && this.order == event.order && this.num == event.num && this.status == event.status && this.competitor1Id == event.competitor1Id && this.competitor2Id == event.competitor2Id && Intrinsics.areEqual(this.time, event.time) && Intrinsics.areEqual(this.liveMatchTracker, event.liveMatchTracker) && this.type == event.type && this.statisticExists == event.statisticExists;
            }
            return false;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.vendorEventId.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportCategoryId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31) + this.countryCode.hashCode()) * 31) + this.isTop) * 31) + this.isTopLive) * 31) + this.order) * 31) + this.num) * 31) + this.status.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor1Id)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor2Id)) * 31) + this.time.hashCode()) * 31) + this.liveMatchTracker.hashCode()) * 31) + this.type) * 31) + this.statisticExists;
        }

        public String toString() {
            long j = this.id;
            String str = this.vendorEventId;
            long j2 = this.sportId;
            long j3 = this.sportCategoryId;
            long j4 = this.leagueId;
            String str2 = this.countryCode;
            int i = this.isTop;
            int i2 = this.isTopLive;
            int i3 = this.order;
            int i4 = this.num;
            EventStatus eventStatus = this.status;
            long j5 = this.competitor1Id;
            long j6 = this.competitor2Id;
            String str3 = this.time;
            String str4 = this.liveMatchTracker;
            int i5 = this.type;
            int i6 = this.statisticExists;
            return "Event(id=" + j + ", vendorEventId=" + str + ", sportId=" + j2 + ", sportCategoryId=" + j3 + ", leagueId=" + j4 + ", countryCode=" + str2 + ", isTop=" + i + ", isTopLive=" + i2 + ", order=" + i3 + ", num=" + i4 + ", status=" + eventStatus + ", competitor1Id=" + j5 + ", competitor2Id=" + j6 + ", time=" + str3 + ", liveMatchTracker=" + str4 + ", type=" + i5 + ", statisticExists=" + i6 + ")";
        }

        public Event(long j, String vendorEventId, long j2, long j3, long j4, String countryCode, int i, int i2, int i3, int i4, EventStatus status, long j5, long j6, String time, String liveMatchTracker, int i5, int i6) {
            Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
            this.id = j;
            this.vendorEventId = vendorEventId;
            this.sportId = j2;
            this.sportCategoryId = j3;
            this.leagueId = j4;
            this.countryCode = countryCode;
            this.isTop = i;
            this.isTopLive = i2;
            this.order = i3;
            this.num = i4;
            this.status = status;
            this.competitor1Id = j5;
            this.competitor2Id = j6;
            this.time = time;
            this.liveMatchTracker = liveMatchTracker;
            this.type = i5;
            this.statisticExists = i6;
        }

        public final long getId() {
            return this.id;
        }

        public final String getVendorEventId() {
            return this.vendorEventId;
        }

        public final long getSportId() {
            return this.sportId;
        }

        public final long getSportCategoryId() {
            return this.sportCategoryId;
        }

        public final long getLeagueId() {
            return this.leagueId;
        }

        public final String getCountryCode() {
            return this.countryCode;
        }

        public final int isTop() {
            return this.isTop;
        }

        public final int isTopLive() {
            return this.isTopLive;
        }

        public final int getOrder() {
            return this.order;
        }

        public final int getNum() {
            return this.num;
        }

        public final EventStatus getStatus() {
            return this.status;
        }

        public final void setStatus(EventStatus eventStatus) {
            Intrinsics.checkNotNullParameter(eventStatus, "<set-?>");
            this.status = eventStatus;
        }

        public final long getCompetitor1Id() {
            return this.competitor1Id;
        }

        public final long getCompetitor2Id() {
            return this.competitor2Id;
        }

        public final String getTime() {
            return this.time;
        }

        public final String getLiveMatchTracker() {
            return this.liveMatchTracker;
        }

        public final int getType() {
            return this.type;
        }

        public final int getStatisticExists() {
            return this.statisticExists;
        }
    }
}
