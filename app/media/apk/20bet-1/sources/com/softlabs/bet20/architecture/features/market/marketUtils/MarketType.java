package com.softlabs.bet20.architecture.features.market.marketUtils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MarketType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/market/marketUtils/MarketType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "NORMAL", "VARIANT", "PLAYER", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MarketType[] $VALUES;
    private final int id;
    public static final MarketType NORMAL = new MarketType("NORMAL", 0, 1);
    public static final MarketType VARIANT = new MarketType("VARIANT", 1, 2);
    public static final MarketType PLAYER = new MarketType("PLAYER", 2, 3);

    private static final /* synthetic */ MarketType[] $values() {
        return new MarketType[]{NORMAL, VARIANT, PLAYER};
    }

    public static EnumEntries<MarketType> getEntries() {
        return $ENTRIES;
    }

    public static MarketType valueOf(String str) {
        return (MarketType) Enum.valueOf(MarketType.class, str);
    }

    public static MarketType[] values() {
        return (MarketType[]) $VALUES.clone();
    }

    private MarketType(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        MarketType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
