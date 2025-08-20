package com.softlabs.bet20.architecture.features.forecast.presentation.models;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastOutcomesData.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J$\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastSelectedOutcome;", "", GlobalKt.ARG_EVENT_ID, "", "outcomeId", "(Ljava/lang/Long;J)V", "getEventId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOutcomeId", "()J", "component1", "component2", "copy", "(Ljava/lang/Long;J)Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastSelectedOutcome;", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastSelectedOutcome {
    public static final int $stable = 0;
    private final Long eventId;
    private final long outcomeId;

    public static /* synthetic */ ForecastSelectedOutcome copy$default(ForecastSelectedOutcome forecastSelectedOutcome, Long l, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            l = forecastSelectedOutcome.eventId;
        }
        if ((i & 2) != 0) {
            j = forecastSelectedOutcome.outcomeId;
        }
        return forecastSelectedOutcome.copy(l, j);
    }

    public final Long component1() {
        return this.eventId;
    }

    public final long component2() {
        return this.outcomeId;
    }

    public final ForecastSelectedOutcome copy(Long l, long j) {
        return new ForecastSelectedOutcome(l, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastSelectedOutcome) {
            ForecastSelectedOutcome forecastSelectedOutcome = (ForecastSelectedOutcome) obj;
            return Intrinsics.areEqual(this.eventId, forecastSelectedOutcome.eventId) && this.outcomeId == forecastSelectedOutcome.outcomeId;
        }
        return false;
    }

    public int hashCode() {
        Long l = this.eventId;
        return ((l == null ? 0 : l.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId);
    }

    public String toString() {
        Long l = this.eventId;
        long j = this.outcomeId;
        return "ForecastSelectedOutcome(eventId=" + l + ", outcomeId=" + j + ")";
    }

    public ForecastSelectedOutcome(Long l, long j) {
        this.eventId = l;
        this.outcomeId = j;
    }

    public final Long getEventId() {
        return this.eventId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }
}
