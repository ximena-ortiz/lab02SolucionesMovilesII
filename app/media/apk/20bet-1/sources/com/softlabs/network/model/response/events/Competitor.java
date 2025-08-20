package com.softlabs.network.model.response.events;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Competitor.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\tHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/softlabs/network/model/response/events/Competitor;", "", "id", "", "name", "", "countryId", "abbreviation", "gender", "", "(JLjava/lang/String;JLjava/lang/String;I)V", "getAbbreviation", "()Ljava/lang/String;", "getCountryId", "()J", "getGender", "()I", "getId", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Competitor {
    private final String abbreviation;
    private final long countryId;
    private final int gender;
    private final long id;
    private final String name;

    public Competitor() {
        this(0L, null, 0L, null, 0, 31, null);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.countryId;
    }

    public final String component4() {
        return this.abbreviation;
    }

    public final int component5() {
        return this.gender;
    }

    public final Competitor copy(long j, String name, long j2, String abbreviation, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        return new Competitor(j, name, j2, abbreviation, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Competitor) {
            Competitor competitor = (Competitor) obj;
            return this.id == competitor.id && Intrinsics.areEqual(this.name, competitor.name) && this.countryId == competitor.countryId && Intrinsics.areEqual(this.abbreviation, competitor.abbreviation) && this.gender == competitor.gender;
        }
        return false;
    }

    public int hashCode() {
        return (((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.countryId)) * 31) + this.abbreviation.hashCode()) * 31) + this.gender;
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        long j2 = this.countryId;
        String str2 = this.abbreviation;
        int i = this.gender;
        return "Competitor(id=" + j + ", name=" + str + ", countryId=" + j2 + ", abbreviation=" + str2 + ", gender=" + i + ")";
    }

    public Competitor(long j, String name, long j2, String abbreviation, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(abbreviation, "abbreviation");
        this.id = j;
        this.name = name;
        this.countryId = j2;
        this.abbreviation = abbreviation;
        this.gender = i;
    }

    public /* synthetic */ Competitor(long j, String str, long j2, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j, (i2 & 2) != 0 ? "" : str, (i2 & 4) == 0 ? j2 : 0L, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? 0 : i);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getCountryId() {
        return this.countryId;
    }

    public final String getAbbreviation() {
        return this.abbreviation;
    }

    public final int getGender() {
        return this.gender;
    }
}
