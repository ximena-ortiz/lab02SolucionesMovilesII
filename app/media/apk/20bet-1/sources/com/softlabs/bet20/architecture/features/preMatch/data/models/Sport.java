package com.softlabs.bet20.architecture.features.preMatch.data.models;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.preMatch.League;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Sport.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0003JW\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rHÆ\u0001J\u0013\u0010(\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "", "id", "", "name", "", "countEvents", "", "countOutrights", "countEventsLive", "selected", "", "leagues", "", "Lcom/softlabs/network/model/response/preMatch/League;", "(JLjava/lang/String;IIIZLjava/util/List;)V", "getCountEvents", "()I", "getCountEventsLive", "getCountOutrights", "getId", "()J", "getLeagues", "()Ljava/util/List;", "setLeagues", "(Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getSelected", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Sport {
    public static final int $stable = 8;
    private final int countEvents;
    private final int countEventsLive;
    private final int countOutrights;
    private final long id;
    private List<League> leagues;
    private final String name;
    private boolean selected;

    public Sport() {
        this(0L, null, 0, 0, 0, false, null, 127, null);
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

    public final int component5() {
        return this.countEventsLive;
    }

    public final boolean component6() {
        return this.selected;
    }

    public final List<League> component7() {
        return this.leagues;
    }

    public final Sport copy(long j, String name, int i, int i2, int i3, boolean z, List<League> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new Sport(j, name, i, i2, i3, z, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Sport) {
            Sport sport = (Sport) obj;
            return this.id == sport.id && Intrinsics.areEqual(this.name, sport.name) && this.countEvents == sport.countEvents && this.countOutrights == sport.countOutrights && this.countEventsLive == sport.countEventsLive && this.selected == sport.selected && Intrinsics.areEqual(this.leagues, sport.leagues);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.countEvents) * 31) + this.countOutrights) * 31) + this.countEventsLive) * 31;
        boolean z = this.selected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (m + i) * 31;
        List<League> list = this.leagues;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        int i = this.countEvents;
        int i2 = this.countOutrights;
        int i3 = this.countEventsLive;
        boolean z = this.selected;
        List<League> list = this.leagues;
        return "Sport(id=" + j + ", name=" + str + ", countEvents=" + i + ", countOutrights=" + i2 + ", countEventsLive=" + i3 + ", selected=" + z + ", leagues=" + list + ")";
    }

    public Sport(long j, String name, int i, int i2, int i3, boolean z, List<League> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.countEvents = i;
        this.countOutrights = i2;
        this.countEventsLive = i3;
        this.selected = z;
        this.leagues = list;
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

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public /* synthetic */ Sport(long j, String str, int i, int i2, int i3, boolean z, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? 0 : i, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) == 0 ? z : false, (i4 & 64) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<League> getLeagues() {
        return this.leagues;
    }

    public final void setLeagues(List<League> list) {
        this.leagues = list;
    }
}
