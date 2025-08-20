package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class zzhf extends zzhh {
    public zzhf(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final double zza(Object obj, long j3) {
        return Double.longBitsToDouble(zzj(obj, j3));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final float zzb(Object obj, long j3) {
        return Float.intBitsToFloat(zzi(obj, j3));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zzc(Object obj, long j3, boolean z3) {
        if (zzhi.zza) {
            zzhi.zzi(obj, j3, z3);
        } else {
            zzhi.zzj(obj, j3, z3);
        }
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zzd(Object obj, long j3, double d) {
        zzn(obj, j3, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final void zze(Object obj, long j3, float f3) {
        zzm(obj, j3, Float.floatToIntBits(f3));
    }

    @Override // com.google.android.gms.internal.auth.zzhh
    public final boolean zzf(Object obj, long j3) {
        if (zzhi.zza) {
            return zzhi.zzq(obj, j3);
        }
        return zzhi.zzr(obj, j3);
    }
}
