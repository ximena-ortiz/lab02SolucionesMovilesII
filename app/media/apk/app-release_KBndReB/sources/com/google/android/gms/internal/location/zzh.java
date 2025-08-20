package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzh implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        Status status = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            if (((char) readInt) != 1) {
                AbstractC0708h.U(readInt, parcel);
            } else {
                status = (Status) AbstractC0708h.k(parcel, readInt, Status.CREATOR);
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzg(status);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzg[i3];
    }
}
