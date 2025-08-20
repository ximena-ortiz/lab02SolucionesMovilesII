package com.softlabs.bet20.architecture.features.lobby.domain;

import com.softlabs.bet20.architecture.features.fullLeague.data.FullLeagueRepositoryKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LobbyDomainModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/lobby/domain/NumberOfSports;", "", "()V", "count", "", FullLeagueRepositoryKt.RELATION_SPORTS, "", "", "(ILjava/util/List;)V", "getCount", "()I", "getSports", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class NumberOfSports {
    public static final int $stable = 8;
    private final int count;
    private final List<Long> sports;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NumberOfSports copy$default(NumberOfSports numberOfSports, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = numberOfSports.count;
        }
        if ((i2 & 2) != 0) {
            list = numberOfSports.sports;
        }
        return numberOfSports.copy(i, list);
    }

    public final int component1() {
        return this.count;
    }

    public final List<Long> component2() {
        return this.sports;
    }

    public final NumberOfSports copy(int i, List<Long> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        return new NumberOfSports(i, sports);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof NumberOfSports) {
            NumberOfSports numberOfSports = (NumberOfSports) obj;
            return this.count == numberOfSports.count && Intrinsics.areEqual(this.sports, numberOfSports.sports);
        }
        return false;
    }

    public int hashCode() {
        return (this.count * 31) + this.sports.hashCode();
    }

    public String toString() {
        int i = this.count;
        List<Long> list = this.sports;
        return "NumberOfSports(count=" + i + ", sports=" + list + ")";
    }

    public NumberOfSports(int i, List<Long> sports) {
        Intrinsics.checkNotNullParameter(sports, "sports");
        this.count = i;
        this.sports = sports;
    }

    public final int getCount() {
        return this.count;
    }

    public final List<Long> getSports() {
        return this.sports;
    }

    public NumberOfSports() {
        this(0, CollectionsKt.emptyList());
    }
}
