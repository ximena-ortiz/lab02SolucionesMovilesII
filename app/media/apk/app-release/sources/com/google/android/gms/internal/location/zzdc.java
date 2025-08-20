package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzdc implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        int i3 = 0;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        String str = null;
        String str2 = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i3 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 2:
                    iBinder = AbstractC0708h.L(readInt, parcel);
                    break;
                case 3:
                    iBinder2 = AbstractC0708h.L(readInt, parcel);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) AbstractC0708h.k(parcel, readInt, PendingIntent.CREATOR);
                    break;
                case 5:
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
                case 6:
                    str2 = AbstractC0708h.l(readInt, parcel);
                    break;
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzdb(i3, iBinder, iBinder2, pendingIntent, str, str2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzdb[i3];
    }
}
