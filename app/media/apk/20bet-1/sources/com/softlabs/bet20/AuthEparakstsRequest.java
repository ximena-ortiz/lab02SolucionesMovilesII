package com.softlabs.bet20;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Global.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/AuthEparakstsRequest;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ARG_CODE", "ARG_STATE", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AuthEparakstsRequest {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AuthEparakstsRequest[] $VALUES;
    public static final AuthEparakstsRequest ARG_CODE = new AuthEparakstsRequest("ARG_CODE", 0, "code");
    public static final AuthEparakstsRequest ARG_STATE = new AuthEparakstsRequest("ARG_STATE", 1, "state");
    private final String value;

    private static final /* synthetic */ AuthEparakstsRequest[] $values() {
        return new AuthEparakstsRequest[]{ARG_CODE, ARG_STATE};
    }

    public static EnumEntries<AuthEparakstsRequest> getEntries() {
        return $ENTRIES;
    }

    public static AuthEparakstsRequest valueOf(String str) {
        return (AuthEparakstsRequest) Enum.valueOf(AuthEparakstsRequest.class, str);
    }

    public static AuthEparakstsRequest[] values() {
        return (AuthEparakstsRequest[]) $VALUES.clone();
    }

    private AuthEparakstsRequest(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        AuthEparakstsRequest[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
