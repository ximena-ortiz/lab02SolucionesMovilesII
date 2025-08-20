package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PreMatchMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/TodayPreMatchMode;", "", "(Ljava/lang/String;I)V", "ALL_EVENTS", "LIVE", "MIN30", "H1", "H2", "H3", "H6", "H12", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TodayPreMatchMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TodayPreMatchMode[] $VALUES;
    public static final TodayPreMatchMode ALL_EVENTS = new TodayPreMatchMode("ALL_EVENTS", 0);
    public static final TodayPreMatchMode LIVE = new TodayPreMatchMode("LIVE", 1);
    public static final TodayPreMatchMode MIN30 = new TodayPreMatchMode("MIN30", 2);
    public static final TodayPreMatchMode H1 = new TodayPreMatchMode("H1", 3);
    public static final TodayPreMatchMode H2 = new TodayPreMatchMode("H2", 4);
    public static final TodayPreMatchMode H3 = new TodayPreMatchMode("H3", 5);
    public static final TodayPreMatchMode H6 = new TodayPreMatchMode("H6", 6);
    public static final TodayPreMatchMode H12 = new TodayPreMatchMode("H12", 7);

    private static final /* synthetic */ TodayPreMatchMode[] $values() {
        return new TodayPreMatchMode[]{ALL_EVENTS, LIVE, MIN30, H1, H2, H3, H6, H12};
    }

    public static EnumEntries<TodayPreMatchMode> getEntries() {
        return $ENTRIES;
    }

    public static TodayPreMatchMode valueOf(String str) {
        return (TodayPreMatchMode) Enum.valueOf(TodayPreMatchMode.class, str);
    }

    public static TodayPreMatchMode[] values() {
        return (TodayPreMatchMode[]) $VALUES.clone();
    }

    private TodayPreMatchMode(String str, int i) {
    }

    static {
        TodayPreMatchMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
