package com.google.android.recaptcha.internal;

import sun.misc.Unsafe;
/* loaded from: classes.dex */
final class zzpp extends zzpr {
    public zzpp(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final double zza(Object obj, long j3) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j3));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final float zzb(Object obj, long j3) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j3));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzc(Object obj, long j3, boolean z3) {
        if (zzps.zzb) {
            zzps.zzD(obj, j3, r3 ? (byte) 1 : (byte) 0);
        } else {
            zzps.zzE(obj, j3, r3 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzd(Object obj, long j3, byte b3) {
        if (zzps.zzb) {
            zzps.zzD(obj, j3, b3);
        } else {
            zzps.zzE(obj, j3, b3);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zze(Object obj, long j3, double d) {
        this.zza.putLong(obj, j3, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final void zzf(Object obj, long j3, float f3) {
        this.zza.putInt(obj, j3, Float.floatToIntBits(f3));
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    public final boolean zzg(Object obj, long j3) {
        if (zzps.zzb) {
            return zzps.zzt(obj, j3);
        }
        return zzps.zzu(obj, j3);
    }
}
