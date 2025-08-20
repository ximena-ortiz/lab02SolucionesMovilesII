package com.google.android.gms.internal.p002firebaseauthapi;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzamv  reason: invalid package */
/* loaded from: classes.dex */
abstract class zzamv<T, B> {
    private static volatile int zza = 100;

    public abstract int zza(T t2);

    public abstract B zza();

    public abstract T zza(T t2, T t3);

    public abstract void zza(B b3, int i3, int i4);

    public abstract void zza(B b3, int i3, long j3);

    public abstract void zza(B b3, int i3, zzaiw zzaiwVar);

    public abstract void zza(B b3, int i3, T t2);

    public abstract void zza(T t2, zzanm zzanmVar);

    public abstract boolean zza(zzamd zzamdVar);

    public final boolean zza(B b3, zzamd zzamdVar, int i3) {
        int zzd = zzamdVar.zzd();
        int i4 = zzd >>> 3;
        int i5 = zzd & 7;
        if (i5 == 0) {
            zzb(b3, i4, zzamdVar.zzl());
            return true;
        } else if (i5 == 1) {
            zza((zzamv<T, B>) b3, i4, zzamdVar.zzk());
            return true;
        } else if (i5 == 2) {
            zza((zzamv<T, B>) b3, i4, zzamdVar.zzp());
            return true;
        } else if (i5 != 3) {
            if (i5 == 4) {
                if (i3 != 0) {
                    return false;
                }
                throw zzakm.zzb();
            } else if (i5 == 5) {
                zza((zzamv<T, B>) b3, i4, zzamdVar.zzf());
                return true;
            } else {
                throw zzakm.zza();
            }
        } else {
            B zza2 = zza();
            int i6 = 4 | (i4 << 3);
            int i7 = i3 + 1;
            if (i7 < zza) {
                while (zzamdVar.zzc() != Integer.MAX_VALUE && zza((zzamv<T, B>) zza2, zzamdVar, i7)) {
                }
                if (i6 == zzamdVar.zzd()) {
                    zza((zzamv<T, B>) b3, i4, (int) zze(zza2));
                    return true;
                }
                throw zzakm.zzb();
            }
            throw zzakm.zzh();
        }
    }

    public abstract int zzb(T t2);

    public abstract void zzb(B b3, int i3, long j3);

    public abstract void zzb(T t2, zzanm zzanmVar);

    public abstract void zzb(Object obj, B b3);

    public abstract B zzc(Object obj);

    public abstract void zzc(Object obj, T t2);

    public abstract T zzd(Object obj);

    public abstract T zze(B b3);

    public abstract void zzf(Object obj);
}
