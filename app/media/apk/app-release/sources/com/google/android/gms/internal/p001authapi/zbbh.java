package com.google.android.gms.internal.p001authapi;

import Z.s;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import e0.C0539c;
/* renamed from: com.google.android.gms.internal.auth-api.zbbh  reason: invalid package */
/* loaded from: classes.dex */
public final class zbbh extends AbstractC0450l {
    private final Bundle zba;

    public zbbh(Context context, Looper looper, s sVar, C0447i c0447i, InterfaceC0421h interfaceC0421h, r rVar) {
        super(context, looper, 212, c0447i, interfaceC0421h, rVar);
        this.zba = new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        if (queryLocalInterface instanceof zbam) {
            return (zbam) queryLocalInterface;
        }
        return new zbam(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final C0539c[] getApiFeatures() {
        return zbbi.zbi;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zba;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 17895000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean getUseDynamicLookup() {
        return true;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
