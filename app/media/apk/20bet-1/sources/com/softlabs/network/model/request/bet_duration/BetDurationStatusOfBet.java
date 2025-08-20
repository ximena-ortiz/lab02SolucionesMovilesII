package com.softlabs.network.model.request.bet_duration;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BetDurationModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/network/model/request/bet_duration/BetDurationStatusOfBet;", "", GlobalKt.ARG_TITLE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "REJECTED", "ACCEPTED", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetDurationStatusOfBet {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BetDurationStatusOfBet[] $VALUES;
    private final String title;
    public static final BetDurationStatusOfBet REJECTED = new BetDurationStatusOfBet("REJECTED", 0, "rejected");
    public static final BetDurationStatusOfBet ACCEPTED = new BetDurationStatusOfBet("ACCEPTED", 1, "accepted");

    private static final /* synthetic */ BetDurationStatusOfBet[] $values() {
        return new BetDurationStatusOfBet[]{REJECTED, ACCEPTED};
    }

    public static EnumEntries<BetDurationStatusOfBet> getEntries() {
        return $ENTRIES;
    }

    public static BetDurationStatusOfBet valueOf(String str) {
        return (BetDurationStatusOfBet) Enum.valueOf(BetDurationStatusOfBet.class, str);
    }

    public static BetDurationStatusOfBet[] values() {
        return (BetDurationStatusOfBet[]) $VALUES.clone();
    }

    private BetDurationStatusOfBet(String str, int i, String str2) {
        this.title = str2;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        BetDurationStatusOfBet[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
