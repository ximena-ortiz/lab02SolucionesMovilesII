package com.google.android.gms.internal.auth;

import android.os.Parcel;
import b0.C0343b;
/* loaded from: classes.dex */
public abstract class zzbf extends zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.auth.api.internal.IAuthCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            String readString = parcel.readString();
            zzc.zzb(parcel);
            zzc(readString);
        } else {
            zzc.zzb(parcel);
            zzb((C0343b) zzc.zza(parcel, C0343b.CREATOR));
        }
        parcel2.writeNoException();
        return true;
    }
}
