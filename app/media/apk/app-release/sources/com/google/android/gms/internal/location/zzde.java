package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.C0445g;
import com.google.android.gms.location.LocationRequest;
import java.util.ArrayList;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzde implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        LocationRequest locationRequest = null;
        ArrayList arrayList = null;
        String str = null;
        String str2 = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        long j3 = Long.MAX_VALUE;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            char c3 = (char) readInt;
            if (c3 != 1) {
                if (c3 != 5) {
                    switch (c3) {
                        case '\b':
                            z3 = AbstractC0708h.F(readInt, parcel);
                            continue;
                        case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                            z4 = AbstractC0708h.F(readInt, parcel);
                            continue;
                        case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                            str = AbstractC0708h.l(readInt, parcel);
                            continue;
                        case 11:
                            z5 = AbstractC0708h.F(readInt, parcel);
                            continue;
                        case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                            z6 = AbstractC0708h.F(readInt, parcel);
                            continue;
                        case '\r':
                            str2 = AbstractC0708h.l(readInt, parcel);
                            continue;
                        case 14:
                            j3 = AbstractC0708h.O(readInt, parcel);
                            continue;
                        default:
                            AbstractC0708h.U(readInt, parcel);
                            continue;
                    }
                } else {
                    arrayList = AbstractC0708h.p(parcel, readInt, C0445g.CREATOR);
                }
            } else {
                locationRequest = (LocationRequest) AbstractC0708h.k(parcel, readInt, LocationRequest.CREATOR);
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzdd(locationRequest, arrayList, z3, z4, str, z5, z6, str2, j3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzdd[i3];
    }
}
