package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import android.view.View;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/TouchListenerState;", "", "state", "Landroid/view/View$OnTouchListener;", "(Ljava/lang/String;ILandroid/view/View$OnTouchListener;)V", "getState", "()Landroid/view/View$OnTouchListener;", "TOUCH", "NULL", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TouchListenerState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TouchListenerState[] $VALUES;
    private final View.OnTouchListener state;
    public static final TouchListenerState TOUCH = new TouchListenerState("TOUCH", 0, ListenersUtil.INSTANCE.onTouch());
    public static final TouchListenerState NULL = new TouchListenerState("NULL", 1, null);

    private static final /* synthetic */ TouchListenerState[] $values() {
        return new TouchListenerState[]{TOUCH, NULL};
    }

    public static EnumEntries<TouchListenerState> getEntries() {
        return $ENTRIES;
    }

    public static TouchListenerState valueOf(String str) {
        return (TouchListenerState) Enum.valueOf(TouchListenerState.class, str);
    }

    public static TouchListenerState[] values() {
        return (TouchListenerState[]) $VALUES.clone();
    }

    private TouchListenerState(String str, int i, View.OnTouchListener onTouchListener) {
        this.state = onTouchListener;
    }

    public final View.OnTouchListener getState() {
        return this.state;
    }

    static {
        TouchListenerState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
