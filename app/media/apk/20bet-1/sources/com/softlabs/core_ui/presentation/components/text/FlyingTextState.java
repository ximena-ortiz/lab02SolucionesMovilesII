package com.softlabs.core_ui.presentation.components.text;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FlyingText.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/core_ui/presentation/components/text/FlyingTextState;", "", "(Ljava/lang/String;I)V", "Show", "Hide", "core-ui_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FlyingTextState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FlyingTextState[] $VALUES;
    public static final FlyingTextState Show = new FlyingTextState("Show", 0);
    public static final FlyingTextState Hide = new FlyingTextState("Hide", 1);

    private static final /* synthetic */ FlyingTextState[] $values() {
        return new FlyingTextState[]{Show, Hide};
    }

    public static EnumEntries<FlyingTextState> getEntries() {
        return $ENTRIES;
    }

    public static FlyingTextState valueOf(String str) {
        return (FlyingTextState) Enum.valueOf(FlyingTextState.class, str);
    }

    public static FlyingTextState[] values() {
        return (FlyingTextState[]) $VALUES.clone();
    }

    private FlyingTextState(String str, int i) {
    }

    static {
        FlyingTextState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
