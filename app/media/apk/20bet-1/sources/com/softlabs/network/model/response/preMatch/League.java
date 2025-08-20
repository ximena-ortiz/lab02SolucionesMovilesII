package com.softlabs.network.model.response.preMatch;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: League.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\t\u0012\b\b\u0002\u0010\u0011\u001a\u00020\r\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\tHÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\tHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\tHÆ\u0003J\u009b\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0011\u001a\u00020\r2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u00106\u001a\u00020\tHÖ\u0001J\u0013\u00107\u001a\u00020\r2\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020\tHÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001J\u0019\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020\tHÖ\u0001R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0016\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0016R\u0016\u0010\u000f\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010!¨\u0006A"}, d2 = {"Lcom/softlabs/network/model/response/preMatch/League;", "Landroid/os/Parcelable;", "id", "", "name", "", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "countEvents", "", "countEventsLine", "countEventsLive", "hasOutrights", "", "isTopPr", "isTopPrLive", "order", "selected", "flagURL", "flagCode", "(JLjava/lang/String;JJIIIZIIIZLjava/lang/String;Ljava/lang/String;)V", "getCountEvents", "()I", "getCountEventsLine", "getCountEventsLive", "getFlagCode", "()Ljava/lang/String;", "getFlagURL", "setFlagURL", "(Ljava/lang/String;)V", "getHasOutrights", "()Z", "getId", "()J", "getName", "getOrder", "getSelected", "getSportCategoryId", "getSportId", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class League implements Parcelable {
    public static final Parcelable.Creator<League> CREATOR = new Creator();
    private final int countEvents;
    private final int countEventsLine;
    private final int countEventsLive;
    private final String flagCode;
    private String flagURL;
    private final boolean hasOutrights;
    private final long id;
    @SerializedName("isTop")
    private final int isTopPr;
    @SerializedName("isTopLive")
    private final int isTopPrLive;
    private final String name;
    private final int order;
    private final boolean selected;
    private final long sportCategoryId;
    @SerializedName("sport_id")
    private final long sportId;

    /* compiled from: League.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Creator implements Parcelable.Creator<League> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final League createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new League(parcel.readLong(), parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final League[] newArray(int i) {
            return new League[i];
        }
    }

    public final long component1() {
        return this.id;
    }

    public final int component10() {
        return this.isTopPrLive;
    }

    public final int component11() {
        return this.order;
    }

    public final boolean component12() {
        return this.selected;
    }

    public final String component13() {
        return this.flagURL;
    }

    public final String component14() {
        return this.flagCode;
    }

    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.sportId;
    }

    public final long component4() {
        return this.sportCategoryId;
    }

    public final int component5() {
        return this.countEvents;
    }

    public final int component6() {
        return this.countEventsLine;
    }

    public final int component7() {
        return this.countEventsLive;
    }

    public final boolean component8() {
        return this.hasOutrights;
    }

    public final int component9() {
        return this.isTopPr;
    }

    public final League copy(long j, String str, long j2, long j3, int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, String str2, String str3) {
        return new League(j, str, j2, j3, i, i2, i3, z, i4, i5, i6, z2, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof League) {
            League league = (League) obj;
            return this.id == league.id && Intrinsics.areEqual(this.name, league.name) && this.sportId == league.sportId && this.sportCategoryId == league.sportCategoryId && this.countEvents == league.countEvents && this.countEventsLine == league.countEventsLine && this.countEventsLive == league.countEventsLive && this.hasOutrights == league.hasOutrights && this.isTopPr == league.isTopPr && this.isTopPrLive == league.isTopPrLive && this.order == league.order && this.selected == league.selected && Intrinsics.areEqual(this.flagURL, league.flagURL) && Intrinsics.areEqual(this.flagCode, league.flagCode);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        String str = this.name;
        int hashCode = (((((((((((m + (str == null ? 0 : str.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportCategoryId)) * 31) + this.countEvents) * 31) + this.countEventsLine) * 31) + this.countEventsLive) * 31;
        boolean z = this.hasOutrights;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (((((((hashCode + i) * 31) + this.isTopPr) * 31) + this.isTopPrLive) * 31) + this.order) * 31;
        boolean z2 = this.selected;
        int i3 = (i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str2 = this.flagURL;
        int hashCode2 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flagCode;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        long j2 = this.sportId;
        long j3 = this.sportCategoryId;
        int i = this.countEvents;
        int i2 = this.countEventsLine;
        int i3 = this.countEventsLive;
        boolean z = this.hasOutrights;
        int i4 = this.isTopPr;
        int i5 = this.isTopPrLive;
        int i6 = this.order;
        boolean z2 = this.selected;
        String str2 = this.flagURL;
        String str3 = this.flagCode;
        return "League(id=" + j + ", name=" + str + ", sportId=" + j2 + ", sportCategoryId=" + j3 + ", countEvents=" + i + ", countEventsLine=" + i2 + ", countEventsLive=" + i3 + ", hasOutrights=" + z + ", isTopPr=" + i4 + ", isTopPrLive=" + i5 + ", order=" + i6 + ", selected=" + z2 + ", flagURL=" + str2 + ", flagCode=" + str3 + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.id);
        out.writeString(this.name);
        out.writeLong(this.sportId);
        out.writeLong(this.sportCategoryId);
        out.writeInt(this.countEvents);
        out.writeInt(this.countEventsLine);
        out.writeInt(this.countEventsLive);
        out.writeInt(this.hasOutrights ? 1 : 0);
        out.writeInt(this.isTopPr);
        out.writeInt(this.isTopPrLive);
        out.writeInt(this.order);
        out.writeInt(this.selected ? 1 : 0);
        out.writeString(this.flagURL);
        out.writeString(this.flagCode);
    }

    public League(long j, String str, long j2, long j3, int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, String str2, String str3) {
        this.id = j;
        this.name = str;
        this.sportId = j2;
        this.sportCategoryId = j3;
        this.countEvents = i;
        this.countEventsLine = i2;
        this.countEventsLive = i3;
        this.hasOutrights = z;
        this.isTopPr = i4;
        this.isTopPrLive = i5;
        this.order = i6;
        this.selected = z2;
        this.flagURL = str2;
        this.flagCode = str3;
    }

    public /* synthetic */ League(long j, String str, long j2, long j3, int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, String str2, String str3, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0L : j, (i7 & 2) != 0 ? "" : str, (i7 & 4) != 0 ? 0L : j2, (i7 & 8) != 0 ? 0L : j3, (i7 & 16) != 0 ? 0 : i, (i7 & 32) != 0 ? 0 : i2, (i7 & 64) != 0 ? 0 : i3, z, (i7 & 256) != 0 ? 0 : i4, (i7 & 512) != 0 ? 0 : i5, (i7 & 1024) != 0 ? 0 : i6, (i7 & 2048) != 0 ? false : z2, (i7 & 4096) != 0 ? null : str2, (i7 & 8192) != 0 ? null : str3);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final long getSportCategoryId() {
        return this.sportCategoryId;
    }

    public final int getCountEvents() {
        return this.countEvents;
    }

    public final int getCountEventsLine() {
        return this.countEventsLine;
    }

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }

    public final boolean getHasOutrights() {
        return this.hasOutrights;
    }

    public final int isTopPr() {
        return this.isTopPr;
    }

    public final int isTopPrLive() {
        return this.isTopPrLive;
    }

    public final int getOrder() {
        return this.order;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final String getFlagURL() {
        return this.flagURL;
    }

    public final void setFlagURL(String str) {
        this.flagURL = str;
    }

    public final String getFlagCode() {
        return this.flagCode;
    }
}
