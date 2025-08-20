package com.softlabs.network.model.response.forecast.forecastActive;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastOutcomesWithEventId.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastOutcomesWithEventId;", "", "idEvent", "", "outcomesList", "", "Lcom/softlabs/network/model/response/forecast/forecastActive/Outcome;", "(Ljava/lang/Long;Ljava/util/List;)V", "getIdEvent", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOutcomesList", "()Ljava/util/List;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastOutcomesWithEventId {
    private final Long idEvent;
    private final List<Outcome> outcomesList;

    public ForecastOutcomesWithEventId(Long l, List<Outcome> outcomesList) {
        Intrinsics.checkNotNullParameter(outcomesList, "outcomesList");
        this.idEvent = l;
        this.outcomesList = outcomesList;
    }

    public final Long getIdEvent() {
        return this.idEvent;
    }

    public final List<Outcome> getOutcomesList() {
        return this.outcomesList;
    }
}
