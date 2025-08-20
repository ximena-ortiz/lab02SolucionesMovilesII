package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import e0.C0539c;
import java.util.List;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zze implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        List zzk = zzds.zzk();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        zzd zzdVar = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i3 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 2:
                    i4 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 3:
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
                case 4:
                    str2 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 5:
                    i5 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 6:
                    str3 = AbstractC0708h.l(readInt, parcel);
                    break;
                case 7:
                    zzdVar = (zzd) AbstractC0708h.k(parcel, readInt, zzd.CREATOR);
                    break;
                case '\b':
                    zzk = AbstractC0708h.p(parcel, readInt, C0539c.CREATOR);
                    break;
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzd(i3, i4, str, str2, str3, i5, zzk, zzdVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzd[i3];
    }
}
