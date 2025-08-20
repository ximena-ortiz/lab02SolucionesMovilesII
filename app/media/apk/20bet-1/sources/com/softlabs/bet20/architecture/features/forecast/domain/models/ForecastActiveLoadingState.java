package com.softlabs.bet20.architecture.features.forecast.domain.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ForecastActiveLoadingState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastActiveLoadingState;", "", "(Ljava/lang/String;I)V", "FROM_LOBBY", "FROM_FORECAST", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastActiveLoadingState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ForecastActiveLoadingState[] $VALUES;
    public static final ForecastActiveLoadingState FROM_LOBBY = new ForecastActiveLoadingState("FROM_LOBBY", 0);
    public static final ForecastActiveLoadingState FROM_FORECAST = new ForecastActiveLoadingState("FROM_FORECAST", 1);

    private static final /* synthetic */ ForecastActiveLoadingState[] $values() {
        return new ForecastActiveLoadingState[]{FROM_LOBBY, FROM_FORECAST};
    }

    public static EnumEntries<ForecastActiveLoadingState> getEntries() {
        return $ENTRIES;
    }

    public static ForecastActiveLoadingState valueOf(String str) {
        return (ForecastActiveLoadingState) Enum.valueOf(ForecastActiveLoadingState.class, str);
    }

    public static ForecastActiveLoadingState[] values() {
        return (ForecastActiveLoadingState[]) $VALUES.clone();
    }

    private ForecastActiveLoadingState(String str, int i) {
    }

    static {
        ForecastActiveLoadingState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
