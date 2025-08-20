package com.softlabs.bet20.architecture.features.start.registration.data.models;

import com.softlabs.bet20.GlobalKt;
import io.sentry.cache.EnvelopeCache;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RegistrationPresentationModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/models/BetLimitType;", "", GlobalKt.ARG_TITLE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "SINGLE_BET", "WAGER_PER_PERIOD", "DEPOSIT", "LOSS", "SESSION", "BALANCE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BetLimitType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BetLimitType[] $VALUES;
    private final String title;
    public static final BetLimitType SINGLE_BET = new BetLimitType("SINGLE_BET", 0, "singleBet");
    public static final BetLimitType WAGER_PER_PERIOD = new BetLimitType("WAGER_PER_PERIOD", 1, "wagerPerPeriod");
    public static final BetLimitType DEPOSIT = new BetLimitType("DEPOSIT", 2, "deposit");
    public static final BetLimitType LOSS = new BetLimitType("LOSS", 3, "loss");
    public static final BetLimitType SESSION = new BetLimitType("SESSION", 4, EnvelopeCache.PREFIX_CURRENT_SESSION_FILE);
    public static final BetLimitType BALANCE = new BetLimitType("BALANCE", 5, "balance");

    private static final /* synthetic */ BetLimitType[] $values() {
        return new BetLimitType[]{SINGLE_BET, WAGER_PER_PERIOD, DEPOSIT, LOSS, SESSION, BALANCE};
    }

    public static EnumEntries<BetLimitType> getEntries() {
        return $ENTRIES;
    }

    public static BetLimitType valueOf(String str) {
        return (BetLimitType) Enum.valueOf(BetLimitType.class, str);
    }

    public static BetLimitType[] values() {
        return (BetLimitType[]) $VALUES.clone();
    }

    private BetLimitType(String str, int i, String str2) {
        this.title = str2;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        BetLimitType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
