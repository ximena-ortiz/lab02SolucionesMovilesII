package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import e0.C0537a;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class z implements Parcelable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4060a;

    public /* synthetic */ z(int i3) {
        this.f4060a = i3;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4060a) {
            case 0:
                int Y2 = AbstractC0708h.Y(parcel);
                String str = null;
                int i3 = 0;
                while (parcel.dataPosition() < Y2) {
                    int readInt = parcel.readInt();
                    char c3 = (char) readInt;
                    if (c3 != 1) {
                        if (c3 != 2) {
                            AbstractC0708h.U(readInt, parcel);
                        } else {
                            str = AbstractC0708h.l(readInt, parcel);
                        }
                    } else {
                        i3 = AbstractC0708h.M(readInt, parcel);
                    }
                }
                AbstractC0708h.q(Y2, parcel);
                return new Scope(i3, str);
            default:
                int Y3 = AbstractC0708h.Y(parcel);
                String str2 = null;
                C0537a c0537a = null;
                int i4 = 0;
                PendingIntent pendingIntent = null;
                while (parcel.dataPosition() < Y3) {
                    int readInt2 = parcel.readInt();
                    char c4 = (char) readInt2;
                    if (c4 != 1) {
                        if (c4 != 2) {
                            if (c4 != 3) {
                                if (c4 != 4) {
                                    AbstractC0708h.U(readInt2, parcel);
                                } else {
                                    c0537a = (C0537a) AbstractC0708h.k(parcel, readInt2, C0537a.CREATOR);
                                }
                            } else {
                                pendingIntent = (PendingIntent) AbstractC0708h.k(parcel, readInt2, PendingIntent.CREATOR);
                            }
                        } else {
                            str2 = AbstractC0708h.l(readInt2, parcel);
                        }
                    } else {
                        i4 = AbstractC0708h.M(readInt2, parcel);
                    }
                }
                AbstractC0708h.q(Y3, parcel);
                return new Status(i4, str2, pendingIntent, c0537a);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        switch (this.f4060a) {
            case 0:
                return new Scope[i3];
            default:
                return new Status[i3];
        }
    }
}
