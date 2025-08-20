package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import y0.C0893z;
/* loaded from: classes.dex */
public final class zzan extends zza implements zzap {
    public zzan(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzap
    public final C0893z zzb(int i3, int i4, int i5) {
        Parcel zza = zza();
        zza.writeInt(i3);
        zza.writeInt(i4);
        zza.writeInt(i5);
        Parcel zzJ = zzJ(1, zza);
        C0893z c0893z = (C0893z) zzc.zza(zzJ, C0893z.CREATOR);
        zzJ.recycle();
        return c0893z;
    }
}
