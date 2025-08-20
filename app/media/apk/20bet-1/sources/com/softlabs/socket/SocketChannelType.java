package com.softlabs.socket;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SoftLabSocket.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/softlabs/socket/SocketChannelType;", "", "id", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getId", "()Ljava/lang/String;", "SPORTS_BOOK", "USER_COMMON", "USER_MY_BETS_CASH_OUT", "SB_EVENTS", "SB_LEAGUES", "SB_SEASONS", "SB_STAGES", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SocketChannelType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SocketChannelType[] $VALUES;
    private final String id;
    public static final SocketChannelType SPORTS_BOOK = new SocketChannelType("SPORTS_BOOK", 0, "public:sportsbook");
    public static final SocketChannelType USER_COMMON = new SocketChannelType("USER_COMMON", 1, "users:common#");
    public static final SocketChannelType USER_MY_BETS_CASH_OUT = new SocketChannelType("USER_MY_BETS_CASH_OUT", 2, "users:my-bets-cashouts#");
    public static final SocketChannelType SB_EVENTS = new SocketChannelType("SB_EVENTS", 3, "sb-events:");
    public static final SocketChannelType SB_LEAGUES = new SocketChannelType("SB_LEAGUES", 4, "sb-leagues:");
    public static final SocketChannelType SB_SEASONS = new SocketChannelType("SB_SEASONS", 5, "sb-seasons:");
    public static final SocketChannelType SB_STAGES = new SocketChannelType("SB_STAGES", 6, "sb-stages:");

    private static final /* synthetic */ SocketChannelType[] $values() {
        return new SocketChannelType[]{SPORTS_BOOK, USER_COMMON, USER_MY_BETS_CASH_OUT, SB_EVENTS, SB_LEAGUES, SB_SEASONS, SB_STAGES};
    }

    public static EnumEntries<SocketChannelType> getEntries() {
        return $ENTRIES;
    }

    public static SocketChannelType valueOf(String str) {
        return (SocketChannelType) Enum.valueOf(SocketChannelType.class, str);
    }

    public static SocketChannelType[] values() {
        return (SocketChannelType[]) $VALUES.clone();
    }

    private SocketChannelType(String str, int i, String str2) {
        this.id = str2;
    }

    public final String getId() {
        return this.id;
    }

    static {
        SocketChannelType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
