package com.softlabs.network.model.response.common;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportWithCounts.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/softlabs/network/model/response/common/SportWithCounts;", "", "id", "", "name", "", "countEvents", "", "countOutrights", "(JLjava/lang/String;II)V", "getCountEvents", "()I", "getCountOutrights", "getId", "()J", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportWithCounts {
    private final int countEvents;
    private final int countOutrights;
    private final long id;
    private final String name;

    public SportWithCounts() {
        this(0L, null, 0, 0, 15, null);
    }

    public static /* synthetic */ SportWithCounts copy$default(SportWithCounts sportWithCounts, long j, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = sportWithCounts.id;
        }
        long j2 = j;
        if ((i3 & 2) != 0) {
            str = sportWithCounts.name;
        }
        String str2 = str;
        if ((i3 & 4) != 0) {
            i = sportWithCounts.countEvents;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = sportWithCounts.countOutrights;
        }
        return sportWithCounts.copy(j2, str2, i4, i2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.countEvents;
    }

    public final int component4() {
        return this.countOutrights;
    }

    public final SportWithCounts copy(long j, String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new SportWithCounts(j, name, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportWithCounts) {
            SportWithCounts sportWithCounts = (SportWithCounts) obj;
            return this.id == sportWithCounts.id && Intrinsics.areEqual(this.name, sportWithCounts.name) && this.countEvents == sportWithCounts.countEvents && this.countOutrights == sportWithCounts.countOutrights;
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.countEvents) * 31) + this.countOutrights;
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        int i = this.countEvents;
        int i2 = this.countOutrights;
        return "SportWithCounts(id=" + j + ", name=" + str + ", countEvents=" + i + ", countOutrights=" + i2 + ")";
    }

    public SportWithCounts(long j, String name, int i, int i2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.countEvents = i;
        this.countOutrights = i2;
    }

    public /* synthetic */ SportWithCounts(long j, String str, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final int getCountEvents() {
        return this.countEvents;
    }

    public final int getCountOutrights() {
        return this.countOutrights;
    }
}
