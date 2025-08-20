package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public final class zzkk {
    public static long zza(long j3, long j4) {
        boolean z3;
        boolean z4 = false;
        if ((j3 ^ j4) < 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j5 = j3 + j4;
        if ((j3 ^ j5) >= 0) {
            z4 = true;
        }
        zzkl.zza(z3 | z4, "checkedAdd", j3, j4);
        return j5;
    }

    public static long zzb(long j3, long j4) {
        boolean z3;
        boolean z4 = false;
        if ((1 ^ j3) >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        long j5 = (-1) + j3;
        if ((j3 ^ j5) >= 0) {
            z4 = true;
        }
        zzkl.zza(z3 | z4, "checkedSubtract", j3, 1L);
        return j5;
    }
}
