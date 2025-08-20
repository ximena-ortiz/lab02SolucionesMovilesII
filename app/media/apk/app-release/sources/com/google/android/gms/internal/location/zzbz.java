package com.google.android.gms.internal.location;

import C1.E;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import v0.C0811g;
/* loaded from: classes.dex */
public final class zzbz extends l {
    public static final /* synthetic */ int zza = 0;

    public zzbz(Activity activity) {
        super(activity, activity, zzbp.zzb, e.f3935h, k.f4053c);
    }

    public final Task<Void> addGeofences(C0811g c0811g, final PendingIntent pendingIntent) {
        String contextAttributionTag = getContextAttributionTag();
        final C0811g c0811g2 = new C0811g(c0811g.f5868a, c0811g.f5869b, c0811g.f5870c, contextAttributionTag);
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbw
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzda) obj).zzq(C0811g.this, pendingIntent, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2424;
        return doWrite(a3.a());
    }

    public final Task<Void> removeGeofences(final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzby
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzda) obj).zzx(pendingIntent, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2425;
        return doWrite(a3.a());
    }

    public zzbz(Context context) {
        super(context, null, zzbp.zzb, e.f3935h, k.f4053c);
    }

    public final Task<Void> removeGeofences(final List<String> list) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbx
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzda) obj).zzy(list, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2425;
        return doWrite(a3.a());
    }
}
