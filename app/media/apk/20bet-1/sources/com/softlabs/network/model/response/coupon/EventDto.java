package com.softlabs.network.model.response.coupon;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.events.EventStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CouponDataModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u0007\u0012\u0006\u0010\u001a\u001a\u00020\u0003¢\u0006\u0002\u0010\u001bJ\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0011HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001dJ\t\u0010=\u001a\u00020\u0007HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018HÆ\u0003J\t\u0010?\u001a\u00020\u0007HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0007HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003Jè\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00072\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\u0005HÖ\u0001J\t\u0010O\u001a\u00020\u0007HÖ\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0019\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010&R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010&R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010%R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010&R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010&R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010%R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010!R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b0\u0010!R\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b1\u0010!R\u0016\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0011\u0010\u0019\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b4\u0010!¨\u0006P"}, d2 = {"Lcom/softlabs/network/model/response/coupon/EventDto;", "", GlobalKt.ARG_EVENT_ID, "", "sbEventId", "", "vendorEventId", "", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "leagueId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "isTop", "isTopLive", "order", "num", "status", "Lcom/softlabs/network/model/response/events/EventStatus;", "team1", "team2", "competitor1Id", "competitor2Id", "time", "description", "", "translationSlug", "timestamp", "(JILjava/lang/String;JIJLjava/lang/String;IIIILcom/softlabs/network/model/response/events/EventStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)V", "getCompetitor1Id", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCompetitor2Id", "getCountryCode", "()Ljava/lang/String;", "getDescription", "()Ljava/util/List;", "getEventId", "()J", "()I", "getLeagueId", "getNum", "getOrder", "getSbEventId", "getSportCategoryId", "getSportId", "getStatus", "()Lcom/softlabs/network/model/response/events/EventStatus;", "getTeam1", "getTeam2", "getTime", "getTimestamp", "getTranslationSlug", "getVendorEventId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JILjava/lang/String;JIJLjava/lang/String;IIIILcom/softlabs/network/model/response/events/EventStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;J)Lcom/softlabs/network/model/response/coupon/EventDto;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventDto {
    private final Integer competitor1Id;
    private final Integer competitor2Id;
    private final String countryCode;
    private final List<Object> description;
    @SerializedName("id")
    private final long eventId;
    private final int isTop;
    private final int isTopLive;
    private final long leagueId;
    private final int num;
    private final int order;
    private final int sbEventId;
    private final int sportCategoryId;
    private final long sportId;
    private final EventStatus status;
    private final String team1;
    private final String team2;
    private final String time;
    @SerializedName("ts")
    private final long timestamp;
    private final String translationSlug;
    private final String vendorEventId;

    public final long component1() {
        return this.eventId;
    }

    public final int component10() {
        return this.order;
    }

    public final int component11() {
        return this.num;
    }

    public final EventStatus component12() {
        return this.status;
    }

    public final String component13() {
        return this.team1;
    }

    public final String component14() {
        return this.team2;
    }

    public final Integer component15() {
        return this.competitor1Id;
    }

    public final Integer component16() {
        return this.competitor2Id;
    }

    public final String component17() {
        return this.time;
    }

    public final List<Object> component18() {
        return this.description;
    }

    public final String component19() {
        return this.translationSlug;
    }

    public final int component2() {
        return this.sbEventId;
    }

    public final long component20() {
        return this.timestamp;
    }

    public final String component3() {
        return this.vendorEventId;
    }

    public final long component4() {
        return this.sportId;
    }

    public final int component5() {
        return this.sportCategoryId;
    }

    public final long component6() {
        return this.leagueId;
    }

    public final String component7() {
        return this.countryCode;
    }

    public final int component8() {
        return this.isTop;
    }

    public final int component9() {
        return this.isTopLive;
    }

    public final EventDto copy(long j, int i, String str, long j2, int i2, long j3, String countryCode, int i3, int i4, int i5, int i6, EventStatus status, String str2, String str3, Integer num, Integer num2, String time, List<? extends Object> list, String translationSlug, long j4) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(translationSlug, "translationSlug");
        return new EventDto(j, i, str, j2, i2, j3, countryCode, i3, i4, i5, i6, status, str2, str3, num, num2, time, list, translationSlug, j4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EventDto) {
            EventDto eventDto = (EventDto) obj;
            return this.eventId == eventDto.eventId && this.sbEventId == eventDto.sbEventId && Intrinsics.areEqual(this.vendorEventId, eventDto.vendorEventId) && this.sportId == eventDto.sportId && this.sportCategoryId == eventDto.sportCategoryId && this.leagueId == eventDto.leagueId && Intrinsics.areEqual(this.countryCode, eventDto.countryCode) && this.isTop == eventDto.isTop && this.isTopLive == eventDto.isTopLive && this.order == eventDto.order && this.num == eventDto.num && this.status == eventDto.status && Intrinsics.areEqual(this.team1, eventDto.team1) && Intrinsics.areEqual(this.team2, eventDto.team2) && Intrinsics.areEqual(this.competitor1Id, eventDto.competitor1Id) && Intrinsics.areEqual(this.competitor2Id, eventDto.competitor2Id) && Intrinsics.areEqual(this.time, eventDto.time) && Intrinsics.areEqual(this.description, eventDto.description) && Intrinsics.areEqual(this.translationSlug, eventDto.translationSlug) && this.timestamp == eventDto.timestamp;
        }
        return false;
    }

    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31) + this.sbEventId) * 31;
        String str = this.vendorEventId;
        int hashCode = (((((((((((((((((((m + (str == null ? 0 : str.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + this.sportCategoryId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31) + this.countryCode.hashCode()) * 31) + this.isTop) * 31) + this.isTopLive) * 31) + this.order) * 31) + this.num) * 31) + this.status.hashCode()) * 31;
        String str2 = this.team1;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.team2;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.competitor1Id;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.competitor2Id;
        int hashCode5 = (((hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.time.hashCode()) * 31;
        List<Object> list = this.description;
        return ((((hashCode5 + (list != null ? list.hashCode() : 0)) * 31) + this.translationSlug.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.timestamp);
    }

    public String toString() {
        long j = this.eventId;
        int i = this.sbEventId;
        String str = this.vendorEventId;
        long j2 = this.sportId;
        int i2 = this.sportCategoryId;
        long j3 = this.leagueId;
        String str2 = this.countryCode;
        int i3 = this.isTop;
        int i4 = this.isTopLive;
        int i5 = this.order;
        int i6 = this.num;
        EventStatus eventStatus = this.status;
        String str3 = this.team1;
        String str4 = this.team2;
        Integer num = this.competitor1Id;
        Integer num2 = this.competitor2Id;
        String str5 = this.time;
        List<Object> list = this.description;
        String str6 = this.translationSlug;
        long j4 = this.timestamp;
        return "EventDto(eventId=" + j + ", sbEventId=" + i + ", vendorEventId=" + str + ", sportId=" + j2 + ", sportCategoryId=" + i2 + ", leagueId=" + j3 + ", countryCode=" + str2 + ", isTop=" + i3 + ", isTopLive=" + i4 + ", order=" + i5 + ", num=" + i6 + ", status=" + eventStatus + ", team1=" + str3 + ", team2=" + str4 + ", competitor1Id=" + num + ", competitor2Id=" + num2 + ", time=" + str5 + ", description=" + list + ", translationSlug=" + str6 + ", timestamp=" + j4 + ")";
    }

    public EventDto(long j, int i, String str, long j2, int i2, long j3, String countryCode, int i3, int i4, int i5, int i6, EventStatus status, String str2, String str3, Integer num, Integer num2, String time, List<? extends Object> list, String translationSlug, long j4) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(translationSlug, "translationSlug");
        this.eventId = j;
        this.sbEventId = i;
        this.vendorEventId = str;
        this.sportId = j2;
        this.sportCategoryId = i2;
        this.leagueId = j3;
        this.countryCode = countryCode;
        this.isTop = i3;
        this.isTopLive = i4;
        this.order = i5;
        this.num = i6;
        this.status = status;
        this.team1 = str2;
        this.team2 = str3;
        this.competitor1Id = num;
        this.competitor2Id = num2;
        this.time = time;
        this.description = list;
        this.translationSlug = translationSlug;
        this.timestamp = j4;
    }

    public /* synthetic */ EventDto(long j, int i, String str, long j2, int i2, long j3, String str2, int i3, int i4, int i5, int i6, EventStatus eventStatus, String str3, String str4, Integer num, Integer num2, String str5, List list, String str6, long j4, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, i, str, j2, i2, j3, str2, i3, i4, i5, i6, eventStatus, (i7 & 4096) != 0 ? null : str3, (i7 & 8192) != 0 ? null : str4, num, num2, str5, (i7 & 131072) != 0 ? null : list, str6, j4);
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final int getSbEventId() {
        return this.sbEventId;
    }

    public final String getVendorEventId() {
        return this.vendorEventId;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final int getSportCategoryId() {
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

    public final String getTeam1() {
        return this.team1;
    }

    public final String getTeam2() {
        return this.team2;
    }

    public final Integer getCompetitor1Id() {
        return this.competitor1Id;
    }

    public final Integer getCompetitor2Id() {
        return this.competitor2Id;
    }

    public final String getTime() {
        return this.time;
    }

    public final List<Object> getDescription() {
        return this.description;
    }

    public final String getTranslationSlug() {
        return this.translationSlug;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }
}
