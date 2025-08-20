package com.softlabs.preferences.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LoginType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/preferences/data/LoginType;", "", "loginTypeId", "", "(Ljava/lang/String;II)V", "getLoginTypeId", "()I", "TYPE_EMAIL", "TYPE_PHONE", "TYPE_SMART_ID", "TYPE_EPARAKST", "preferences_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoginType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LoginType[] $VALUES;
    private final int loginTypeId;
    public static final LoginType TYPE_EMAIL = new LoginType("TYPE_EMAIL", 0, 1);
    public static final LoginType TYPE_PHONE = new LoginType("TYPE_PHONE", 1, 2);
    public static final LoginType TYPE_SMART_ID = new LoginType("TYPE_SMART_ID", 2, 3);
    public static final LoginType TYPE_EPARAKST = new LoginType("TYPE_EPARAKST", 3, 5);

    private static final /* synthetic */ LoginType[] $values() {
        return new LoginType[]{TYPE_EMAIL, TYPE_PHONE, TYPE_SMART_ID, TYPE_EPARAKST};
    }

    public static EnumEntries<LoginType> getEntries() {
        return $ENTRIES;
    }

    public static LoginType valueOf(String str) {
        return (LoginType) Enum.valueOf(LoginType.class, str);
    }

    public static LoginType[] values() {
        return (LoginType[]) $VALUES.clone();
    }

    private LoginType(String str, int i, int i2) {
        this.loginTypeId = i2;
    }

    public final int getLoginTypeId() {
        return this.loginTypeId;
    }

    static {
        LoginType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
