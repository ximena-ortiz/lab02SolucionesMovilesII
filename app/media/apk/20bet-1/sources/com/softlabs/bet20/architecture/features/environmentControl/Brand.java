package com.softlabs.bet20.architecture.features.environmentControl;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ApplicationInfo.kt */
@Deprecated(message = "удалить как только бек починит валюты в реге. Больше нигде не использовать !!!")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/Brand;", "", "(Ljava/lang/String;I)V", "BET22_SN", "BET22_CM", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Brand {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Brand[] $VALUES;
    public static final Brand BET22_SN = new Brand("BET22_SN", 0);
    public static final Brand BET22_CM = new Brand("BET22_CM", 1);

    private static final /* synthetic */ Brand[] $values() {
        return new Brand[]{BET22_SN, BET22_CM};
    }

    public static EnumEntries<Brand> getEntries() {
        return $ENTRIES;
    }

    public static Brand valueOf(String str) {
        return (Brand) Enum.valueOf(Brand.class, str);
    }

    public static Brand[] values() {
        return (Brand[]) $VALUES.clone();
    }

    private Brand(String str, int i) {
    }

    static {
        Brand[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
