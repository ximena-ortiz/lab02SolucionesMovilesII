package com.google.android.gms.internal.p001authapi;

import B.d;
import W.a;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
/* renamed from: com.google.android.gms.internal.auth-api.zbo  reason: invalid package */
/* loaded from: classes.dex */
public final class zbo extends AbstractC0450l {
    private final a zba;

    public zbo(Context context, Looper looper, C0447i c0447i, a aVar, m mVar, n nVar) {
        super(context, looper, 68, c0447i, mVar, nVar);
        aVar = aVar == null ? a.f1758c : aVar;
        d dVar = new d(28, false);
        dVar.f59b = Boolean.FALSE;
        a aVar2 = a.f1758c;
        aVar.getClass();
        dVar.f59b = Boolean.valueOf(aVar.f1759a);
        dVar.f60c = aVar.f1760b;
        dVar.f60c = zbbj.zba();
        this.zba = new a(dVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof zbt) {
            return (zbt) queryLocalInterface;
        }
        return new zbt(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Bundle getGetServiceRequestExtraArgs() {
        a aVar = this.zba;
        aVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", aVar.f1759a);
        bundle.putString("log_session_id", aVar.f1760b);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }

    public final a zba() {
        return this.zba;
    }
}
