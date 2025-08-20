package com.softlabs.bet20.architecture.core.common.eventlist.domain;

import kotlin.Metadata;
/* compiled from: EventListDomainData.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/OutrightDataDomainModel;", "", "hasOutrights", "", "leagueId", "", "(ZJ)V", "getHasOutrights", "()Z", "getLeagueId", "()J", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightDataDomainModel {
    public static final int $stable = 0;
    private final boolean hasOutrights;
    private final long leagueId;

    public static /* synthetic */ OutrightDataDomainModel copy$default(OutrightDataDomainModel outrightDataDomainModel, boolean z, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            z = outrightDataDomainModel.hasOutrights;
        }
        if ((i & 2) != 0) {
            j = outrightDataDomainModel.leagueId;
        }
        return outrightDataDomainModel.copy(z, j);
    }

    public final boolean component1() {
        return this.hasOutrights;
    }

    public final long component2() {
        return this.leagueId;
    }

    public final OutrightDataDomainModel copy(boolean z, long j) {
        return new OutrightDataDomainModel(z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightDataDomainModel) {
            OutrightDataDomainModel outrightDataDomainModel = (OutrightDataDomainModel) obj;
            return this.hasOutrights == outrightDataDomainModel.hasOutrights && this.leagueId == outrightDataDomainModel.leagueId;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.hasOutrights;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.leagueId);
    }

    public String toString() {
        boolean z = this.hasOutrights;
        long j = this.leagueId;
        return "OutrightDataDomainModel(hasOutrights=" + z + ", leagueId=" + j + ")";
    }

    public OutrightDataDomainModel(boolean z, long j) {
        this.hasOutrights = z;
        this.leagueId = j;
    }

    public final boolean getHasOutrights() {
        return this.hasOutrights;
    }

    public final long getLeagueId() {
        return this.leagueId;
    }
}
