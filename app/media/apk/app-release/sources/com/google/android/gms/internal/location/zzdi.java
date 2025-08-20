package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import n1.H0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzdi implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        String str = null;
        int i3 = 0;
        short s2 = 0;
        int i4 = 0;
        double d = 0.0d;
        double d3 = 0.0d;
        float f3 = 0.0f;
        long j3 = 0;
        int i5 = -1;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
                case 2:
                    j3 = AbstractC0708h.O(readInt, parcel);
                    break;
                case 3:
                    AbstractC0708h.k0(parcel, readInt, 4);
                    s2 = (short) parcel.readInt();
                    break;
                case 4:
                    d = AbstractC0708h.H(readInt, parcel);
                    break;
                case 5:
                    d3 = AbstractC0708h.H(readInt, parcel);
                    break;
                case 6:
                    f3 = AbstractC0708h.J(readInt, parcel);
                    break;
                case 7:
                    i3 = AbstractC0708h.M(readInt, parcel);
                    break;
                case '\b':
                    i4 = AbstractC0708h.M(readInt, parcel);
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    i5 = AbstractC0708h.M(readInt, parcel);
                    break;
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzdh(str, i3, s2, d, d3, f3, j3, i4, i5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzdh[i3];
    }
}
