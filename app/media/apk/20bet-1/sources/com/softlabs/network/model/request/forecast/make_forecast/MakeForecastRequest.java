package com.softlabs.network.model.request.forecast.make_forecast;

import java.util.HashMap;
import kotlin.Metadata;
/* compiled from: MakeForecastRequest.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012&\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\u0002\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR1\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005j\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u0001`\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/softlabs/network/model/request/forecast/make_forecast/MakeForecastRequest;", "", "forecastId", "", "outcomes", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "(Ljava/lang/Integer;Ljava/util/HashMap;)V", "getForecastId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getOutcomes", "()Ljava/util/HashMap;", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MakeForecastRequest {
    private final Integer forecastId;
    private final HashMap<String, Long> outcomes;

    public MakeForecastRequest(Integer num, HashMap<String, Long> hashMap) {
        this.forecastId = num;
        this.outcomes = hashMap;
    }

    public final Integer getForecastId() {
        return this.forecastId;
    }

    public final HashMap<String, Long> getOutcomes() {
        return this.outcomes;
    }
}
