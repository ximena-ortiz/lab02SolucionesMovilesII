package com.google.android.gms.internal.location;

import C1.E;
import android.app.Activity;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import v0.m;
/* loaded from: classes.dex */
public final class zzce extends l {
    public static final /* synthetic */ int zza = 0;

    public zzce(Activity activity) {
        super(activity, activity, zzbp.zzb, e.f3935h, k.f4053c);
    }

    public final Task<m> checkLocationSettings(final v0.l lVar) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzcd
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                boolean z3;
                v0.l lVar2 = v0.l.this;
                zzda zzdaVar = (zzda) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (lVar2 != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                F.a("locationSettingsRequest can't be null", z3);
                ((zzo) zzdaVar.getService()).zzh(lVar2, new zzcq(taskCompletionSource), null);
            }
        };
        a3.f246b = 2426;
        return doRead(a3.a());
    }

    public zzce(Context context) {
        super(context, null, zzbp.zzb, e.f3935h, k.f4053c);
    }
}
