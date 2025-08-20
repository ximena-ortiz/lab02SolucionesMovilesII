package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ClickOnBet;", "", "(Ljava/lang/String;I)V", "CLICK_BET", "SUSPEND", "COOLING_OFF", "NULL", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ClickOnBet {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ClickOnBet[] $VALUES;
    public static final ClickOnBet CLICK_BET = new ClickOnBet("CLICK_BET", 0);
    public static final ClickOnBet SUSPEND = new ClickOnBet("SUSPEND", 1);
    public static final ClickOnBet COOLING_OFF = new ClickOnBet("COOLING_OFF", 2);
    public static final ClickOnBet NULL = new ClickOnBet("NULL", 3);

    private static final /* synthetic */ ClickOnBet[] $values() {
        return new ClickOnBet[]{CLICK_BET, SUSPEND, COOLING_OFF, NULL};
    }

    public static EnumEntries<ClickOnBet> getEntries() {
        return $ENTRIES;
    }

    public static ClickOnBet valueOf(String str) {
        return (ClickOnBet) Enum.valueOf(ClickOnBet.class, str);
    }

    public static ClickOnBet[] values() {
        return (ClickOnBet[]) $VALUES.clone();
    }

    private ClickOnBet(String str, int i) {
    }

    static {
        ClickOnBet[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
