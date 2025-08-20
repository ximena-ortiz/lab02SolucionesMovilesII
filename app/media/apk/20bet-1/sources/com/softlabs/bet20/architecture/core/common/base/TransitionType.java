package com.softlabs.bet20.architecture.core.common.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BaseActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/base/TransitionType;", "", "(Ljava/lang/String;I)V", "LEFT_RIGHT", "UP_DOWN", "SLIDE_DOWN", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TransitionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TransitionType[] $VALUES;
    public static final TransitionType LEFT_RIGHT = new TransitionType("LEFT_RIGHT", 0);
    public static final TransitionType UP_DOWN = new TransitionType("UP_DOWN", 1);
    public static final TransitionType SLIDE_DOWN = new TransitionType("SLIDE_DOWN", 2);

    private static final /* synthetic */ TransitionType[] $values() {
        return new TransitionType[]{LEFT_RIGHT, UP_DOWN, SLIDE_DOWN};
    }

    public static EnumEntries<TransitionType> getEntries() {
        return $ENTRIES;
    }

    public static TransitionType valueOf(String str) {
        return (TransitionType) Enum.valueOf(TransitionType.class, str);
    }

    public static TransitionType[] values() {
        return (TransitionType[]) $VALUES.clone();
    }

    private TransitionType(String str, int i) {
    }

    static {
        TransitionType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
