package com.softlabs.network.model.response.preMatch;

import androidx.core.app.FrameMetricsAggregator;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportCategory.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003Ji\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\fHÖ\u0001J\t\u0010)\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015¨\u0006*"}, d2 = {"Lcom/softlabs/network/model/response/preMatch/SportCategory;", "", "id", "", GlobalKt.ARG_SPORT_ID, "countryId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "flag", "flagURL", "name", "countEventsLive", "", "countEventsLine", "(JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getCountEventsLine", "()I", "getCountEventsLive", "getCountryCode", "()Ljava/lang/String;", "getCountryId", "()J", "getFlag", "getFlagURL", "getId", "getName", "getSportId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportCategory {
    private final int countEventsLine;
    private final int countEventsLive;
    private final String countryCode;
    private final long countryId;
    private final String flag;
    private final String flagURL;
    private final long id;
    private final String name;
    private final long sportId;

    public SportCategory() {
        this(0L, 0L, 0L, null, null, null, null, 0, 0, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.sportId;
    }

    public final long component3() {
        return this.countryId;
    }

    public final String component4() {
        return this.countryCode;
    }

    public final String component5() {
        return this.flag;
    }

    public final String component6() {
        return this.flagURL;
    }

    public final String component7() {
        return this.name;
    }

    public final int component8() {
        return this.countEventsLive;
    }

    public final int component9() {
        return this.countEventsLine;
    }

    public final SportCategory copy(long j, long j2, long j3, String str, String str2, String str3, String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SportCategory(j, j2, j3, str, str2, str3, name, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportCategory) {
            SportCategory sportCategory = (SportCategory) obj;
            return this.id == sportCategory.id && this.sportId == sportCategory.sportId && this.countryId == sportCategory.countryId && Intrinsics.areEqual(this.countryCode, sportCategory.countryCode) && Intrinsics.areEqual(this.flag, sportCategory.flag) && Intrinsics.areEqual(this.flagURL, sportCategory.flagURL) && Intrinsics.areEqual(this.name, sportCategory.name) && this.countEventsLive == sportCategory.countEventsLive && this.countEventsLine == sportCategory.countEventsLine;
        }
        return false;
    }

    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.countryId)) * 31;
        String str = this.countryCode;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.flag;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flagURL;
        return ((((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.name.hashCode()) * 31) + this.countEventsLive) * 31) + this.countEventsLine;
    }

    public String toString() {
        long j = this.id;
        long j2 = this.sportId;
        long j3 = this.countryId;
        String str = this.countryCode;
        String str2 = this.flag;
        String str3 = this.flagURL;
        String str4 = this.name;
        int i = this.countEventsLive;
        int i2 = this.countEventsLine;
        return "SportCategory(id=" + j + ", sportId=" + j2 + ", countryId=" + j3 + ", countryCode=" + str + ", flag=" + str2 + ", flagURL=" + str3 + ", name=" + str4 + ", countEventsLive=" + i + ", countEventsLine=" + i2 + ")";
    }

    public SportCategory(long j, long j2, long j3, String str, String str2, String str3, String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.sportId = j2;
        this.countryId = j3;
        this.countryCode = str;
        this.flag = str2;
        this.flagURL = str3;
        this.name = name;
        this.countEventsLive = i;
        this.countEventsLine = i2;
    }

    public /* synthetic */ SportCategory(long j, long j2, long j3, String str, String str2, String str3, String str4, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0L : j2, (i3 & 4) == 0 ? j3 : 0L, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? null : str2, (i3 & 32) == 0 ? str3 : null, (i3 & 64) != 0 ? "" : str4, (i3 & 128) != 0 ? 0 : i, (i3 & 256) == 0 ? i2 : 0);
    }

    public final long getId() {
        return this.id;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final long getCountryId() {
        return this.countryId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getFlagURL() {
        return this.flagURL;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }

    public final int getCountEventsLine() {
        return this.countEventsLine;
    }
}
