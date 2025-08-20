package com.softlabs.bet20.architecture.features.more.bettorTournament.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/presentation/ParticipationConfirmationType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "AUTO", "MANUAL", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class ParticipationConfirmationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ParticipationConfirmationType[] $VALUES;
    public static final ParticipationConfirmationType AUTO = new ParticipationConfirmationType("AUTO", 0, 0);
    public static final ParticipationConfirmationType MANUAL = new ParticipationConfirmationType("MANUAL", 1, 1);
    private final int value;

    private static final /* synthetic */ ParticipationConfirmationType[] $values() {
        return new ParticipationConfirmationType[]{AUTO, MANUAL};
    }

    public static EnumEntries<ParticipationConfirmationType> getEntries() {
        return $ENTRIES;
    }

    public static ParticipationConfirmationType valueOf(String str) {
        return (ParticipationConfirmationType) Enum.valueOf(ParticipationConfirmationType.class, str);
    }

    public static ParticipationConfirmationType[] values() {
        return (ParticipationConfirmationType[]) $VALUES.clone();
    }

    private ParticipationConfirmationType(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        ParticipationConfirmationType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
