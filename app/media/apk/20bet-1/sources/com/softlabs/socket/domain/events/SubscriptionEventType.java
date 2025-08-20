package com.softlabs.socket.domain.events;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SubscriptionEventType.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/softlabs/socket/domain/events/SubscriptionEventType;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "EVENT", "OUTRIGHT_LEAGUE", "OUTRIGHT_SEASON", "OUTRIGHT_STAGE", "UNKNOWN", "Companion", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SubscriptionEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubscriptionEventType[] $VALUES;
    public static final Companion Companion;
    public static final SubscriptionEventType EVENT = new SubscriptionEventType("EVENT", 0, 0);
    public static final SubscriptionEventType OUTRIGHT_LEAGUE = new SubscriptionEventType("OUTRIGHT_LEAGUE", 1, 1);
    public static final SubscriptionEventType OUTRIGHT_SEASON = new SubscriptionEventType("OUTRIGHT_SEASON", 2, 2);
    public static final SubscriptionEventType OUTRIGHT_STAGE = new SubscriptionEventType("OUTRIGHT_STAGE", 3, 3);
    public static final SubscriptionEventType UNKNOWN = new SubscriptionEventType("UNKNOWN", 4, -1);
    private final int id;

    private static final /* synthetic */ SubscriptionEventType[] $values() {
        return new SubscriptionEventType[]{EVENT, OUTRIGHT_LEAGUE, OUTRIGHT_SEASON, OUTRIGHT_STAGE, UNKNOWN};
    }

    public static EnumEntries<SubscriptionEventType> getEntries() {
        return $ENTRIES;
    }

    public static SubscriptionEventType valueOf(String str) {
        return (SubscriptionEventType) Enum.valueOf(SubscriptionEventType.class, str);
    }

    public static SubscriptionEventType[] values() {
        return (SubscriptionEventType[]) $VALUES.clone();
    }

    private SubscriptionEventType(String str, int i, int i2) {
        this.id = i2;
    }

    public final int getId() {
        return this.id;
    }

    static {
        SubscriptionEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    /* compiled from: SubscriptionEventType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0004¨\u0006\b"}, d2 = {"Lcom/softlabs/socket/domain/events/SubscriptionEventType$Companion;", "", "()V", "findByKey", "Lcom/softlabs/socket/domain/events/SubscriptionEventType;", "key", "", "default", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public static /* synthetic */ SubscriptionEventType findByKey$default(Companion companion, int i, SubscriptionEventType subscriptionEventType, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                subscriptionEventType = SubscriptionEventType.UNKNOWN;
            }
            return companion.findByKey(i, subscriptionEventType);
        }

        public final SubscriptionEventType findByKey(int i, SubscriptionEventType subscriptionEventType) {
            SubscriptionEventType subscriptionEventType2;
            Intrinsics.checkNotNullParameter(subscriptionEventType, "default");
            SubscriptionEventType[] values = SubscriptionEventType.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    subscriptionEventType2 = null;
                    break;
                }
                subscriptionEventType2 = values[i2];
                if (subscriptionEventType2.getId() == i) {
                    break;
                }
                i2++;
            }
            return subscriptionEventType2 == null ? subscriptionEventType : subscriptionEventType2;
        }
    }
}
