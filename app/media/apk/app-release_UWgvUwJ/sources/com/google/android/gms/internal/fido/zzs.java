package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import t0.C0742B;
import t0.C0793y;
/* loaded from: classes.dex */
public final class zzs extends zza implements IInterface {
    public zzs(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzr zzrVar, C0793y c0793y) {
        Parcel zza = zza();
        int i3 = zzc.zza;
        zza.writeStrongBinder(zzrVar);
        zzc.zzd(zza, c0793y);
        zzb(1, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzr zzrVar, C0742B c0742b) {
        Parcel zza = zza();
        int i3 = zzc.zza;
        zza.writeStrongBinder(zzrVar);
        zzc.zzd(zza, c0742b);
        zzb(2, zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zze zzeVar) {
        Parcel zza = zza();
        int i3 = zzc.zza;
        zza.writeStrongBinder(zzeVar);
        zzb(3, zza);
    }
}
