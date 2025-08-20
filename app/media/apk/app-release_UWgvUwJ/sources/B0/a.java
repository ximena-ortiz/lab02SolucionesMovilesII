package B0;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.internal.base.zaa;
/* loaded from: classes.dex */
public final class a extends AbstractC0450l implements com.google.android.gms.common.api.g {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f61a;

    /* renamed from: b  reason: collision with root package name */
    public final C0447i f62b;

    /* renamed from: c  reason: collision with root package name */
    public final Bundle f63c;
    public final Integer d;

    public a(Context context, Looper looper, C0447i c0447i, Bundle bundle, m mVar, n nVar) {
        super(context, looper, 44, c0447i, mVar, nVar);
        this.f61a = true;
        this.f62b = c0447i;
        this.f63c = bundle;
        this.d = c0447i.f4117g;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof d) {
            return (d) queryLocalInterface;
        }
        return new zaa(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Bundle getGetServiceRequestExtraArgs() {
        C0447i c0447i = this.f62b;
        boolean equals = getContext().getPackageName().equals(c0447i.d);
        Bundle bundle = this.f63c;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", c0447i.d);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final boolean requiresSignIn() {
        return this.f61a;
    }
}
