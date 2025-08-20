package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zaa;
import com.google.android.gms.internal.base.zab;
import com.google.android.gms.internal.base.zac;
/* renamed from: com.google.android.gms.common.api.internal.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC0423j extends zab implements InterfaceC0424k {
    public AbstractBinderC0423j() {
        super("com.google.android.gms.common.api.internal.IStatusCallback");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.gms.common.api.internal.k, com.google.android.gms.internal.base.zaa] */
    public static InterfaceC0424k asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.api.internal.IStatusCallback");
        if (queryLocalInterface instanceof InterfaceC0424k) {
            return (InterfaceC0424k) queryLocalInterface;
        }
        return new zaa(iBinder, "com.google.android.gms.common.api.internal.IStatusCallback");
    }

    @Override // com.google.android.gms.internal.base.zab
    public final boolean zaa(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 == 1) {
            zac.zab(parcel);
            onResult((Status) zac.zaa(parcel, Status.CREATOR));
            return true;
        }
        return false;
    }
}
