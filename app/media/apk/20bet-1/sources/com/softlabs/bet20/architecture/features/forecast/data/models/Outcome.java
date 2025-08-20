package com.softlabs.bet20.architecture.features.forecast.data.models;

import com.softlabs.core.domain.enums.ForecastOutcomeHistoryStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Outcome.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0005HÆ\u0003J$\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/data/models/Outcome;", "", "id", "", "status", "Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "(Ljava/lang/Long;Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;)V", "getId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;", "component1", "component2", "copy", "(Ljava/lang/Long;Lcom/softlabs/core/domain/enums/ForecastOutcomeHistoryStatus;)Lcom/softlabs/bet20/architecture/features/forecast/data/models/Outcome;", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Outcome {
    public static final int $stable = 0;
    private final Long id;
    private final ForecastOutcomeHistoryStatus status;

    public static /* synthetic */ Outcome copy$default(Outcome outcome, Long l, ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus, int i, Object obj) {
        if ((i & 1) != 0) {
            l = outcome.id;
        }
        if ((i & 2) != 0) {
            forecastOutcomeHistoryStatus = outcome.status;
        }
        return outcome.copy(l, forecastOutcomeHistoryStatus);
    }

    public final Long component1() {
        return this.id;
    }

    public final ForecastOutcomeHistoryStatus component2() {
        return this.status;
    }

    public final Outcome copy(Long l, ForecastOutcomeHistoryStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new Outcome(l, status);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Outcome) {
            Outcome outcome = (Outcome) obj;
            return Intrinsics.areEqual(this.id, outcome.id) && this.status == outcome.status;
        }
        return false;
    }

    public int hashCode() {
        Long l = this.id;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        Long l = this.id;
        ForecastOutcomeHistoryStatus forecastOutcomeHistoryStatus = this.status;
        return "Outcome(id=" + l + ", status=" + forecastOutcomeHistoryStatus + ")";
    }

    public Outcome(Long l, ForecastOutcomeHistoryStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.id = l;
        this.status = status;
    }

    public final Long getId() {
        return this.id;
    }

    public final ForecastOutcomeHistoryStatus getStatus() {
        return this.status;
    }
}
