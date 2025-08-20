package com.softlabs.bet20.architecture.features.environmentControl;

import com.softlabs.bet20.BuildConfig;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ApplicationInfo.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/environmentControl/SupportChatType;", "", GlobalKt.ARG_TITLE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "IN_APP_CHAT", "DEFAULT", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SupportChatType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SupportChatType[] $VALUES;
    private final String title;
    public static final SupportChatType IN_APP_CHAT = new SupportChatType("IN_APP_CHAT", 0, BuildConfig.SUPPORT_CHAT_TYPE);
    public static final SupportChatType DEFAULT = new SupportChatType("DEFAULT", 1, "default");

    private static final /* synthetic */ SupportChatType[] $values() {
        return new SupportChatType[]{IN_APP_CHAT, DEFAULT};
    }

    public static EnumEntries<SupportChatType> getEntries() {
        return $ENTRIES;
    }

    public static SupportChatType valueOf(String str) {
        return (SupportChatType) Enum.valueOf(SupportChatType.class, str);
    }

    public static SupportChatType[] values() {
        return (SupportChatType[]) $VALUES.clone();
    }

    private SupportChatType(String str, int i, String str2) {
        this.title = str2;
    }

    public final String getTitle() {
        return this.title;
    }

    static {
        SupportChatType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
