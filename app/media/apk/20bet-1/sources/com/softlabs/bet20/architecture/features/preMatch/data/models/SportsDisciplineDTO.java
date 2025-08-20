package com.softlabs.bet20.architecture.features.preMatch.data.models;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SportListItemModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J[\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0001J\u0013\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0007HÖ\u0001J\t\u0010+\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportsDisciplineDTO;", "", "id", "", "name", "", "countEvents", "", "countEventsLive", "selected", "", "leaguesList", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/SportLeague;", "countryList", "(JLjava/lang/String;IIZLjava/util/List;Ljava/util/List;)V", "getCountEvents", "()I", "getCountEventsLive", "getCountryList", "()Ljava/util/List;", "setCountryList", "(Ljava/util/List;)V", "getId", "()J", "getLeaguesList", "getName", "()Ljava/lang/String;", "getSelected", "()Z", "setSelected", "(Z)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SportsDisciplineDTO {
    public static final int $stable = 8;
    private final int countEvents;
    private final int countEventsLive;
    private List<SportLeague> countryList;
    private final long id;
    private final List<SportLeague> leaguesList;
    private final String name;
    private boolean selected;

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
        return this.countEventsLive;
    }

    public final boolean component5() {
        return this.selected;
    }

    public final List<SportLeague> component6() {
        return this.leaguesList;
    }

    public final List<SportLeague> component7() {
        return this.countryList;
    }

    public final SportsDisciplineDTO copy(long j, String name, int i, int i2, boolean z, List<SportLeague> leaguesList, List<SportLeague> countryList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(leaguesList, "leaguesList");
        Intrinsics.checkNotNullParameter(countryList, "countryList");
        return new SportsDisciplineDTO(j, name, i, i2, z, leaguesList, countryList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SportsDisciplineDTO) {
            SportsDisciplineDTO sportsDisciplineDTO = (SportsDisciplineDTO) obj;
            return this.id == sportsDisciplineDTO.id && Intrinsics.areEqual(this.name, sportsDisciplineDTO.name) && this.countEvents == sportsDisciplineDTO.countEvents && this.countEventsLive == sportsDisciplineDTO.countEventsLive && this.selected == sportsDisciplineDTO.selected && Intrinsics.areEqual(this.leaguesList, sportsDisciplineDTO.leaguesList) && Intrinsics.areEqual(this.countryList, sportsDisciplineDTO.countryList);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.countEvents) * 31) + this.countEventsLive) * 31;
        boolean z = this.selected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((((m + i) * 31) + this.leaguesList.hashCode()) * 31) + this.countryList.hashCode();
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        int i = this.countEvents;
        int i2 = this.countEventsLive;
        boolean z = this.selected;
        List<SportLeague> list = this.leaguesList;
        List<SportLeague> list2 = this.countryList;
        return "SportsDisciplineDTO(id=" + j + ", name=" + str + ", countEvents=" + i + ", countEventsLive=" + i2 + ", selected=" + z + ", leaguesList=" + list + ", countryList=" + list2 + ")";
    }

    public SportsDisciplineDTO(long j, String name, int i, int i2, boolean z, List<SportLeague> leaguesList, List<SportLeague> countryList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(leaguesList, "leaguesList");
        Intrinsics.checkNotNullParameter(countryList, "countryList");
        this.id = j;
        this.name = name;
        this.countEvents = i;
        this.countEventsLive = i2;
        this.selected = z;
        this.leaguesList = leaguesList;
        this.countryList = countryList;
    }

    public /* synthetic */ SportsDisciplineDTO(long j, String str, int i, int i2, boolean z, List list, List list2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, (i3 & 16) != 0 ? false : z, list, list2);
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

    public final int getCountEventsLive() {
        return this.countEventsLive;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final List<SportLeague> getLeaguesList() {
        return this.leaguesList;
    }

    public final List<SportLeague> getCountryList() {
        return this.countryList;
    }

    public final void setCountryList(List<SportLeague> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.countryList = list;
    }
}
