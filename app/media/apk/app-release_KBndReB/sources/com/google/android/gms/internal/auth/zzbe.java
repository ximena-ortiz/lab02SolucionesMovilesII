package com.google.android.gms.internal.auth;

import W.c;
import W.d;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
/* loaded from: classes.dex */
public final class zzbe extends AbstractC0450l {
    private final Bundle zze;

    public zzbe(Context context, Looper looper, C0447i c0447i, d dVar, InterfaceC0421h interfaceC0421h, r rVar) {
        super(context, looper, 16, c0447i, interfaceC0421h, rVar);
        Bundle bundle;
        if (dVar == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(dVar.f1765a);
        }
        this.zze = bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        if (queryLocalInterface instanceof zzbh) {
            return (zzbh) queryLocalInterface;
        }
        return new zzbh(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Bundle getGetServiceRequestExtraArgs() {
        return this.zze;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        C0447i clientSettings = getClientSettings();
        clientSettings.getClass();
        if (!TextUtils.isEmpty(null)) {
            if (clientSettings.f4114c.get(c.f1763a) == null) {
                if (!clientSettings.f4112a.isEmpty()) {
                    return true;
                }
                return false;
            }
            throw new ClassCastException();
        }
        return false;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
