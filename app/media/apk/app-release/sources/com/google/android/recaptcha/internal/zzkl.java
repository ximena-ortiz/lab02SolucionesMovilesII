package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
final class zzkl {
    public static void zza(boolean z3, String str, long j3, long j4) {
        if (z3) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j3 + ", " + j4 + ")");
    }

    public static void zzb(boolean z3) {
        if (z3) {
            return;
        }
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }
}
