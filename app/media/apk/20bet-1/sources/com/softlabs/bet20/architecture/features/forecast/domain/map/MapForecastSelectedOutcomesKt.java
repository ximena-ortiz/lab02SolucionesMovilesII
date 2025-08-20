package com.softlabs.bet20.architecture.features.forecast.domain.map;

import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastSelectedOutcome;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: MapForecastSelectedOutcomes.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u0006*\b\u0012\u0004\u0012\u00020\b0\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"FORECAST_OUTCOME_INDEX_2", "", "FORECAST_OUTCOME_INDEX_X", "mapForecastSelectedOutcomes", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastSelectedOutcome;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MapForecastSelectedOutcomesKt {
    private static final long FORECAST_OUTCOME_INDEX_2 = 2;
    private static final long FORECAST_OUTCOME_INDEX_X = 0;

    public static final HashMap<String, Long> mapForecastSelectedOutcomes(List<ForecastSelectedOutcome> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ForecastSelectedOutcome> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
        for (ForecastSelectedOutcome forecastSelectedOutcome : list2) {
            String valueOf = String.valueOf(forecastSelectedOutcome.getEventId());
            long outcomeId = forecastSelectedOutcome.getOutcomeId();
            long j = 1;
            if (!(outcomeId == 1 || outcomeId == 4)) {
                j = outcomeId == 3 || outcomeId == 5 ? 2L : 0L;
            }
            Pair pair = TuplesKt.to(valueOf, Long.valueOf(j));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
