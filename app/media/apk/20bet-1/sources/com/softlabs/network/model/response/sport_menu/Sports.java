package com.softlabs.network.model.response.sport_menu;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Sports.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/softlabs/network/model/response/sport_menu/Sports;", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "Lcom/softlabs/network/model/response/sport_menu/Sport;", "(Ljava/util/List;)V", "getSports", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Sports {
    @SerializedName(FullLeagueRepositoryKt.RELATION_SPORTS)
    private final List<Sport> sports;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Sports copy$default(Sports sports, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = sports.sports;
        }
        return sports.copy(list);
    }

    public final List<Sport> component1() {
        return this.sports;
    }

    public final Sports copy(List<Sport> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        return new Sports(sports);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Sports) && Intrinsics.areEqual(this.sports, ((Sports) obj).sports);
    }

    public int hashCode() {
        return this.sports.hashCode();
    }

    public String toString() {
        List<Sport> list = this.sports;
        return "Sports(sports=" + list + ")";
    }

    public Sports(List<Sport> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        this.sports = sports;
    }

    public final List<Sport> getSports() {
        return this.sports;
    }
}
