package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzbb extends AbstractC0557a {
    public static final Parcelable.Creator<zzbb> CREATOR = new zzbc();
    final int zza;
    public final String zzb;
    public final PendingIntent zzc;

    public zzbb(int i3, String str, PendingIntent pendingIntent) {
        this.zza = 1;
        F.h(str);
        this.zzb = str;
        F.h(pendingIntent);
        this.zzc = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.zza;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 2, this.zzb, false);
        AbstractC0822g.B(parcel, 3, this.zzc, i3, false);
        AbstractC0822g.L(H2, parcel);
    }

    public zzbb(String str, PendingIntent pendingIntent) {
        this(1, str, pendingIntent);
    }
}
