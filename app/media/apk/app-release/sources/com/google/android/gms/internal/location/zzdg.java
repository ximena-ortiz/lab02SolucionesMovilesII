package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class zzdg implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int Y2 = AbstractC0708h.Y(parcel);
        int i3 = 1;
        zzdd zzddVar = null;
        IBinder iBinder = null;
        IBinder iBinder2 = null;
        PendingIntent pendingIntent = null;
        IBinder iBinder3 = null;
        String str = null;
        while (parcel.dataPosition() < Y2) {
            int readInt = parcel.readInt();
            switch ((char) readInt) {
                case 1:
                    i3 = AbstractC0708h.M(readInt, parcel);
                    break;
                case 2:
                    zzddVar = (zzdd) AbstractC0708h.k(parcel, readInt, zzdd.CREATOR);
                    break;
                case 3:
                    iBinder = AbstractC0708h.L(readInt, parcel);
                    break;
                case 4:
                    pendingIntent = (PendingIntent) AbstractC0708h.k(parcel, readInt, PendingIntent.CREATOR);
                    break;
                case 5:
                    iBinder2 = AbstractC0708h.L(readInt, parcel);
                    break;
                case 6:
                    iBinder3 = AbstractC0708h.L(readInt, parcel);
                    break;
                case 7:
                default:
                    AbstractC0708h.U(readInt, parcel);
                    break;
                case '\b':
                    str = AbstractC0708h.l(readInt, parcel);
                    break;
            }
        }
        AbstractC0708h.q(Y2, parcel);
        return new zzdf(i3, zzddVar, iBinder, iBinder2, pendingIntent, iBinder3, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new zzdf[i3];
    }
}
