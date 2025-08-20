package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/StateOfTournament;", "", "(Ljava/lang/String;I)V", "STARTS", "FINISHED", "NOT_STARTED", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class StateOfTournament {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StateOfTournament[] $VALUES;
    public static final StateOfTournament STARTS = new StateOfTournament("STARTS", 0);
    public static final StateOfTournament FINISHED = new StateOfTournament("FINISHED", 1);
    public static final StateOfTournament NOT_STARTED = new StateOfTournament("NOT_STARTED", 2);

    private static final /* synthetic */ StateOfTournament[] $values() {
        return new StateOfTournament[]{STARTS, FINISHED, NOT_STARTED};
    }

    public static EnumEntries<StateOfTournament> getEntries() {
        return $ENTRIES;
    }

    public static StateOfTournament valueOf(String str) {
        return (StateOfTournament) Enum.valueOf(StateOfTournament.class, str);
    }

    public static StateOfTournament[] values() {
        return (StateOfTournament[]) $VALUES.clone();
    }

    private StateOfTournament(String str, int i) {
    }

    static {
        StateOfTournament[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
