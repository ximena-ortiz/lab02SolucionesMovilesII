package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC0557a;
import v0.InterfaceC0804A;
import v0.w;
import v0.x;
import v0.z;
import w0.AbstractC0822g;
@Deprecated
/* loaded from: classes.dex */
public final class zzdf extends AbstractC0557a {
    public static final Parcelable.Creator<zzdf> CREATOR = new zzdg();
    private final int zza;
    private final zzdd zzb;
    private final InterfaceC0804A zzc;
    private final x zzd;
    private final PendingIntent zze;
    private final zzk zzf;
    private final String zzg;

    public zzdf(int i3, zzdd zzddVar, IBinder iBinder, IBinder iBinder2, PendingIntent pendingIntent, IBinder iBinder3, String str) {
        InterfaceC0804A interfaceC0804A;
        x xVar;
        this.zza = i3;
        this.zzb = zzddVar;
        zzk zzkVar = null;
        if (iBinder != null) {
            interfaceC0804A = z.zzb(iBinder);
        } else {
            interfaceC0804A = null;
        }
        this.zzc = interfaceC0804A;
        this.zze = pendingIntent;
        if (iBinder2 != null) {
            xVar = w.zzb(iBinder2);
        } else {
            xVar = null;
        }
        this.zzd = xVar;
        if (iBinder3 != null) {
            IInterface queryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            if (queryLocalInterface instanceof zzk) {
                zzkVar = (zzk) queryLocalInterface;
            } else {
                zzkVar = new zzi(iBinder3);
            }
        }
        this.zzf = zzkVar;
        this.zzg = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        IBinder asBinder;
        IBinder asBinder2;
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.zza;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0822g.B(parcel, 2, this.zzb, i3, false);
        InterfaceC0804A interfaceC0804A = this.zzc;
        IBinder iBinder = null;
        if (interfaceC0804A == null) {
            asBinder = null;
        } else {
            asBinder = interfaceC0804A.asBinder();
        }
        AbstractC0822g.w(parcel, 3, asBinder);
        AbstractC0822g.B(parcel, 4, this.zze, i3, false);
        x xVar = this.zzd;
        if (xVar == null) {
            asBinder2 = null;
        } else {
            asBinder2 = xVar.asBinder();
        }
        AbstractC0822g.w(parcel, 5, asBinder2);
        zzk zzkVar = this.zzf;
        if (zzkVar != null) {
            iBinder = zzkVar.asBinder();
        }
        AbstractC0822g.w(parcel, 6, iBinder);
        AbstractC0822g.C(parcel, 8, this.zzg, false);
        AbstractC0822g.L(H2, parcel);
    }
}
