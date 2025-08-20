package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;
/* loaded from: classes.dex */
public final class H extends zzb {

    /* renamed from: a  reason: collision with root package name */
    public AbstractC0444f f4078a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4079b;

    public H(AbstractC0444f abstractC0444f, int i3) {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        this.f4078a = abstractC0444f;
        this.f4079b = i3;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        int i5 = this.f4079b;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                L l3 = (L) zzc.zza(parcel, L.CREATOR);
                zzc.zzb(parcel);
                AbstractC0444f abstractC0444f = this.f4078a;
                F.i(abstractC0444f, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                F.h(l3);
                AbstractC0444f.zzj(abstractC0444f, l3);
                Bundle bundle = l3.f4085a;
                F.i(this.f4078a, "onPostInitComplete can be called only once per call to getRemoteService");
                this.f4078a.onPostInitHandler(readInt, readStrongBinder, bundle, i5);
                this.f4078a = null;
            } else {
                parcel.readInt();
                Bundle bundle2 = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
                zzc.zzb(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            zzc.zzb(parcel);
            F.i(this.f4078a, "onPostInitComplete can be called only once per call to getRemoteService");
            this.f4078a.onPostInitHandler(parcel.readInt(), parcel.readStrongBinder(), (Bundle) zzc.zza(parcel, Bundle.CREATOR), i5);
            this.f4078a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
