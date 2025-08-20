package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;
/* loaded from: classes.dex */
public final class Y extends b0 {

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0418e f3995b;

    public Y(int i3, AbstractC0418e abstractC0418e) {
        super(i3);
        com.google.android.gms.common.internal.F.i(abstractC0418e, "Null methods are not runnable.");
        this.f3995b = abstractC0418e;
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void a(Status status) {
        try {
            this.f3995b.setFailedResult(status);
        } catch (IllegalStateException e3) {
            Log.w("ApiCallRunner", "Exception reporting failure", e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void b(RuntimeException runtimeException) {
        try {
            this.f3995b.setFailedResult(new Status(10, W0.z.g(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e3) {
            Log.w("ApiCallRunner", "Exception reporting failure", e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void c(G g3) {
        try {
            this.f3995b.run(g3.f3954b);
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.b0
    public final void d(B b3, boolean z3) {
        Boolean valueOf = Boolean.valueOf(z3);
        AbstractC0418e abstractC0418e = this.f3995b;
        ((Map) b3.f3941a).put(abstractC0418e, valueOf);
        abstractC0418e.addStatusListener(new A(b3, abstractC0418e));
    }
}
