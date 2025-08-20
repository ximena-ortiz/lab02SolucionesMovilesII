package com.softlabs.core.domain.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OkHttpClientType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/core/domain/model/OkHttpClientType;", "", "(Ljava/lang/String;I)V", "Authorized", "Unauthorized", "core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OkHttpClientType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OkHttpClientType[] $VALUES;
    public static final OkHttpClientType Authorized = new OkHttpClientType("Authorized", 0);
    public static final OkHttpClientType Unauthorized = new OkHttpClientType("Unauthorized", 1);

    private static final /* synthetic */ OkHttpClientType[] $values() {
        return new OkHttpClientType[]{Authorized, Unauthorized};
    }

    public static EnumEntries<OkHttpClientType> getEntries() {
        return $ENTRIES;
    }

    public static OkHttpClientType valueOf(String str) {
        return (OkHttpClientType) Enum.valueOf(OkHttpClientType.class, str);
    }

    public static OkHttpClientType[] values() {
        return (OkHttpClientType[]) $VALUES.clone();
    }

    static {
        OkHttpClientType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private OkHttpClientType(String str, int i) {
    }
}
