package v0;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.location.zza;
import com.google.android.gms.internal.location.zzb;
import com.google.android.gms.internal.location.zzc;
/* loaded from: classes.dex */
public abstract class z extends zzb implements InterfaceC0804A {
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.internal.location.zza, v0.A] */
    public static InterfaceC0804A zzb(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        if (queryLocalInterface instanceof InterfaceC0804A) {
            return (InterfaceC0804A) queryLocalInterface;
        }
        return new zza(iBinder, "com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            zze();
        } else {
            zzc.zzb(parcel);
            zzd((Location) zzc.zza(parcel, Location.CREATOR));
        }
        return true;
    }
}
