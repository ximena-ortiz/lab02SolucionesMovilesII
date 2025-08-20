package com.softlabs.bet20.architecture.features.forecast.presentation.epoxy.model;

import com.softlabs.bet20.architecture.features.forecast.data.models.Outcome;
import com.softlabs.core.domain.enums.ForecastHistoryStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OutcomesStatusWithForecastStatus.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/presentation/epoxy/model/OutcomesStatusWithForecastStatus;", "", "outcomesList", "", "Lcom/softlabs/bet20/architecture/features/forecast/data/models/Outcome;", "forecastStatus", "Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "(Ljava/util/List;Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;)V", "getForecastStatus", "()Lcom/softlabs/core/domain/enums/ForecastHistoryStatus;", "getOutcomesList", "()Ljava/util/List;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutcomesStatusWithForecastStatus {
    public static final int $stable = 8;
    private final ForecastHistoryStatus forecastStatus;
    private final List<Outcome> outcomesList;

    public OutcomesStatusWithForecastStatus(List<Outcome> outcomesList, ForecastHistoryStatus forecastStatus) {
        Intrinsics.checkNotNullParameter(outcomesList, "outcomesList");
        Intrinsics.checkNotNullParameter(forecastStatus, "forecastStatus");
        this.outcomesList = outcomesList;
        this.forecastStatus = forecastStatus;
    }

    public final List<Outcome> getOutcomesList() {
        return this.outcomesList;
    }

    public final ForecastHistoryStatus getForecastStatus() {
        return this.forecastStatus;
    }
}
