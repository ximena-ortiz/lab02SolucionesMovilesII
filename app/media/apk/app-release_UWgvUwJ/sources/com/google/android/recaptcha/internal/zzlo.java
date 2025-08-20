package com.google.android.recaptcha.internal;

import java.util.List;
/* loaded from: classes.dex */
final class zzlo implements zzpy {
    private final zzln zza;

    private zzlo(zzln zzlnVar) {
        byte[] bArr = zznl.zzb;
        this.zza = zzlnVar;
        zzlnVar.zza = this;
    }

    public static zzlo zza(zzln zzlnVar) {
        zzlo zzloVar = zzlnVar.zza;
        if (zzloVar != null) {
            return zzloVar;
        }
        return new zzlo(zzlnVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzA(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zznxVar.size(); i6++) {
                    zznxVar.zze(i6);
                    i5 += 8;
                }
                this.zza.zzt(i5);
                while (i4 < zznxVar.size()) {
                    this.zza.zzi(zznxVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zznxVar.size()) {
                this.zza.zzh(i3, zznxVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzi(((Long) list.get(i4)).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzB(int i3, int i4) {
        this.zza.zzs(i3, (i4 >> 31) ^ (i4 + i4));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzC(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    int zze = zzneVar.zze(i6);
                    i5 += zzln.zzA((zze >> 31) ^ (zze + zze));
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    zzln zzlnVar = this.zza;
                    int zze2 = zzneVar.zze(i4);
                    zzlnVar.zzt((zze2 >> 31) ^ (zze2 + zze2));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                zzln zzlnVar2 = this.zza;
                int zze3 = zzneVar.zze(i4);
                zzlnVar2.zzs(i3, (zze3 >> 31) ^ (zze3 + zze3));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int intValue = ((Integer) list.get(i8)).intValue();
                i7 += zzln.zzA((intValue >> 31) ^ (intValue + intValue));
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                zzln zzlnVar3 = this.zza;
                int intValue2 = ((Integer) list.get(i4)).intValue();
                zzlnVar3.zzt((intValue2 >> 31) ^ (intValue2 + intValue2));
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                zzln zzlnVar4 = this.zza;
                int intValue3 = ((Integer) list.get(i4)).intValue();
                zzlnVar4.zzs(i3, (intValue3 >> 31) ^ (intValue3 + intValue3));
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzD(int i3, long j3) {
        this.zza.zzu(i3, (j3 >> 63) ^ (j3 + j3));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzE(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zznxVar.size(); i6++) {
                    long zze = zznxVar.zze(i6);
                    i5 += zzln.zzB((zze >> 63) ^ (zze + zze));
                }
                this.zza.zzt(i5);
                while (i4 < zznxVar.size()) {
                    zzln zzlnVar = this.zza;
                    long zze2 = zznxVar.zze(i4);
                    zzlnVar.zzv((zze2 >> 63) ^ (zze2 + zze2));
                    i4++;
                }
                return;
            }
            while (i4 < zznxVar.size()) {
                zzln zzlnVar2 = this.zza;
                long zze3 = zznxVar.zze(i4);
                zzlnVar2.zzu(i3, (zze3 >> 63) ^ (zze3 + zze3));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                long longValue = ((Long) list.get(i8)).longValue();
                i7 += zzln.zzB((longValue >> 63) ^ (longValue + longValue));
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                zzln zzlnVar3 = this.zza;
                long longValue2 = ((Long) list.get(i4)).longValue();
                zzlnVar3.zzv((longValue2 >> 63) ^ (longValue2 + longValue2));
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                zzln zzlnVar4 = this.zza;
                long longValue3 = ((Long) list.get(i4)).longValue();
                zzlnVar4.zzu(i3, (longValue3 >> 63) ^ (longValue3 + longValue3));
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzF(int i3) {
        this.zza.zzr(i3, 3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzG(int i3, String str) {
        this.zza.zzp(i3, str);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzH(int i3, List list) {
        int i4 = 0;
        if (list instanceof zznu) {
            zznu zznuVar = (zznu) list;
            while (i4 < list.size()) {
                Object zzc = zznuVar.zzc();
                if (zzc instanceof String) {
                    this.zza.zzp(i3, (String) zzc);
                } else {
                    this.zza.zze(i3, (zzle) zzc);
                }
                i4++;
            }
            return;
        }
        while (i4 < list.size()) {
            this.zza.zzp(i3, (String) list.get(i4));
            i4++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzI(int i3, int i4) {
        this.zza.zzs(i3, i4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzJ(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    i5 += zzln.zzA(zzneVar.zze(i6));
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    this.zza.zzt(zzneVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                this.zza.zzs(i3, zzneVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzln.zzA(((Integer) list.get(i8)).intValue());
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzt(((Integer) list.get(i4)).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzs(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzK(int i3, long j3) {
        this.zza.zzu(i3, j3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzL(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zznxVar.size(); i6++) {
                    i5 += zzln.zzB(zznxVar.zze(i6));
                }
                this.zza.zzt(i5);
                while (i4 < zznxVar.size()) {
                    this.zza.zzv(zznxVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zznxVar.size()) {
                this.zza.zzu(i3, zznxVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzln.zzB(((Long) list.get(i8)).longValue());
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzv(((Long) list.get(i4)).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzu(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzb(int i3, boolean z3) {
        this.zza.zzd(i3, z3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzc(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzkv) {
            zzkv zzkvVar = (zzkv) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzkvVar.size(); i6++) {
                    zzkvVar.zzf(i6);
                    i5++;
                }
                this.zza.zzt(i5);
                while (i4 < zzkvVar.size()) {
                    this.zza.zzb(zzkvVar.zzf(i4) ? (byte) 1 : (byte) 0);
                    i4++;
                }
                return;
            }
            while (i4 < zzkvVar.size()) {
                this.zza.zzd(i3, zzkvVar.zzf(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Boolean) list.get(i8)).getClass();
                i7++;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzd(i3, ((Boolean) list.get(i4)).booleanValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzd(int i3, zzle zzleVar) {
        this.zza.zze(i3, zzleVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zze(int i3, List list) {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.zza.zze(i3, (zzle) list.get(i4));
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzf(int i3, double d) {
        this.zza.zzh(i3, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzg(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzmi) {
            zzmi zzmiVar = (zzmi) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzmiVar.size(); i6++) {
                    zzmiVar.zze(i6);
                    i5 += 8;
                }
                this.zza.zzt(i5);
                while (i4 < zzmiVar.size()) {
                    this.zza.zzi(Double.doubleToRawLongBits(zzmiVar.zze(i4)));
                    i4++;
                }
                return;
            }
            while (i4 < zzmiVar.size()) {
                this.zza.zzh(i3, Double.doubleToRawLongBits(zzmiVar.zze(i4)));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Double) list.get(i8)).getClass();
                i7 += 8;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    @Deprecated
    public final void zzh(int i3) {
        this.zza.zzr(i3, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzi(int i3, int i4) {
        this.zza.zzj(i3, i4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzj(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    i5 += zzln.zzB(zzneVar.zze(i6));
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    this.zza.zzk(zzneVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                this.zza.zzj(i3, zzneVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzln.zzB(((Integer) list.get(i8)).intValue());
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzk(((Integer) list.get(i4)).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzj(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzk(int i3, int i4) {
        this.zza.zzf(i3, i4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzl(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    zzneVar.zze(i6);
                    i5 += 4;
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    this.zza.zzg(zzneVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                this.zza.zzf(i3, zzneVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzg(((Integer) list.get(i4)).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzf(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzm(int i3, long j3) {
        this.zza.zzh(i3, j3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzn(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zznxVar.size(); i6++) {
                    zznxVar.zze(i6);
                    i5 += 8;
                }
                this.zza.zzt(i5);
                while (i4 < zznxVar.size()) {
                    this.zza.zzi(zznxVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zznxVar.size()) {
                this.zza.zzh(i3, zznxVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Long) list.get(i8)).getClass();
                i7 += 8;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzi(((Long) list.get(i4)).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzh(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzo(int i3, float f3) {
        this.zza.zzf(i3, Float.floatToRawIntBits(f3));
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzp(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzmv) {
            zzmv zzmvVar = (zzmv) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzmvVar.size(); i6++) {
                    zzmvVar.zze(i6);
                    i5 += 4;
                }
                this.zza.zzt(i5);
                while (i4 < zzmvVar.size()) {
                    this.zza.zzg(Float.floatToRawIntBits(zzmvVar.zze(i4)));
                    i4++;
                }
                return;
            }
            while (i4 < zzmvVar.size()) {
                this.zza.zzf(i3, Float.floatToRawIntBits(zzmvVar.zze(i4)));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Float) list.get(i8)).getClass();
                i7 += 4;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzf(i3, Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzq(int i3, Object obj, zzow zzowVar) {
        zzln zzlnVar = this.zza;
        zzlnVar.zzr(i3, 3);
        zzowVar.zzj((zzoi) obj, zzlnVar.zza);
        zzlnVar.zzr(i3, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzr(int i3, int i4) {
        this.zza.zzj(i3, i4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzs(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    i5 += zzln.zzB(zzneVar.zze(i6));
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    this.zza.zzk(zzneVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                this.zza.zzj(i3, zzneVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzln.zzB(((Integer) list.get(i8)).intValue());
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzk(((Integer) list.get(i4)).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzj(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzt(int i3, long j3) {
        this.zza.zzu(i3, j3);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzu(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zznx) {
            zznx zznxVar = (zznx) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zznxVar.size(); i6++) {
                    i5 += zzln.zzB(zznxVar.zze(i6));
                }
                this.zza.zzt(i5);
                while (i4 < zznxVar.size()) {
                    this.zza.zzv(zznxVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zznxVar.size()) {
                this.zza.zzu(i3, zznxVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                i7 += zzln.zzB(((Long) list.get(i8)).longValue());
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzv(((Long) list.get(i4)).longValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzu(i3, ((Long) list.get(i4)).longValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzv(int i3, Object obj, zzow zzowVar) {
        this.zza.zzm(i3, (zzoi) obj, zzowVar);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzw(int i3, Object obj) {
        if (obj instanceof zzle) {
            this.zza.zzo(i3, (zzle) obj);
        } else {
            this.zza.zzn(i3, (zzoi) obj);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzx(int i3, int i4) {
        this.zza.zzf(i3, i4);
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzy(int i3, List list, boolean z3) {
        int i4 = 0;
        if (list instanceof zzne) {
            zzne zzneVar = (zzne) list;
            if (z3) {
                this.zza.zzr(i3, 2);
                int i5 = 0;
                for (int i6 = 0; i6 < zzneVar.size(); i6++) {
                    zzneVar.zze(i6);
                    i5 += 4;
                }
                this.zza.zzt(i5);
                while (i4 < zzneVar.size()) {
                    this.zza.zzg(zzneVar.zze(i4));
                    i4++;
                }
                return;
            }
            while (i4 < zzneVar.size()) {
                this.zza.zzf(i3, zzneVar.zze(i4));
                i4++;
            }
        } else if (z3) {
            this.zza.zzr(i3, 2);
            int i7 = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                ((Integer) list.get(i8)).getClass();
                i7 += 4;
            }
            this.zza.zzt(i7);
            while (i4 < list.size()) {
                this.zza.zzg(((Integer) list.get(i4)).intValue());
                i4++;
            }
        } else {
            while (i4 < list.size()) {
                this.zza.zzf(i3, ((Integer) list.get(i4)).intValue());
                i4++;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpy
    public final void zzz(int i3, long j3) {
        this.zza.zzh(i3, j3);
    }
}
