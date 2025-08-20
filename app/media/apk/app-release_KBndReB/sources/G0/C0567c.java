package g0;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.common.internal.w;
import com.google.android.gms.internal.base.zaa;
import com.google.android.gms.internal.base.zaf;
import e0.C0539c;
/* renamed from: g0.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0567c extends AbstractC0450l {

    /* renamed from: a  reason: collision with root package name */
    public final w f4799a;

    public C0567c(Context context, Looper looper, C0447i c0447i, w wVar, InterfaceC0421h interfaceC0421h, r rVar) {
        super(context, looper, 270, c0447i, interfaceC0421h, rVar);
        this.f4799a = wVar;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof C0565a) {
            return (C0565a) queryLocalInterface;
        }
        return new zaa(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final C0539c[] getApiFeatures() {
        return zaf.zab;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Bundle getGetServiceRequestExtraArgs() {
        this.f4799a.getClass();
        return new Bundle();
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean getUseDynamicLookup() {
        return true;
    }
}
