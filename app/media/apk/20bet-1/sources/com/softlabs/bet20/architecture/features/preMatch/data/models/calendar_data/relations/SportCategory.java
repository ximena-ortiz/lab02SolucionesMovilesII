package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.relations;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportCategory.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\\\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\tHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015¨\u0006&"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/SportCategory;", "", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "", "countryId", "", "flag", "flagURL", "id", "", "name", GlobalKt.ARG_SPORT_ID, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)V", "getCountryCode", "()Ljava/lang/String;", "getCountryId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFlag", "getFlagURL", "getId", "()J", "getName", "getSportId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;J)Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/SportCategory;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportCategory {
    public static final int $stable = 0;
    private final String countryCode;
    private final Integer countryId;
    private final String flag;
    private final String flagURL;
    private final long id;
    private final String name;
    private final long sportId;

    public final String component1() {
        return this.countryCode;
    }

    public final Integer component2() {
        return this.countryId;
    }

    public final String component3() {
        return this.flag;
    }

    public final String component4() {
        return this.flagURL;
    }

    public final long component5() {
        return this.id;
    }

    public final String component6() {
        return this.name;
    }

    public final long component7() {
        return this.sportId;
    }

    public final SportCategory copy(String str, Integer num, String str2, String str3, long j, String name, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SportCategory(str, num, str2, str3, j, name, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportCategory) {
            SportCategory sportCategory = (SportCategory) obj;
            return Intrinsics.areEqual(this.countryCode, sportCategory.countryCode) && Intrinsics.areEqual(this.countryId, sportCategory.countryId) && Intrinsics.areEqual(this.flag, sportCategory.flag) && Intrinsics.areEqual(this.flagURL, sportCategory.flagURL) && this.id == sportCategory.id && Intrinsics.areEqual(this.name, sportCategory.name) && this.sportId == sportCategory.sportId;
        }
        return false;
    }

    public int hashCode() {
        String str = this.countryCode;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.countryId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.flag;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.flagURL;
        return ((((((hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.id)) * 31) + this.name.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId);
    }

    public String toString() {
        String str = this.countryCode;
        Integer num = this.countryId;
        String str2 = this.flag;
        String str3 = this.flagURL;
        long j = this.id;
        String str4 = this.name;
        long j2 = this.sportId;
        return "SportCategory(countryCode=" + str + ", countryId=" + num + ", flag=" + str2 + ", flagURL=" + str3 + ", id=" + j + ", name=" + str4 + ", sportId=" + j2 + ")";
    }

    public SportCategory(String str, Integer num, String str2, String str3, long j, String name, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.countryCode = str;
        this.countryId = num;
        this.flag = str2;
        this.flagURL = str3;
        this.id = j;
        this.name = name;
        this.sportId = j2;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Integer getCountryId() {
        return this.countryId;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getFlagURL() {
        return this.flagURL;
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
}
