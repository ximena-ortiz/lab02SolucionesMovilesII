package com.softlabs.bet20.architecture.core.view.customBehaviours;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullEventBehaviour.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customBehaviours/StateOfMatch;", "", "(Ljava/lang/String;I)V", "PREMATCH", "LIVE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class StateOfMatch {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StateOfMatch[] $VALUES;
    public static final StateOfMatch PREMATCH = new StateOfMatch("PREMATCH", 0);
    public static final StateOfMatch LIVE = new StateOfMatch("LIVE", 1);

    private static final /* synthetic */ StateOfMatch[] $values() {
        return new StateOfMatch[]{PREMATCH, LIVE};
    }

    public static EnumEntries<StateOfMatch> getEntries() {
        return $ENTRIES;
    }

    public static StateOfMatch valueOf(String str) {
        return (StateOfMatch) Enum.valueOf(StateOfMatch.class, str);
    }

    public static StateOfMatch[] values() {
        return (StateOfMatch[]) $VALUES.clone();
    }

    private StateOfMatch(String str, int i) {
    }

    static {
        StateOfMatch[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
