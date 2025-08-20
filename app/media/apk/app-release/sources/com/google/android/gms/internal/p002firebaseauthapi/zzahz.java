package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import p0.AbstractC0708h;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzahz  reason: invalid package */
/* loaded from: classes.dex */
public final class zzahz implements Parcelable.Creator<zzaia> {
    @Override // android.os.Parcelable.Creator
    public final zzaia createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        while (parcel.dataPosition() < Y2) {
            AbstractC0708h.U(parcel.readInt(), parcel);
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzaia();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaia[] newArray(int i3) {
        return new zzaia[i3];
    }
}
