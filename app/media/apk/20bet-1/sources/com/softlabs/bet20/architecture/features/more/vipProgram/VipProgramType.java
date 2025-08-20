package com.softlabs.bet20.architecture.features.more.vipProgram;

import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Const.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/VipProgramType;", "", GlobalKt.ARG_VIP_TYPE, "", "(Ljava/lang/String;ILjava/lang/String;)V", "CASINO", "SPORT", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipProgramType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VipProgramType[] $VALUES;
    public static final VipProgramType CASINO = new VipProgramType("CASINO", 0, "CASINO");
    public static final VipProgramType SPORT = new VipProgramType("SPORT", 1, "SPORT");

    private static final /* synthetic */ VipProgramType[] $values() {
        return new VipProgramType[]{CASINO, SPORT};
    }

    public static EnumEntries<VipProgramType> getEntries() {
        return $ENTRIES;
    }

    public static VipProgramType valueOf(String str) {
        return (VipProgramType) Enum.valueOf(VipProgramType.class, str);
    }

    public static VipProgramType[] values() {
        return (VipProgramType[]) $VALUES.clone();
    }

    private VipProgramType(String str, int i, String str2) {
    }

    static {
        VipProgramType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
