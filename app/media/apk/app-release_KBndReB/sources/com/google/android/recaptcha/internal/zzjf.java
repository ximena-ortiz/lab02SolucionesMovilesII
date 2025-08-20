package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public final class zzjf {
    public static void zza(boolean z3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException();
    }

    public static void zzb(boolean z3, Object obj) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException((String) obj);
    }

    public static void zzc(boolean z3, String str, char c3) {
        if (z3) {
            return;
        }
        throw new IllegalArgumentException(zzji.zza(str, Character.valueOf(c3)));
    }

    public static void zzd(int i3, int i4, int i5) {
        String zzf;
        if (i3 >= 0 && i4 >= i3 && i4 <= i5) {
            return;
        }
        if (i3 >= 0 && i3 <= i5) {
            if (i4 >= 0 && i4 <= i5) {
                zzf = zzji.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            } else {
                zzf = zzf(i4, i5, "end index");
            }
        } else {
            zzf = zzf(i3, i5, "start index");
        }
        throw new IndexOutOfBoundsException(zzf);
    }

    public static void zze(boolean z3, Object obj) {
        if (z3) {
            return;
        }
        throw new IllegalStateException((String) obj);
    }

    private static String zzf(int i3, int i4, String str) {
        if (i3 < 0) {
            return zzji.zza("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        return zzji.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
    }
}
