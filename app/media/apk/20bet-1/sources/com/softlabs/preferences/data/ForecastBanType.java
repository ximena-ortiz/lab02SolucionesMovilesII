package com.softlabs.preferences.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ForecastBanType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/preferences/data/ForecastBanType;", "", "apiErrorCode", "", "(Ljava/lang/String;II)V", "getApiErrorCode", "()I", "BANNED_COOLING_OFF", "BANNED_SUSPENDED", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ForecastBanType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ForecastBanType[] $VALUES;
    public static final ForecastBanType BANNED_COOLING_OFF = new ForecastBanType("BANNED_COOLING_OFF", 0, 82);
    public static final ForecastBanType BANNED_SUSPENDED = new ForecastBanType("BANNED_SUSPENDED", 1, 81);
    private final int apiErrorCode;

    private static final /* synthetic */ ForecastBanType[] $values() {
        return new ForecastBanType[]{BANNED_COOLING_OFF, BANNED_SUSPENDED};
    }

    public static EnumEntries<ForecastBanType> getEntries() {
        return $ENTRIES;
    }

    public static ForecastBanType valueOf(String str) {
        return (ForecastBanType) Enum.valueOf(ForecastBanType.class, str);
    }

    public static ForecastBanType[] values() {
        return (ForecastBanType[]) $VALUES.clone();
    }

    private ForecastBanType(String str, int i, int i2) {
        this.apiErrorCode = i2;
    }

    public final int getApiErrorCode() {
        return this.apiErrorCode;
    }

    static {
        ForecastBanType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
