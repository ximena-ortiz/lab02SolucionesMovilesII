package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventCompetitor;", "", "id", "", "name", "", "logo", "(JLjava/lang/String;Ljava/lang/String;)V", "getId", "()J", "getLogo", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventCompetitor {
    public static final int $stable = 0;
    private final long id;
    private final String logo;
    private final String name;

    public FullEventCompetitor() {
        this(0L, null, null, 7, null);
    }

    public static /* synthetic */ FullEventCompetitor copy$default(FullEventCompetitor fullEventCompetitor, long j, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = fullEventCompetitor.id;
        }
        if ((i & 2) != 0) {
            str = fullEventCompetitor.name;
        }
        if ((i & 4) != 0) {
            str2 = fullEventCompetitor.logo;
        }
        return fullEventCompetitor.copy(j, str, str2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.logo;
    }

    public final FullEventCompetitor copy(long j, String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new FullEventCompetitor(j, name, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventCompetitor) {
            FullEventCompetitor fullEventCompetitor = (FullEventCompetitor) obj;
            return this.id == fullEventCompetitor.id && Intrinsics.areEqual(this.name, fullEventCompetitor.name) && Intrinsics.areEqual(this.logo, fullEventCompetitor.logo);
        }
        return false;
    }

    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.logo;
        return m + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        String str2 = this.logo;
        return "FullEventCompetitor(id=" + j + ", name=" + str + ", logo=" + str2 + ")";
    }

    public FullEventCompetitor(long j, String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.logo = str;
    }

    public /* synthetic */ FullEventCompetitor(long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getLogo() {
        return this.logo;
    }
}
