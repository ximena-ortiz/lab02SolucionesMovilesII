package com.softlabs.bet20.architecture.core.view.customBehaviours;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullEventBehaviour.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customBehaviours/StateOfHeader;", "", "(Ljava/lang/String;I)V", "UP", "DOWN", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StateOfHeader {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StateOfHeader[] $VALUES;
    public static final StateOfHeader UP = new StateOfHeader("UP", 0);
    public static final StateOfHeader DOWN = new StateOfHeader("DOWN", 1);

    private static final /* synthetic */ StateOfHeader[] $values() {
        return new StateOfHeader[]{UP, DOWN};
    }

    public static EnumEntries<StateOfHeader> getEntries() {
        return $ENTRIES;
    }

    public static StateOfHeader valueOf(String str) {
        return (StateOfHeader) Enum.valueOf(StateOfHeader.class, str);
    }

    public static StateOfHeader[] values() {
        return (StateOfHeader[]) $VALUES.clone();
    }

    private StateOfHeader(String str, int i) {
    }

    static {
        StateOfHeader[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
