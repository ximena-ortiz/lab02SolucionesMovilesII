package com.google.android.gms.internal.p001authapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.credentials.Credential;
import p0.AbstractC0708h;
/* renamed from: com.google.android.gms.internal.auth-api.zbv  reason: invalid package */
/* loaded from: classes.dex */
public final class zbv implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        Credential credential = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            if (((char) readInt) != 1) {
                AbstractC0708h.U(readInt, parcel);
            } else {
                credential = (Credential) AbstractC0708h.k(parcel, readInt, Credential.CREATOR);
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zbu(credential);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zbu[i3];
    }
}
