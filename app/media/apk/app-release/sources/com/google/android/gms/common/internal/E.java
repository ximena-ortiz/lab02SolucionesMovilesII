package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
/* loaded from: classes.dex */
public final class E implements InterfaceC0455q {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f4073a;

    public E(IBinder iBinder) {
        this.f4073a = iBinder;
    }

    public final void a(H h3, C0449k c0449k) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            obtain.writeStrongBinder(h3.asBinder());
            obtain.writeInt(1);
            Y.b.a(c0449k, obtain, 0);
            this.f4073a.transact(46, obtain, obtain2, 0);
            obtain2.readException();
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f4073a;
    }
}
