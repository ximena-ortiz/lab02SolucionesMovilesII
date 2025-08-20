package com.softlabs.bet20.architecture.features.fullEventActionBar.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapToPresentation.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/domain/Index;", "", "(Ljava/lang/String;I)V", "FIRST", "MIDDLE", "LAST", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
final class Index {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Index[] $VALUES;
    public static final Index FIRST = new Index("FIRST", 0);
    public static final Index MIDDLE = new Index("MIDDLE", 1);
    public static final Index LAST = new Index("LAST", 2);

    private static final /* synthetic */ Index[] $values() {
        return new Index[]{FIRST, MIDDLE, LAST};
    }

    public static EnumEntries<Index> getEntries() {
        return $ENTRIES;
    }

    public static Index valueOf(String str) {
        return (Index) Enum.valueOf(Index.class, str);
    }

    public static Index[] values() {
        return (Index[]) $VALUES.clone();
    }

    private Index(String str, int i) {
    }

    static {
        Index[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
