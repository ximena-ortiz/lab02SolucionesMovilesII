package com.google.android.gms.internal.location;

import android.os.Parcel;
import v0.n;
/* loaded from: classes.dex */
public abstract class zzr extends zzb implements zzs {
    public zzr() {
        super("com.google.android.gms.location.internal.ISettingsCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 == 1) {
            zzc.zzb(parcel);
            zzb((n) zzc.zza(parcel, n.CREATOR));
            return true;
        }
        return false;
    }
}
