package com.softlabs.bet20.architecture.core.common.utlis;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VibratorUtil.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrator;", "", "vibrator", "Landroid/os/Vibrator;", "context", "Landroid/content/Context;", "(Landroid/os/Vibrator;Landroid/content/Context;)V", "isHapticEnabled", "", "makeVibration", "", "effect", "Landroid/os/VibrationEffect;", "milliseconds", "", "amplitude", "", "timings", "", "vibrate", "vibrationEffect", "Lcom/softlabs/bet20/architecture/core/common/utlis/CustomVibrationEffect;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomVibrator {
    public static final int $stable = 8;
    private final boolean isHapticEnabled;
    private final Vibrator vibrator;

    /* compiled from: VibratorUtil.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CustomVibrationEffect.values().length];
            try {
                iArr[CustomVibrationEffect.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CustomVibrationEffect.RIGID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CustomVibrationEffect.FAILURE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CustomVibrationEffect.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public CustomVibrator(Vibrator vibrator, Context context) {
        Intrinsics.checkNotNullParameter(vibrator, "vibrator");
        Intrinsics.checkNotNullParameter(context, "context");
        this.vibrator = vibrator;
        this.isHapticEnabled = Settings.System.getInt(context.getContentResolver(), "haptic_feedback_enabled") == 1;
    }

    public final void vibrate(CustomVibrationEffect vibrationEffect) {
        VibrationEffect createWaveform;
        VibrationEffect createWaveform2;
        Intrinsics.checkNotNullParameter(vibrationEffect, "vibrationEffect");
        if (this.isHapticEnabled) {
            int i = WhenMappings.$EnumSwitchMapping$0[vibrationEffect.ordinal()];
            if (i == 1) {
                makeVibration(25L, 50);
            } else if (i == 2) {
                makeVibration(25L, 100);
            } else if (i == 3) {
                long[] jArr = {0, 30, 100, 30, 100, 30, 100, 60};
                if (Build.VERSION.SDK_INT >= 26) {
                    createWaveform = VibrationEffect.createWaveform(jArr, -1);
                    Intrinsics.checkNotNull(createWaveform);
                    makeVibration(createWaveform);
                    return;
                }
                makeVibration(jArr);
            } else if (i != 4) {
            } else {
                long[] jArr2 = {0, 30, 100, 50};
                if (Build.VERSION.SDK_INT >= 26) {
                    createWaveform2 = VibrationEffect.createWaveform(jArr2, -1);
                    Intrinsics.checkNotNull(createWaveform2);
                    makeVibration(createWaveform2);
                    return;
                }
                makeVibration(jArr2);
            }
        }
    }

    private final void makeVibration(long j, int i) {
        VibrationEffect createOneShot;
        if (Build.VERSION.SDK_INT >= 26) {
            Vibrator vibrator = this.vibrator;
            createOneShot = VibrationEffect.createOneShot(j, i);
            vibrator.vibrate(createOneShot);
            return;
        }
        this.vibrator.vibrate(j);
    }

    private final void makeVibration(VibrationEffect vibrationEffect) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.vibrator.vibrate(vibrationEffect);
        }
    }

    private final void makeVibration(long[] jArr) {
        this.vibrator.vibrate(jArr, -1);
    }
}
