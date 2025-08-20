package com.softlabs.network.model.response.coupon;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SeasonItem.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0010HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0083\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010,\u001a\u00020\u00102\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\bHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00060"}, d2 = {"Lcom/softlabs/network/model/response/coupon/SeasonItem;", "", "seasonId", "", "name", "", "sport", GlobalKt.ARG_SPORT_ID, "", "sportCategory", "sportCategoryId", "league", "leagueId", "startDate", "endDate", "isOutright", "", "(JLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Z)V", "getEndDate", "()Ljava/lang/String;", "()Z", "getLeague", "getLeagueId", "()J", "getName", "getSeasonId", "getSport", "getSportCategory", "getSportCategoryId", "()I", "getSportId", "getStartDate", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SeasonItem {
    private final String endDate;
    private final boolean isOutright;
    private final String league;
    private final long leagueId;
    private final String name;
    @SerializedName("id")
    private final long seasonId;
    private final String sport;
    private final String sportCategory;
    private final int sportCategoryId;
    private final int sportId;
    private final String startDate;

    public final long component1() {
        return this.seasonId;
    }

    public final String component10() {
        return this.endDate;
    }

    public final boolean component11() {
        return this.isOutright;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.sport;
    }

    public final int component4() {
        return this.sportId;
    }

    public final String component5() {
        return this.sportCategory;
    }

    public final int component6() {
        return this.sportCategoryId;
    }

    public final String component7() {
        return this.league;
    }

    public final long component8() {
        return this.leagueId;
    }

    public final String component9() {
        return this.startDate;
    }

    public final SeasonItem copy(long j, String str, String str2, int i, String str3, int i2, String str4, long j2, String str5, String str6, boolean z) {
        return new SeasonItem(j, str, str2, i, str3, i2, str4, j2, str5, str6, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SeasonItem) {
            SeasonItem seasonItem = (SeasonItem) obj;
            return this.seasonId == seasonItem.seasonId && Intrinsics.areEqual(this.name, seasonItem.name) && Intrinsics.areEqual(this.sport, seasonItem.sport) && this.sportId == seasonItem.sportId && Intrinsics.areEqual(this.sportCategory, seasonItem.sportCategory) && this.sportCategoryId == seasonItem.sportCategoryId && Intrinsics.areEqual(this.league, seasonItem.league) && this.leagueId == seasonItem.leagueId && Intrinsics.areEqual(this.startDate, seasonItem.startDate) && Intrinsics.areEqual(this.endDate, seasonItem.endDate) && this.isOutright == seasonItem.isOutright;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.seasonId) * 31;
        String str = this.name;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sport;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.sportId) * 31;
        String str3 = this.sportCategory;
        int hashCode3 = (((hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.sportCategoryId) * 31;
        String str4 = this.league;
        int hashCode4 = (((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId)) * 31;
        String str5 = this.startDate;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.endDate;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.isOutright;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode6 + i;
    }

    public String toString() {
        long j = this.seasonId;
        String str = this.name;
        String str2 = this.sport;
        int i = this.sportId;
        String str3 = this.sportCategory;
        int i2 = this.sportCategoryId;
        String str4 = this.league;
        long j2 = this.leagueId;
        String str5 = this.startDate;
        String str6 = this.endDate;
        boolean z = this.isOutright;
        return "SeasonItem(seasonId=" + j + ", name=" + str + ", sport=" + str2 + ", sportId=" + i + ", sportCategory=" + str3 + ", sportCategoryId=" + i2 + ", league=" + str4 + ", leagueId=" + j2 + ", startDate=" + str5 + ", endDate=" + str6 + ", isOutright=" + z + ")";
    }

    public SeasonItem(long j, String str, String str2, int i, String str3, int i2, String str4, long j2, String str5, String str6, boolean z) {
        this.seasonId = j;
        this.name = str;
        this.sport = str2;
        this.sportId = i;
        this.sportCategory = str3;
        this.sportCategoryId = i2;
        this.league = str4;
        this.leagueId = j2;
        this.startDate = str5;
        this.endDate = str6;
        this.isOutright = z;
    }

    public final long getSeasonId() {
        return this.seasonId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSport() {
        return this.sport;
    }

    public final int getSportId() {
        return this.sportId;
    }

    public final String getSportCategory() {
        return this.sportCategory;
    }

    public final int getSportCategoryId() {
        return this.sportCategoryId;
    }

    public final String getLeague() {
        return this.league;
    }

    public final long getLeagueId() {
        return this.leagueId;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final boolean isOutright() {
        return this.isOutright;
    }
}
