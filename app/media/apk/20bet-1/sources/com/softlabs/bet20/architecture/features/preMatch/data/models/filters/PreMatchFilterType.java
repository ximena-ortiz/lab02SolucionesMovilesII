package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PreMatchFilterType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "", "(Ljava/lang/String;I)V", "MAIN", "SECONDARY", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFilterType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PreMatchFilterType[] $VALUES;
    public static final PreMatchFilterType MAIN = new PreMatchFilterType("MAIN", 0);
    public static final PreMatchFilterType SECONDARY = new PreMatchFilterType("SECONDARY", 1);

    private static final /* synthetic */ PreMatchFilterType[] $values() {
        return new PreMatchFilterType[]{MAIN, SECONDARY};
    }

    public static EnumEntries<PreMatchFilterType> getEntries() {
        return $ENTRIES;
    }

    public static PreMatchFilterType valueOf(String str) {
        return (PreMatchFilterType) Enum.valueOf(PreMatchFilterType.class, str);
    }

    public static PreMatchFilterType[] values() {
        return (PreMatchFilterType[]) $VALUES.clone();
    }

    private PreMatchFilterType(String str, int i) {
    }

    static {
        PreMatchFilterType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
