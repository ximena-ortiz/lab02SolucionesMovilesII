package com.google.android.recaptcha.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class zzpl {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i3, int i4);

    public abstract void zze(Object obj, int i3, long j3);

    public abstract void zzf(Object obj, int i3, Object obj2);

    public abstract void zzg(Object obj, int i3, zzle zzleVar);

    public abstract void zzh(Object obj, int i3, long j3);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzov zzovVar, int i3) {
        int zzd = zzovVar.zzd();
        int i4 = zzd >>> 3;
        int i5 = zzd & 7;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 != 4) {
                            if (i5 == 5) {
                                zzd(obj, i4, zzovVar.zzf());
                                return true;
                            }
                            throw new zznm("Protocol message tag had invalid wire type.");
                        }
                        return false;
                    }
                    Object zzb = zzb();
                    int i6 = i4 << 3;
                    int i7 = i3 + 1;
                    if (i7 < zza) {
                        while (zzovVar.zzc() != Integer.MAX_VALUE && zzk(zzb, zzovVar, i7)) {
                        }
                        if ((i6 | 4) == zzovVar.zzd()) {
                            zzf(obj, i4, zzc(zzb));
                            return true;
                        }
                        throw new zznn("Protocol message end-group tag did not match expected tag.");
                    }
                    throw new zznn("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
                zzg(obj, i4, zzovVar.zzp());
                return true;
            }
            zze(obj, i4, zzovVar.zzk());
            return true;
        }
        zzh(obj, i4, zzovVar.zzl());
        return true;
    }
}
