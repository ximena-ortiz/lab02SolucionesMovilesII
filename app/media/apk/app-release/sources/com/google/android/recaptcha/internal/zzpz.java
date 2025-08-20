package com.google.android.recaptcha.internal;
/* loaded from: classes.dex */
public final class zzpz {
    static {
        zzmj zzi = zzml.zzi();
        zzi.zzf(-315576000000L);
        zzi.zze(-999999999);
        zzml zzmlVar = (zzml) zzi.zzk();
        zzmj zzi2 = zzml.zzi();
        zzi2.zzf(315576000000L);
        zzi2.zze(999999999);
        zzml zzmlVar2 = (zzml) zzi2.zzk();
        zzmj zzi3 = zzml.zzi();
        zzi3.zzf(0L);
        zzi3.zze(0);
        zzml zzmlVar3 = (zzml) zzi3.zzk();
    }

    public static zzml zza(long j3) {
        int i3;
        int i4 = (int) (j3 % 1000000000);
        long j4 = j3 / 1000000000;
        if (i4 <= -1000000000 || i4 >= 1000000000) {
            j4 = zzkk.zza(j4, i4 / 1000000000);
            i4 %= 1000000000;
        }
        if (j4 > 0 && i4 < 0) {
            i4 += 1000000000;
            j4--;
        }
        if (j4 < 0 && i4 > 0) {
            i4 -= 1000000000;
            j4++;
        }
        zzmj zzi = zzml.zzi();
        zzi.zzf(j4);
        zzi.zze(i4);
        zzml zzmlVar = (zzml) zzi.zzk();
        long zzg = zzmlVar.zzg();
        int zzf = zzmlVar.zzf();
        if (zzg >= -315576000000L && zzg <= 315576000000L && zzf >= -999999999 && zzf < 1000000000 && ((zzg >= 0 && zzf >= 0) || (i3 <= 0 && zzf <= 0))) {
            return zzmlVar;
        }
        throw new IllegalArgumentException("Duration is not valid. See proto definition for valid values. Seconds (" + zzg + ") must be in range [-315,576,000,000, +315,576,000,000]. Nanos (" + zzf + ") must be in range [-999,999,999, +999,999,999]. Nanos must have the same sign as seconds");
    }
}
