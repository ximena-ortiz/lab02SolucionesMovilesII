package com.google.android.gms.internal.p000authapiphone;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import e0.C0539c;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzw  reason: invalid package */
/* loaded from: classes.dex */
public final class zzw extends AbstractC0450l {
    public zzw(Context context, Looper looper, C0447i c0447i, InterfaceC0421h interfaceC0421h, r rVar) {
        super(context, looper, 126, c0447i, interfaceC0421h, rVar);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        if (queryLocalInterface instanceof zzh) {
            return (zzh) queryLocalInterface;
        }
        return new zzh(iBinder);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final C0539c[] getApiFeatures() {
        return zzac.zze;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean usesClientTelemetry() {
        return true;
    }
}
