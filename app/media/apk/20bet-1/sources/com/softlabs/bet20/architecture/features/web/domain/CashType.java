package com.softlabs.bet20.architecture.features.web.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CashType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "", "nameType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getNameType", "()Ljava/lang/String;", "DEPOSIT", "WITHDRAWAL", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CashType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CashType[] $VALUES;
    public static final CashType DEPOSIT = new CashType("DEPOSIT", 0, "deposit");
    public static final CashType WITHDRAWAL = new CashType("WITHDRAWAL", 1, "withdrawal");
    private final String nameType;

    private static final /* synthetic */ CashType[] $values() {
        return new CashType[]{DEPOSIT, WITHDRAWAL};
    }

    public static EnumEntries<CashType> getEntries() {
        return $ENTRIES;
    }

    public static CashType valueOf(String str) {
        return (CashType) Enum.valueOf(CashType.class, str);
    }

    public static CashType[] values() {
        return (CashType[]) $VALUES.clone();
    }

    private CashType(String str, int i, String str2) {
        this.nameType = str2;
    }

    public final String getNameType() {
        return this.nameType;
    }

    static {
        CashType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
