package com.google.android.gms.internal.auth;

import C1.E;
import W.c;
import W.d;
import android.app.Activity;
import android.content.Context;
import b0.C0342a;
import b0.C0343b;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
/* loaded from: classes.dex */
public final class zzbo extends l {
    public zzbo(Activity activity, d dVar) {
        super(activity, activity, c.f1763a, dVar == null ? d.f1764b : dVar, k.f4053c);
    }

    public final Task<String> getSpatulaHeader() {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth.zzbk
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzbh) ((zzbe) obj).getService()).zzd(new zzbn(zzbo.this, (TaskCompletionSource) obj2));
            }
        };
        a3.f246b = 1520;
        return doRead(a3.a());
    }

    public final Task<C0343b> performProxyRequest(final C0342a c0342a) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth.zzbl
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zzbo zzboVar = zzbo.this;
                C0342a c0342a2 = c0342a;
                ((zzbh) ((zzbe) obj).getService()).zze(new zzbm(zzboVar, (TaskCompletionSource) obj2), c0342a2);
            }
        };
        a3.f246b = 1518;
        return doWrite(a3.a());
    }

    public zzbo(Context context, d dVar) {
        super(context, null, c.f1763a, dVar == null ? d.f1764b : dVar, k.f4053c);
    }
}
