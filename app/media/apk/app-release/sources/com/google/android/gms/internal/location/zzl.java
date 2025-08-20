package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.Parcel;
/* loaded from: classes.dex */
public abstract class zzl extends zzb implements zzm {
    public zzl() {
        super("com.google.android.gms.location.internal.IGeofencerCallbacks");
    }

    @Override // com.google.android.gms.internal.location.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return false;
                }
                zzc.zzb(parcel);
                zzc(parcel.readInt(), (PendingIntent) zzc.zza(parcel, PendingIntent.CREATOR));
            } else {
                int readInt = parcel.readInt();
                String[] createStringArray = parcel.createStringArray();
                zzc.zzb(parcel);
                zzd(readInt, createStringArray);
            }
        } else {
            int readInt2 = parcel.readInt();
            String[] createStringArray2 = parcel.createStringArray();
            zzc.zzb(parcel);
            zzb(readInt2, createStringArray2);
        }
        return true;
    }
}
