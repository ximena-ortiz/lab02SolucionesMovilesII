package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import y.V;
@NullMarked
/* loaded from: classes.dex */
public final class zzs {
    public static int zza(int i3, int i4, String str) {
        String zza;
        if (i3 >= 0 && i3 < i4) {
            return i3;
        }
        if (i3 >= 0) {
            if (i4 < 0) {
                throw new IllegalArgumentException(V.d(i4, "negative size: "));
            }
            zza = zzy.zza("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i4));
        } else {
            zza = zzy.zza("%s (%s) must not be negative", "index", Integer.valueOf(i3));
        }
        throw new IndexOutOfBoundsException(zza);
    }

    public static int zzb(int i3, int i4, String str) {
        if (i3 >= 0 && i3 <= i4) {
            return i3;
        }
        throw new IndexOutOfBoundsException(zzd(i3, i4, "index"));
    }

    public static void zzc(int i3, int i4, int i5) {
        String zzd;
        if (i3 >= 0 && i4 >= i3 && i4 <= i5) {
            return;
        }
        if (i3 >= 0 && i3 <= i5) {
            if (i4 >= 0 && i4 <= i5) {
                zzd = zzy.zza("end index (%s) must not be less than start index (%s)", Integer.valueOf(i4), Integer.valueOf(i3));
            } else {
                zzd = zzd(i4, i5, "end index");
            }
        } else {
            zzd = zzd(i3, i5, "start index");
        }
        throw new IndexOutOfBoundsException(zzd);
    }

    private static String zzd(int i3, int i4, String str) {
        if (i3 < 0) {
            return zzy.zza("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i4 >= 0) {
            return zzy.zza("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i4));
        }
        throw new IllegalArgumentException(V.d(i4, "negative size: "));
    }
}
