package com.softlabs.bet20.architecture.features.fullEvent.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/OutcomeMode;", "", "(Ljava/lang/String;I)V", "EVENT_LIST", "FORECAST", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutcomeMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OutcomeMode[] $VALUES;
    public static final OutcomeMode EVENT_LIST = new OutcomeMode("EVENT_LIST", 0);
    public static final OutcomeMode FORECAST = new OutcomeMode("FORECAST", 1);

    private static final /* synthetic */ OutcomeMode[] $values() {
        return new OutcomeMode[]{EVENT_LIST, FORECAST};
    }

    public static EnumEntries<OutcomeMode> getEntries() {
        return $ENTRIES;
    }

    public static OutcomeMode valueOf(String str) {
        return (OutcomeMode) Enum.valueOf(OutcomeMode.class, str);
    }

    public static OutcomeMode[] values() {
        return (OutcomeMode[]) $VALUES.clone();
    }

    private OutcomeMode(String str, int i) {
    }

    static {
        OutcomeMode[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
