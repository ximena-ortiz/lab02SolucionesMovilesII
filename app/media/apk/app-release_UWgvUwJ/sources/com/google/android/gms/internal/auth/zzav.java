package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.F;
import f0.AbstractC0557a;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class zzav extends AbstractC0557a {
    public static final Parcelable.Creator<zzav> CREATOR = new zzaw();
    final int zza;
    public final String zzb;
    public final int zzc;

    public zzav(int i3, String str, int i4) {
        this.zza = 1;
        F.h(str);
        this.zzb = str;
        this.zzc = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        int i4 = this.zza;
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(i4);
        AbstractC0822g.C(parcel, 2, this.zzb, false);
        int i5 = this.zzc;
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(i5);
        AbstractC0822g.L(H2, parcel);
    }

    public zzav(String str, int i3) {
        this(1, str, i3);
    }
}
