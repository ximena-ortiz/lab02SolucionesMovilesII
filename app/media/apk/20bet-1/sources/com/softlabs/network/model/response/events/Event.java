package com.softlabs.network.model.response.events;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.videoIntegration.Broadcast;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Event.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÇ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b¢\u0006\u0002\u0010\u001bJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u000bHÆ\u0003J\t\u0010:\u001a\u00020\u0017HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\t\u0010<\u001a\u00020\u000bHÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u000bHÆ\u0003J\t\u0010C\u001a\u00020\u000bHÆ\u0003J\t\u0010D\u001a\u00020\u000bHÆ\u0003JË\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u000bHÆ\u0001J\t\u0010F\u001a\u00020\u000bHÖ\u0001J\u0013\u0010G\u001a\u00020\u00172\b\u0010H\u001a\u0004\u0018\u00010IHÖ\u0003J\t\u0010J\u001a\u00020\u000bHÖ\u0001J\u0006\u0010K\u001a\u00020\u0017J\t\u0010L\u001a\u00020\u0005HÖ\u0001J\u0019\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020\u000bHÖ\u0001R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u001a\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010&R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010$R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010$R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\"R\u0011\u0010\u0015\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"¨\u0006R"}, d2 = {"Lcom/softlabs/network/model/response/events/Event;", "Landroid/os/Parcelable;", "id", "", "vendorEventId", "", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "leagueId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "isTop", "", "isTopLive", "order", "num", "status", "Lcom/softlabs/network/model/response/events/EventStatus;", "competitor1Id", "competitor2Id", "time", "liveMatchTracker", "type", "isChanged", "", "broadcast", "Lcom/softlabs/network/model/response/videoIntegration/Broadcast;", "eventOrder", "(JLjava/lang/String;JJJLjava/lang/String;IIIILcom/softlabs/network/model/response/events/EventStatus;JJLjava/lang/String;Ljava/lang/String;IZLcom/softlabs/network/model/response/videoIntegration/Broadcast;I)V", "getBroadcast", "()Lcom/softlabs/network/model/response/videoIntegration/Broadcast;", "getCompetitor1Id", "()J", "getCompetitor2Id", "getCountryCode", "()Ljava/lang/String;", "getEventOrder", "()I", "getId", "()Z", "getLeagueId", "getLiveMatchTracker", "getNum", "getOrder", "getSportCategoryId", "getSportId", "getStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getTime", "getType", "getVendorEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "isActive", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Event implements Parcelable {
    public static final Parcelable.Creator<Event> CREATOR = new Creator();
    private final Broadcast broadcast;
    private final long competitor1Id;
    private final long competitor2Id;
    private final String countryCode;
    private final int eventOrder;
    private final long id;
    private final boolean isChanged;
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
    private final EventStatus status;
    private final String time;
    private final int type;
    private final String vendorEventId;

    /* compiled from: Event.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Creator implements Parcelable.Creator<Event> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Event createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Event(parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() == 0 ? null : EventStatus.valueOf(parcel.readString()), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? Broadcast.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Event[] newArray(int i) {
            return new Event[i];
        }
    }

    public Event() {
        this(0L, null, 0L, 0L, 0L, null, 0, 0, 0, 0, null, 0L, 0L, null, null, 0, false, null, 0, 524287, null);
    }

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

    public final boolean component17() {
        return this.isChanged;
    }

    public final Broadcast component18() {
        return this.broadcast;
    }

    public final int component19() {
        return this.eventOrder;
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

    public final Event copy(long j, String vendorEventId, long j2, long j3, long j4, String countryCode, int i, int i2, int i3, int i4, EventStatus eventStatus, long j5, long j6, String time, String liveMatchTracker, int i5, boolean z, Broadcast broadcast, int i6) {
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(liveMatchTracker, "liveMatchTracker");
        return new Event(j, vendorEventId, j2, j3, j4, countryCode, i, i2, i3, i4, eventStatus, j5, j6, time, liveMatchTracker, i5, z, broadcast, i6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Event) {
            Event event = (Event) obj;
            return this.id == event.id && Intrinsics.areEqual(this.vendorEventId, event.vendorEventId) && this.sportId == event.sportId && this.sportCategoryId == event.sportCategoryId && this.leagueId == event.leagueId && Intrinsics.areEqual(this.countryCode, event.countryCode) && this.isTop == event.isTop && this.isTopLive == event.isTopLive && this.order == event.order && this.num == event.num && this.status == event.status && this.competitor1Id == event.competitor1Id && this.competitor2Id == event.competitor2Id && Intrinsics.areEqual(this.time, event.time) && Intrinsics.areEqual(this.liveMatchTracker, event.liveMatchTracker) && this.type == event.type && this.isChanged == event.isChanged && Intrinsics.areEqual(this.broadcast, event.broadcast) && this.eventOrder == event.eventOrder;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.vendorEventId.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportCategoryId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31) + this.countryCode.hashCode()) * 31) + this.isTop) * 31) + this.isTopLive) * 31) + this.order) * 31) + this.num) * 31;
        EventStatus eventStatus = this.status;
        int hashCode = (((((((((((m + (eventStatus == null ? 0 : eventStatus.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor1Id)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.competitor2Id)) * 31) + this.time.hashCode()) * 31) + this.liveMatchTracker.hashCode()) * 31) + this.type) * 31;
        boolean z = this.isChanged;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        Broadcast broadcast = this.broadcast;
        return ((i2 + (broadcast != null ? broadcast.hashCode() : 0)) * 31) + this.eventOrder;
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
        boolean z = this.isChanged;
        Broadcast broadcast = this.broadcast;
        int i6 = this.eventOrder;
        return "Event(id=" + j + ", vendorEventId=" + str + ", sportId=" + j2 + ", sportCategoryId=" + j3 + ", leagueId=" + j4 + ", countryCode=" + str2 + ", isTop=" + i + ", isTopLive=" + i2 + ", order=" + i3 + ", num=" + i4 + ", status=" + eventStatus + ", competitor1Id=" + j5 + ", competitor2Id=" + j6 + ", time=" + str3 + ", liveMatchTracker=" + str4 + ", type=" + i5 + ", isChanged=" + z + ", broadcast=" + broadcast + ", eventOrder=" + i6 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.id);
        out.writeString(this.vendorEventId);
        out.writeLong(this.sportId);
        out.writeLong(this.sportCategoryId);
        out.writeLong(this.leagueId);
        out.writeString(this.countryCode);
        out.writeInt(this.isTop);
        out.writeInt(this.isTopLive);
        out.writeInt(this.order);
        out.writeInt(this.num);
        EventStatus eventStatus = this.status;
        if (eventStatus == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeString(eventStatus.name());
        }
        out.writeLong(this.competitor1Id);
        out.writeLong(this.competitor2Id);
        out.writeString(this.time);
        out.writeString(this.liveMatchTracker);
        out.writeInt(this.type);
        out.writeInt(this.isChanged ? 1 : 0);
        Broadcast broadcast = this.broadcast;
        if (broadcast == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            broadcast.writeToParcel(out, i);
        }
        out.writeInt(this.eventOrder);
    }

    public Event(long j, String vendorEventId, long j2, long j3, long j4, String countryCode, int i, int i2, int i3, int i4, EventStatus eventStatus, long j5, long j6, String time, String liveMatchTracker, int i5, boolean z, Broadcast broadcast, int i6) {
        Intrinsics.checkNotNullParameter(vendorEventId, "vendorEventId");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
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
        this.status = eventStatus;
        this.competitor1Id = j5;
        this.competitor2Id = j6;
        this.time = time;
        this.liveMatchTracker = liveMatchTracker;
        this.type = i5;
        this.isChanged = z;
        this.broadcast = broadcast;
        this.eventOrder = i6;
    }

    public /* synthetic */ Event(long j, String str, long j2, long j3, long j4, String str2, int i, int i2, int i3, int i4, EventStatus eventStatus, long j5, long j6, String str3, String str4, int i5, boolean z, Broadcast broadcast, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? 0L : j2, (i7 & 8) != 0 ? 0L : j3, (i7 & 16) != 0 ? 0L : j4, (i7 & 32) != 0 ? "" : str2, (i7 & 64) != 0 ? 0 : i, (i7 & 128) != 0 ? 0 : i2, (i7 & 256) != 0 ? 0 : i3, (i7 & 512) != 0 ? 0 : i4, (i7 & 1024) != 0 ? null : eventStatus, (i7 & 2048) != 0 ? 0L : j5, (i7 & 4096) != 0 ? 0L : j6, (i7 & 8192) != 0 ? "" : str3, (i7 & 16384) != 0 ? "" : str4, (i7 & 32768) != 0 ? 0 : i5, (i7 & 65536) != 0 ? false : z, (i7 & 131072) == 0 ? broadcast : null, (i7 & 262144) != 0 ? -1 : i6);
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

    public final boolean isChanged() {
        return this.isChanged;
    }

    public final Broadcast getBroadcast() {
        return this.broadcast;
    }

    public final int getEventOrder() {
        return this.eventOrder;
    }

    public final boolean isActive() {
        return this.status == EventStatus.LINE || this.status == EventStatus.ONLINE || this.status == EventStatus.STOPPED;
    }
}
