package com.softlabs.core.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BaseUrlType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/core/domain/model/BaseUrlType;", "", "(Ljava/lang/String;I)V", "Main", "Platform", "Socket", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BaseUrlType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BaseUrlType[] $VALUES;
    public static final BaseUrlType Main = new BaseUrlType("Main", 0);
    public static final BaseUrlType Platform = new BaseUrlType("Platform", 1);
    public static final BaseUrlType Socket = new BaseUrlType("Socket", 2);

    private static final /* synthetic */ BaseUrlType[] $values() {
        return new BaseUrlType[]{Main, Platform, Socket};
    }

    public static EnumEntries<BaseUrlType> getEntries() {
        return $ENTRIES;
    }

    public static BaseUrlType valueOf(String str) {
        return (BaseUrlType) Enum.valueOf(BaseUrlType.class, str);
    }

    public static BaseUrlType[] values() {
        return (BaseUrlType[]) $VALUES.clone();
    }

    static {
        BaseUrlType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private BaseUrlType(String str, int i) {
    }
}
