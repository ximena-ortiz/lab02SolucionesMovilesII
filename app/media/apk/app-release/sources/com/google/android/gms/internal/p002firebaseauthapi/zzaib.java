package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: com.google.android.gms.internal.firebase-auth-api.zzaib  reason: invalid package */
/* loaded from: classes.dex */
public final class zzaib implements Parcelable.Creator<zzaic> {
    @Override // android.os.Parcelable.Creator
    public final zzaic createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        String str12 = null;
        String str13 = null;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 2:
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
                case 3:
                    str2 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 4:
                    str3 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 5:
                    str4 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 6:
                    str5 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 7:
                    str6 = AbstractC0708h.l(readInt, parcel);
                    break;
                case '\b':
                    str7 = AbstractC0708h.l(readInt, parcel);
                    break;
                case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                    str8 = AbstractC0708h.l(readInt, parcel);
                    break;
                case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                    z3 = AbstractC0708h.F(readInt, parcel);
                    break;
                case 11:
                    z4 = AbstractC0708h.F(readInt, parcel);
                    break;
                case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                    str9 = AbstractC0708h.l(readInt, parcel);
                    break;
                case '\r':
                    str10 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 14:
                    str11 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 15:
                    str12 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 16:
                    z5 = AbstractC0708h.F(readInt, parcel);
                    break;
                case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                    str13 = AbstractC0708h.l(readInt, parcel);
                    break;
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzaic(str, str2, str3, str4, str5, str6, str7, str8, z3, z4, str9, str10, str11, str12, z5, str13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaic[] newArray(int i3) {
        return new zzaic[i3];
    }
}
