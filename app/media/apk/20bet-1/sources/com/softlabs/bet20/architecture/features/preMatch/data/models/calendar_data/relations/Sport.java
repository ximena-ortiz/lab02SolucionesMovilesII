package com.softlabs.bet20.architecture.features.preMatch.data.models.calendar_data.relations;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Sport.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/calendar_data/relations/Sport;", "", "alias", "", "id", "", "name", "(Ljava/lang/String;JLjava/lang/String;)V", "getAlias", "()Ljava/lang/String;", "getId", "()J", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Sport {
    public static final int $stable = 0;
    private final String alias;
    private final long id;
    private final String name;

    public static /* synthetic */ Sport copy$default(Sport sport, String str, long j, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sport.alias;
        }
        if ((i & 2) != 0) {
            j = sport.id;
        }
        if ((i & 4) != 0) {
            str2 = sport.name;
        }
        return sport.copy(str, j, str2);
    }

    public final String component1() {
        return this.alias;
    }

    public final long component2() {
        return this.id;
    }

    public final String component3() {
        return this.name;
    }

    public final Sport copy(String str, long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Sport(str, j, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Sport) {
            Sport sport = (Sport) obj;
            return Intrinsics.areEqual(this.alias, sport.alias) && this.id == sport.id && Intrinsics.areEqual(this.name, sport.name);
        }
        return false;
    }

    public int hashCode() {
        String str = this.alias;
        return ((((str == null ? 0 : str.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.id)) * 31) + this.name.hashCode();
    }

    public String toString() {
        String str = this.alias;
        long j = this.id;
        String str2 = this.name;
        return "Sport(alias=" + str + ", id=" + j + ", name=" + str2 + ")";
    }

    public Sport(String str, long j, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.alias = str;
        this.id = j;
        this.name = name;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }
}
