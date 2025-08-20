package com.google.android.gms.internal.fido;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
public abstract class zzd extends zzb implements zze {
    public zzd() {
        super("com.google.android.gms.fido.fido2.api.IBooleanCallback");
    }

    @Override // com.google.android.gms.internal.fido.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        boolean z3 = false;
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            zzc.zzc(parcel);
            zzc((Status) zzc.zza(parcel, Status.CREATOR));
        } else {
            int i5 = zzc.zza;
            int readInt = parcel.readInt();
            zzc.zzc(parcel);
            if (readInt != 0) {
                z3 = true;
            }
            zzb(z3);
        }
        parcel2.writeNoException();
        return true;
    }
}
