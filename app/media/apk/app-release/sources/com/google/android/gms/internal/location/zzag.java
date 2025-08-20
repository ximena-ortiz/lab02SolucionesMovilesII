package com.google.android.gms.internal.location;

import C1.E;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.BinderC0434v;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import v0.C0807c;
import v0.p;
import v0.s;
import v0.u;
/* loaded from: classes.dex */
public final class zzag extends l {
    static final h zza;
    public static final i zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zza = obj;
        zzb = new i("ActivityRecognition.API", new zzad(), obj);
    }

    public zzag(Activity activity) {
        super(activity, activity, zzb, e.f3935h, k.f4053c);
    }

    public final Task<Void> removeActivityTransitionUpdates(final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzx
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                ((zzo) ((zzf) obj).getService()).zzl(pendingIntent2, new BinderC0434v(new zzaf((TaskCompletionSource) obj2)));
            }
        };
        a3.f246b = 2406;
        return doWrite(a3.a());
    }

    public final Task<Void> removeActivityUpdates(final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzy
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                ((zzf) obj).zzp(pendingIntent2);
                ((TaskCompletionSource) obj2).setResult(null);
            }
        };
        a3.f246b = 2402;
        return doWrite(a3.a());
    }

    public final Task<Void> removeSleepSegmentUpdates(final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzab
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((TaskCompletionSource) obj2);
                F.i(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzp(pendingIntent2, new BinderC0434v(zzafVar));
            }
        };
        a3.f246b = 2411;
        return doWrite(a3.a());
    }

    public final Task<Void> requestActivityTransitionUpdates(final C0807c c0807c, final PendingIntent pendingIntent) {
        c0807c.d = getContextAttributionTag();
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzaa
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                C0807c c0807c2 = C0807c.this;
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((TaskCompletionSource) obj2);
                F.i(c0807c2, "activityTransitionRequest must be specified.");
                F.i(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzq(c0807c2, pendingIntent2, new BinderC0434v(zzafVar));
            }
        };
        a3.f246b = 2405;
        return doWrite(a3.a());
    }

    public final Task<Void> requestActivityUpdates(long j3, final PendingIntent pendingIntent) {
        boolean z3;
        boolean z4 = false;
        if (j3 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.a("intervalMillis can't be negative.", z3);
        if (j3 != Long.MIN_VALUE) {
            z4 = true;
        }
        F.j("Must set intervalMillis.", z4);
        final s sVar = new s(j3, true, null, null, null, false, null, 0L, null);
        sVar.f5901k = getContextAttributionTag();
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzz
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                s sVar2 = s.this;
                PendingIntent pendingIntent2 = pendingIntent;
                i iVar = zzag.zzb;
                zzaf zzafVar = new zzaf((TaskCompletionSource) obj2);
                F.i(sVar2, "ActivityRecognitionRequest can't be null.");
                F.i(pendingIntent2, "PendingIntent must be specified.");
                ((zzo) ((zzf) obj).getService()).zzs(sVar2, pendingIntent2, new BinderC0434v(zzafVar));
            }
        };
        a3.f246b = 2401;
        return doWrite(a3.a());
    }

    public final Task<Void> requestSleepSegmentUpdates(final PendingIntent pendingIntent, final p pVar) {
        F.i(pendingIntent, "PendingIntent must be specified.");
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzac
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                zzag zzagVar = zzag.this;
                ((zzo) ((zzf) obj).getService()).zzt(pendingIntent, pVar, new zzae(zzagVar, (TaskCompletionSource) obj2));
            }
        };
        a3.d = new C0539c[]{u.f5902a};
        a3.f246b = 2410;
        return doRead(a3.a());
    }

    public zzag(Context context) {
        super(context, null, zzb, e.f3935h, k.f4053c);
    }
}
