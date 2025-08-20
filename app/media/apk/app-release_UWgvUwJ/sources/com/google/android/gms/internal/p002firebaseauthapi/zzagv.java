package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import p0.AbstractC0708h;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzagv  reason: invalid package */
/* loaded from: classes.dex */
public final class zzagv implements Parcelable.Creator<zzagw> {
    @Override // android.os.Parcelable.Creator
    public final zzagw createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        String str = null;
        String str2 = null;
        Long l3 = null;
        String str3 = null;
        Long l4 = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            char c3 = (char) readInt;
            if (c3 != 2) {
                if (c3 != 3) {
                    if (c3 != 4) {
                        if (c3 != 5) {
                            if (c3 != 6) {
                                AbstractC0708h.U(readInt, parcel);
                            } else {
                                l4 = AbstractC0708h.P(readInt, parcel);
                            }
                        } else {
                            str3 = AbstractC0708h.l(readInt, parcel);
                        }
                    } else {
                        l3 = AbstractC0708h.P(readInt, parcel);
                    }
                } else {
                    str2 = AbstractC0708h.l(readInt, parcel);
                }
            } else {
                str = AbstractC0708h.l(readInt, parcel);
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzagw(str, str2, l3, str3, l4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzagw[] newArray(int i3) {
        return new zzagw[i3];
    }
}
