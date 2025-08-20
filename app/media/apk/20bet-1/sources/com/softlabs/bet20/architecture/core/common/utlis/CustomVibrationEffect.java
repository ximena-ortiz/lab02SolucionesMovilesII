package com.softlabs.bet20.architecture.core.common.utlis;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: VibratorUtil.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrationEffect;", "", "(Ljava/lang/String;I)V", "LIGHT", "RIGID", "FAILURE", "SUCCESS", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomVibrationEffect {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CustomVibrationEffect[] $VALUES;
    public static final CustomVibrationEffect LIGHT = new CustomVibrationEffect("LIGHT", 0);
    public static final CustomVibrationEffect RIGID = new CustomVibrationEffect("RIGID", 1);
    public static final CustomVibrationEffect FAILURE = new CustomVibrationEffect("FAILURE", 2);
    public static final CustomVibrationEffect SUCCESS = new CustomVibrationEffect("SUCCESS", 3);

    private static final /* synthetic */ CustomVibrationEffect[] $values() {
        return new CustomVibrationEffect[]{LIGHT, RIGID, FAILURE, SUCCESS};
    }

    public static EnumEntries<CustomVibrationEffect> getEntries() {
        return $ENTRIES;
    }

    public static CustomVibrationEffect valueOf(String str) {
        return (CustomVibrationEffect) Enum.valueOf(CustomVibrationEffect.class, str);
    }

    public static CustomVibrationEffect[] values() {
        return (CustomVibrationEffect[]) $VALUES.clone();
    }

    private CustomVibrationEffect(String str, int i) {
    }

    static {
        CustomVibrationEffect[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
