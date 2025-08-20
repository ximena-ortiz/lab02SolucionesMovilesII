package com.google.android.gms.internal.p001authapi;

import Z.f;
import Z.i;
import Z.j;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0424k;
/* renamed from: com.google.android.gms.internal.auth-api.zbam  reason: invalid package */
/* loaded from: classes.dex */
public final class zbam extends zba implements IInterface {
    public zbam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void zbc(zbac zbacVar, f fVar) {
        Parcel zba = zba();
        zbc.zbd(zba, zbacVar);
        zbc.zbc(zba, fVar);
        zbb(1, zba);
    }

    public final void zbd(zbaf zbafVar, i iVar, String str) {
        Parcel zba = zba();
        zbc.zbd(zba, zbafVar);
        zbc.zbc(zba, iVar);
        zba.writeString(str);
        zbb(4, zba);
    }

    public final void zbe(zbah zbahVar, j jVar) {
        Parcel zba = zba();
        zbc.zbd(zba, zbahVar);
        zbc.zbc(zba, jVar);
        zbb(3, zba);
    }

    public final void zbf(InterfaceC0424k interfaceC0424k, String str) {
        Parcel zba = zba();
        zbc.zbd(zba, interfaceC0424k);
        zba.writeString(str);
        zbb(2, zba);
    }
}
