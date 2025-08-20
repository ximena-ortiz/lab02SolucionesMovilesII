package com.softlabs.bet20.architecture.features.coupon.domain;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: MapToDomain.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/coupon/domain/EventType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "EVENT", "OUTRIGHT_LEAGUE", "OUTRIGHT_SEASON", "OUTRIGHT_STAGE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventType[] $VALUES;
    public static final EventType EVENT = new EventType("EVENT", 0, 0);
    public static final EventType OUTRIGHT_LEAGUE = new EventType("OUTRIGHT_LEAGUE", 1, 1);
    public static final EventType OUTRIGHT_SEASON = new EventType("OUTRIGHT_SEASON", 2, 2);
    public static final EventType OUTRIGHT_STAGE = new EventType("OUTRIGHT_STAGE", 3, 3);
    private final int id;

    private static final /* synthetic */ EventType[] $values() {
        return new EventType[]{EVENT, OUTRIGHT_LEAGUE, OUTRIGHT_SEASON, OUTRIGHT_STAGE};
    }

    public static EnumEntries<EventType> getEntries() {
        return $ENTRIES;
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }

    private EventType(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        EventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
