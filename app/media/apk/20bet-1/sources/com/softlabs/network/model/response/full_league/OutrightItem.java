package com.softlabs.network.model.response.full_league;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J_\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0005HÖ\u0001J\t\u0010&\u001a\u00020\nHÖ\u0001R\u0013\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015¨\u0006'"}, d2 = {"Lcom/softlabs/network/model/response/full_league/OutrightItem;", "", "id", "", "type", "", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "leagueId", "name", "", "startDate", "endDate", "(JIJIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEndDate", "()Ljava/lang/String;", "getId", "()J", "getLeagueId", "getName", "getSportCategoryId", "()I", "getSportId", "getStartDate", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightItem {
    private final String endDate;
    private final long id;
    private final long leagueId;
    private final String name;
    private final int sportCategoryId;
    private final long sportId;
    private final String startDate;
    private final int type;

    public final long component1() {
        return this.id;
    }

    public final int component2() {
        return this.type;
    }

    public final long component3() {
        return this.sportId;
    }

    public final int component4() {
        return this.sportCategoryId;
    }

    public final long component5() {
        return this.leagueId;
    }

    public final String component6() {
        return this.name;
    }

    public final String component7() {
        return this.startDate;
    }

    public final String component8() {
        return this.endDate;
    }

    public final OutrightItem copy(long j, int i, long j2, int i2, long j3, String str, String str2, String str3) {
        return new OutrightItem(j, i, j2, i2, j3, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightItem) {
            OutrightItem outrightItem = (OutrightItem) obj;
            return this.id == outrightItem.id && this.type == outrightItem.type && this.sportId == outrightItem.sportId && this.sportCategoryId == outrightItem.sportCategoryId && this.leagueId == outrightItem.leagueId && Intrinsics.areEqual(this.name, outrightItem.name) && Intrinsics.areEqual(this.startDate, outrightItem.startDate) && Intrinsics.areEqual(this.endDate, outrightItem.endDate);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.type) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + this.sportCategoryId) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31;
        String str = this.name;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.startDate;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDate;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        int i = this.type;
        long j2 = this.sportId;
        int i2 = this.sportCategoryId;
        long j3 = this.leagueId;
        String str = this.name;
        String str2 = this.startDate;
        String str3 = this.endDate;
        return "OutrightItem(id=" + j + ", type=" + i + ", sportId=" + j2 + ", sportCategoryId=" + i2 + ", leagueId=" + j3 + ", name=" + str + ", startDate=" + str2 + ", endDate=" + str3 + ")";
    }

    public OutrightItem(long j, int i, long j2, int i2, long j3, String str, String str2, String str3) {
        this.id = j;
        this.type = i;
        this.sportId = j2;
        this.sportCategoryId = i2;
        this.leagueId = j3;
        this.name = str;
        this.startDate = str2;
        this.endDate = str3;
    }

    public final long getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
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

    public final String getName() {
        return this.name;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }
}
