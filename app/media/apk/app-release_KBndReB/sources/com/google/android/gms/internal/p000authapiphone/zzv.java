package com.google.android.gms.internal.p000authapiphone;

import C1.E;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzv  reason: invalid package */
/* loaded from: classes.dex */
public final class zzv extends l {
    private static final h zza;
    private static final a zzb;
    private static final i zzc;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zza = obj;
        zzt zztVar = new zzt();
        zzb = zztVar;
        zzc = new i("SmsCodeBrowser.API", zztVar, obj);
    }

    public zzv(Activity activity) {
        super(activity, activity, zzc, e.f3935h, k.f4053c);
    }

    public final Task<Void> startSmsCodeRetriever() {
        E a3 = AbstractC0437y.a();
        a3.d = new C0539c[]{zzac.zzb};
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.auth-api-phone.zzs
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzh) ((zzw) obj).getService()).zzf(new zzu(zzv.this, (TaskCompletionSource) obj2));
            }
        };
        a3.f246b = 1566;
        return doWrite(a3.a());
    }

    public zzv(Context context) {
        super(context, null, zzc, e.f3935h, k.f4053c);
    }
}
