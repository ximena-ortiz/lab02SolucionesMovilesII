package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PreMatchMode.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/OpenLiveLeagueFrom;", "", "(Ljava/lang/String;I)V", "SPORTS", "LIVE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OpenLiveLeagueFrom {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OpenLiveLeagueFrom[] $VALUES;
    public static final OpenLiveLeagueFrom SPORTS = new OpenLiveLeagueFrom("SPORTS", 0);
    public static final OpenLiveLeagueFrom LIVE = new OpenLiveLeagueFrom("LIVE", 1);

    private static final /* synthetic */ OpenLiveLeagueFrom[] $values() {
        return new OpenLiveLeagueFrom[]{SPORTS, LIVE};
    }

    public static EnumEntries<OpenLiveLeagueFrom> getEntries() {
        return $ENTRIES;
    }

    public static OpenLiveLeagueFrom valueOf(String str) {
        return (OpenLiveLeagueFrom) Enum.valueOf(OpenLiveLeagueFrom.class, str);
    }

    public static OpenLiveLeagueFrom[] values() {
        return (OpenLiveLeagueFrom[]) $VALUES.clone();
    }

    private OpenLiveLeagueFrom(String str, int i) {
    }

    static {
        OpenLiveLeagueFrom[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
