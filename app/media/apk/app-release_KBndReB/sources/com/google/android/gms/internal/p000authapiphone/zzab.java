package com.google.android.gms.internal.p000authapiphone;

import C1.E;
import a0.AbstractC0222a;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzab  reason: invalid package */
/* loaded from: classes.dex */
public final class zzab extends AbstractC0222a {
    public zzab(Activity activity) {
        super(activity);
    }

    public final Task<Void> startSmsRetriever() {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzx
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzg(new zzz(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        a3.d = new C0539c[]{zzac.zzc};
        a3.f246b = 1567;
        return doWrite(a3.a());
    }

    public final Task<Void> startSmsUserConsent(final String str) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzy
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzh(str, new zzaa(zzab.this, (TaskCompletionSource) obj2));
            }
        };
        a3.d = new C0539c[]{zzac.zzd};
        a3.f246b = 1568;
        return doWrite(a3.a());
    }

    public zzab(Context context) {
        super(context);
    }
}
