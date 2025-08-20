package com.softlabs.network.model.response.forecast.forecastHistory;

import com.softlabs.network.model.response.forecast.forecastActive.ForecastEvent;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ForecastHistory.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BI\u00122\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ5\u0010\u000f\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u0007HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0003JQ\u0010\u0011\u001a\u00020\u000024\b\u0002\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R=\u0010\u0002\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u00010\u0003j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0018\u0001`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/softlabs/network/model/response/forecast/forecastHistory/ForecastHistory;", "", "events", "Ljava/util/HashMap;", "", "", "Lcom/softlabs/network/model/response/forecast/forecastActive/ForecastEvent;", "Lkotlin/collections/HashMap;", "forecasts", "Lcom/softlabs/network/model/response/forecast/forecastHistory/Forecast;", "(Ljava/util/HashMap;Ljava/util/List;)V", "getEvents", "()Ljava/util/HashMap;", "getForecasts", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastHistory {
    private final HashMap<Integer, List<ForecastEvent>> events;
    private final List<Forecast> forecasts;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ForecastHistory copy$default(ForecastHistory forecastHistory, HashMap hashMap, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            hashMap = forecastHistory.events;
        }
        if ((i & 2) != 0) {
            list = forecastHistory.forecasts;
        }
        return forecastHistory.copy(hashMap, list);
    }

    public final HashMap<Integer, List<ForecastEvent>> component1() {
        return this.events;
    }

    public final List<Forecast> component2() {
        return this.forecasts;
    }

    public final ForecastHistory copy(HashMap<Integer, List<ForecastEvent>> hashMap, List<Forecast> list) {
        return new ForecastHistory(hashMap, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForecastHistory) {
            ForecastHistory forecastHistory = (ForecastHistory) obj;
            return Intrinsics.areEqual(this.events, forecastHistory.events) && Intrinsics.areEqual(this.forecasts, forecastHistory.forecasts);
        }
        return false;
    }

    public int hashCode() {
        HashMap<Integer, List<ForecastEvent>> hashMap = this.events;
        int hashCode = (hashMap == null ? 0 : hashMap.hashCode()) * 31;
        List<Forecast> list = this.forecasts;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        HashMap<Integer, List<ForecastEvent>> hashMap = this.events;
        List<Forecast> list = this.forecasts;
        return "ForecastHistory(events=" + hashMap + ", forecasts=" + list + ")";
    }

    public ForecastHistory(HashMap<Integer, List<ForecastEvent>> hashMap, List<Forecast> list) {
        this.events = hashMap;
        this.forecasts = list;
    }

    public final HashMap<Integer, List<ForecastEvent>> getEvents() {
        return this.events;
    }

    public final List<Forecast> getForecasts() {
        return this.forecasts;
    }
}
