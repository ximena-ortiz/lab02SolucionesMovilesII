package com.softlabs.bet20.architecture.features.my_bets.presentation.models;

import com.softlabs.bet20.R;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CashoutPresentationModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/my_bets/presentation/models/AmountStatus;", "", "Ljava/io/Serializable;", "color", "", "imageArrow", "(Ljava/lang/String;IILjava/lang/Integer;)V", "getColor", "()I", "getImageArrow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "USUAL", "NEW_MORE", "OLD_MORE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AmountStatus implements Serializable {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AmountStatus[] $VALUES;
    private final int color;
    private final Integer imageArrow;
    public static final AmountStatus USUAL = new AmountStatus("USUAL", 0, R.color.dtWhite, null, 2, null);
    public static final AmountStatus NEW_MORE = new AmountStatus("NEW_MORE", 1, R.color.green, Integer.valueOf((int) R.drawable.ic_arrow_up));
    public static final AmountStatus OLD_MORE = new AmountStatus("OLD_MORE", 2, R.color.salmon, Integer.valueOf((int) R.drawable.ic_arrow_down));

    private static final /* synthetic */ AmountStatus[] $values() {
        return new AmountStatus[]{USUAL, NEW_MORE, OLD_MORE};
    }

    public static EnumEntries<AmountStatus> getEntries() {
        return $ENTRIES;
    }

    public static AmountStatus valueOf(String str) {
        return (AmountStatus) Enum.valueOf(AmountStatus.class, str);
    }

    public static AmountStatus[] values() {
        return (AmountStatus[]) $VALUES.clone();
    }

    private AmountStatus(String str, int i, int i2, Integer num) {
        this.color = i2;
        this.imageArrow = num;
    }

    /* synthetic */ AmountStatus(String str, int i, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, (i3 & 2) != 0 ? null : num);
    }

    public final int getColor() {
        return this.color;
    }

    public final Integer getImageArrow() {
        return this.imageArrow;
    }

    static {
        AmountStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
