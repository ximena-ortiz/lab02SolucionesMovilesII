package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.Parcelable;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzba implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        int i3 = 0;
        String str = null;
        byte[] bArr = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            char c3 = (char) readInt;
            if (c3 != 1) {
                if (c3 != 2) {
                    if (c3 != 3) {
                        AbstractC0708h.U(readInt, parcel);
                    } else {
                        bArr = AbstractC0708h.i(readInt, parcel);
                    }
                } else {
                    str = AbstractC0708h.l(readInt, parcel);
                }
            } else {
                i3 = AbstractC0708h.M(readInt, parcel);
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzaz(i3, str, bArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzaz[i3];
    }
}
