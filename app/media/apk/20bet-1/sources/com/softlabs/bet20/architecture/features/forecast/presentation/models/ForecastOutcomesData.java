package com.softlabs.bet20.architecture.features.forecast.presentation.models;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastOutcomesData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastOutcomesData;", "", "forecastSelectedOutcomeList", "", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastSelectedOutcome;", "eventState", "Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState$Success;", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState$Success;)V", "getEventState", "()Lcom/softlabs/bet20/architecture/core/common/eventlist/domain/EventState$Success;", "getForecastSelectedOutcomeList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastOutcomesData {
    public static final int $stable = 8;
    private final EventState.Success eventState;
    private final List<ForecastSelectedOutcome> forecastSelectedOutcomeList;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ForecastOutcomesData copy$default(ForecastOutcomesData forecastOutcomesData, List list, EventState.Success success, int i, Object obj) {
        if ((i & 1) != 0) {
            list = forecastOutcomesData.forecastSelectedOutcomeList;
        }
        if ((i & 2) != 0) {
            success = forecastOutcomesData.eventState;
        }
        return forecastOutcomesData.copy(list, success);
    }

    public final List<ForecastSelectedOutcome> component1() {
        return this.forecastSelectedOutcomeList;
    }

    public final EventState.Success component2() {
        return this.eventState;
    }

    public final ForecastOutcomesData copy(List<ForecastSelectedOutcome> forecastSelectedOutcomeList, EventState.Success success) {
        Intrinsics.checkNotNullParameter(forecastSelectedOutcomeList, "forecastSelectedOutcomeList");
        return new ForecastOutcomesData(forecastSelectedOutcomeList, success);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastOutcomesData) {
            ForecastOutcomesData forecastOutcomesData = (ForecastOutcomesData) obj;
            return Intrinsics.areEqual(this.forecastSelectedOutcomeList, forecastOutcomesData.forecastSelectedOutcomeList) && Intrinsics.areEqual(this.eventState, forecastOutcomesData.eventState);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.forecastSelectedOutcomeList.hashCode() * 31;
        EventState.Success success = this.eventState;
        return hashCode + (success == null ? 0 : success.hashCode());
    }

    public String toString() {
        List<ForecastSelectedOutcome> list = this.forecastSelectedOutcomeList;
        EventState.Success success = this.eventState;
        return "ForecastOutcomesData(forecastSelectedOutcomeList=" + list + ", eventState=" + success + ")";
    }

    public ForecastOutcomesData(List<ForecastSelectedOutcome> forecastSelectedOutcomeList, EventState.Success success) {
        Intrinsics.checkNotNullParameter(forecastSelectedOutcomeList, "forecastSelectedOutcomeList");
        this.forecastSelectedOutcomeList = forecastSelectedOutcomeList;
        this.eventState = success;
    }

    public final List<ForecastSelectedOutcome> getForecastSelectedOutcomeList() {
        return this.forecastSelectedOutcomeList;
    }

    public final EventState.Success getEventState() {
        return this.eventState;
    }
}
