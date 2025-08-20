package x0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.maps.zza;
import com.google.android.gms.internal.maps.zzc;
import com.google.android.gms.maps.GoogleMapOptions;
import o0.BinderC0690b;
/* renamed from: x0.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0833e extends zza {
    /* JADX WARN: Multi-variable type inference failed */
    public final C0829a a() {
        C0829a zzaVar;
        Parcel zzJ = zzJ(4, zza());
        IBinder readStrongBinder = zzJ.readStrongBinder();
        if (readStrongBinder == null) {
            zzaVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (queryLocalInterface instanceof C0829a) {
                zzaVar = (C0829a) queryLocalInterface;
            } else {
                zzaVar = new zza(readStrongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            }
        }
        zzJ.recycle();
        return zzaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g b(BinderC0690b binderC0690b, GoogleMapOptions googleMapOptions) {
        g zzaVar;
        Parcel zza = zza();
        zzc.zze(zza, binderC0690b);
        zzc.zzd(zza, googleMapOptions);
        Parcel zzJ = zzJ(3, zza);
        IBinder readStrongBinder = zzJ.readStrongBinder();
        if (readStrongBinder == null) {
            zzaVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
            if (queryLocalInterface instanceof g) {
                zzaVar = (g) queryLocalInterface;
            } else {
                zzaVar = new zza(readStrongBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
            }
        }
        zzJ.recycle();
        return zzaVar;
    }
}
