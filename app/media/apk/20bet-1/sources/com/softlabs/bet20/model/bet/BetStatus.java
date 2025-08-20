package com.softlabs.bet20.model.bet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BetStatus.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/model/bet/BetStatus;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "NOT_CALC", "LOSE", "WIN", "RETURN", "VIP", "REJECTED", "ACCEPTED", "PROCESSING", "CASHOUTED", "OTHER", "ALL", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BetStatus[] $VALUES;
    private final int value;
    public static final BetStatus NOT_CALC = new BetStatus("NOT_CALC", 0, 0);
    public static final BetStatus LOSE = new BetStatus("LOSE", 1, 1);
    public static final BetStatus WIN = new BetStatus("WIN", 2, 2);
    public static final BetStatus RETURN = new BetStatus("RETURN", 3, 3);
    public static final BetStatus VIP = new BetStatus("VIP", 4, 4);
    public static final BetStatus REJECTED = new BetStatus("REJECTED", 5, 5);
    public static final BetStatus ACCEPTED = new BetStatus("ACCEPTED", 6, 6);
    public static final BetStatus PROCESSING = new BetStatus("PROCESSING", 7, 7);
    public static final BetStatus CASHOUTED = new BetStatus("CASHOUTED", 8, 8);
    public static final BetStatus OTHER = new BetStatus("OTHER", 9, 9);
    public static final BetStatus ALL = new BetStatus("ALL", 10, 99);

    private static final /* synthetic */ BetStatus[] $values() {
        return new BetStatus[]{NOT_CALC, LOSE, WIN, RETURN, VIP, REJECTED, ACCEPTED, PROCESSING, CASHOUTED, OTHER, ALL};
    }

    public static EnumEntries<BetStatus> getEntries() {
        return $ENTRIES;
    }

    public static BetStatus valueOf(String str) {
        return (BetStatus) Enum.valueOf(BetStatus.class, str);
    }

    public static BetStatus[] values() {
        return (BetStatus[]) $VALUES.clone();
    }

    private BetStatus(String str, int i, int i2) {
        this.value = i2;
    }

    public final int getValue() {
        return this.value;
    }

    static {
        BetStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
