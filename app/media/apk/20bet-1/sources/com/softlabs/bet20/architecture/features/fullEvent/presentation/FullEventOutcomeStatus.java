package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;", "", "(Ljava/lang/String;I)V", "USUAL", "BLUR", "SELECTED", "BLUR_SELECTED", "STOPPED", DebugCoroutineInfoImplKt.SUSPENDED, "DEACTIVATED", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventOutcomeStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FullEventOutcomeStatus[] $VALUES;
    public static final FullEventOutcomeStatus USUAL = new FullEventOutcomeStatus("USUAL", 0);
    public static final FullEventOutcomeStatus BLUR = new FullEventOutcomeStatus("BLUR", 1);
    public static final FullEventOutcomeStatus SELECTED = new FullEventOutcomeStatus("SELECTED", 2);
    public static final FullEventOutcomeStatus BLUR_SELECTED = new FullEventOutcomeStatus("BLUR_SELECTED", 3);
    public static final FullEventOutcomeStatus STOPPED = new FullEventOutcomeStatus("STOPPED", 4);
    public static final FullEventOutcomeStatus SUSPENDED = new FullEventOutcomeStatus(DebugCoroutineInfoImplKt.SUSPENDED, 5);
    public static final FullEventOutcomeStatus DEACTIVATED = new FullEventOutcomeStatus("DEACTIVATED", 6);

    private static final /* synthetic */ FullEventOutcomeStatus[] $values() {
        return new FullEventOutcomeStatus[]{USUAL, BLUR, SELECTED, BLUR_SELECTED, STOPPED, SUSPENDED, DEACTIVATED};
    }

    public static EnumEntries<FullEventOutcomeStatus> getEntries() {
        return $ENTRIES;
    }

    public static FullEventOutcomeStatus valueOf(String str) {
        return (FullEventOutcomeStatus) Enum.valueOf(FullEventOutcomeStatus.class, str);
    }

    public static FullEventOutcomeStatus[] values() {
        return (FullEventOutcomeStatus[]) $VALUES.clone();
    }

    private FullEventOutcomeStatus(String str, int i) {
    }

    static {
        FullEventOutcomeStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
