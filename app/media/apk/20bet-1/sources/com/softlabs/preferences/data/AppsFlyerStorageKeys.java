package com.softlabs.preferences.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppsFlyerStorageKeys.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/preferences/data/AppsFlyerStorageKeys;", "", "id", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "PID", "I_PID", "BID", "BTAG", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AppsFlyerStorageKeys {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppsFlyerStorageKeys[] $VALUES;
    private final String id;
    public static final AppsFlyerStorageKeys PID = new AppsFlyerStorageKeys("PID", 0, "pid");
    public static final AppsFlyerStorageKeys I_PID = new AppsFlyerStorageKeys("I_PID", 1, "i_pid");
    public static final AppsFlyerStorageKeys BID = new AppsFlyerStorageKeys("BID", 2, "bid");
    public static final AppsFlyerStorageKeys BTAG = new AppsFlyerStorageKeys("BTAG", 3, "btag");

    private static final /* synthetic */ AppsFlyerStorageKeys[] $values() {
        return new AppsFlyerStorageKeys[]{PID, I_PID, BID, BTAG};
    }

    public static EnumEntries<AppsFlyerStorageKeys> getEntries() {
        return $ENTRIES;
    }

    public static AppsFlyerStorageKeys valueOf(String str) {
        return (AppsFlyerStorageKeys) Enum.valueOf(AppsFlyerStorageKeys.class, str);
    }

    public static AppsFlyerStorageKeys[] values() {
        return (AppsFlyerStorageKeys[]) $VALUES.clone();
    }

    private AppsFlyerStorageKeys(String str, int i, String str2) {
        this.id = str2;
    }

    public final String getId() {
        return this.id;
    }

    static {
        AppsFlyerStorageKeys[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
