package com.softlabs.network.model.response.forecast.forecastActive;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: Outcome.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/Outcome;", "", "id", "", "marketId", "outcomeSelection", "", "(JJI)V", "getId", "()J", "getMarketId", "getOutcomeSelection", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Outcome {
    private final long id;
    private final long marketId;
    private final int outcomeSelection;

    public static /* synthetic */ Outcome copy$default(Outcome outcome, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = outcome.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = outcome.marketId;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = outcome.outcomeSelection;
        }
        return outcome.copy(j3, j4, i);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.marketId;
    }

    public final int component3() {
        return this.outcomeSelection;
    }

    public final Outcome copy(long j, long j2, int i) {
        return new Outcome(j, j2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Outcome) {
            Outcome outcome = (Outcome) obj;
            return this.id == outcome.id && this.marketId == outcome.marketId && this.outcomeSelection == outcome.outcomeSelection;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + this.outcomeSelection;
    }

    public String toString() {
        long j = this.id;
        long j2 = this.marketId;
        int i = this.outcomeSelection;
        return "Outcome(id=" + j + ", marketId=" + j2 + ", outcomeSelection=" + i + ")";
    }

    public Outcome(long j, long j2, int i) {
        this.id = j;
        this.marketId = j2;
        this.outcomeSelection = i;
    }

    public final long getId() {
        return this.id;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final int getOutcomeSelection() {
        return this.outcomeSelection;
    }
}
