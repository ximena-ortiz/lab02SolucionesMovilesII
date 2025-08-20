package com.google.android.gms.internal.p001authapi;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* renamed from: com.google.android.gms.internal.auth-api.zbb  reason: invalid package */
/* loaded from: classes.dex */
public class zbb extends Binder implements IInterface {
    public zbb(String str) {
        attachInterface(this, str);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 > 16777215) {
            if (super.onTransact(i3, parcel, parcel2, i4)) {
                return true;
            }
        } else {
            parcel.enforceInterface(getInterfaceDescriptor());
        }
        return zba(i3, parcel, parcel2, i4);
    }

    public boolean zba(int i3, Parcel parcel, Parcel parcel2, int i4) {
        throw null;
    }
}
