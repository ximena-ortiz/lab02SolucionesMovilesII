package com.google.android.gms.internal.maps;

import W0.z;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import o0.InterfaceC0689a;
import y0.C0885r;
/* loaded from: classes.dex */
public final class zzg extends zza implements zzi {
    public zzg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzd() {
        return z.i(zzJ(4, zza()));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zze(float f3) {
        Parcel zza = zza();
        zza.writeFloat(f3);
        return z.i(zzJ(5, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzf(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        return z.i(zzJ(2, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzg(Bitmap bitmap) {
        Parcel zza = zza();
        zzc.zzd(zza, bitmap);
        return z.i(zzJ(6, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzh(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        return z.i(zzJ(3, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzi(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        return z.i(zzJ(7, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzj(C0885r c0885r) {
        Parcel zza = zza();
        zzc.zzd(zza, c0885r);
        return z.i(zzJ(8, zza));
    }

    @Override // com.google.android.gms.internal.maps.zzi
    public final InterfaceC0689a zzk(int i3) {
        Parcel zza = zza();
        zza.writeInt(i3);
        return z.i(zzJ(1, zza));
    }
}
