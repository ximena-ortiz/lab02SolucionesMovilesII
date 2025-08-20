package com.google.android.gms.internal.location;

import C1.E;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import android.os.Looper;
import android.os.WorkSource;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.AbstractC0437y;
import com.google.android.gms.common.api.internal.C0427n;
import com.google.android.gms.common.api.internal.C0429p;
import com.google.android.gms.common.api.internal.InterfaceC0433u;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.l;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0539c;
import java.util.concurrent.Executor;
import n0.AbstractC0644a;
import v0.AbstractC0813i;
import v0.C0808d;
import v0.C0812h;
import v0.InterfaceC0809e;
import v0.j;
import v0.u;
/* loaded from: classes.dex */
public final class zzbp extends l implements InterfaceC0809e {
    static final h zza;
    public static final i zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.common.api.h, java.lang.Object] */
    static {
        ?? obj = new Object();
        zza = obj;
        zzb = new i("LocationServices.API", new zzbm(), obj);
    }

    public zzbp(Activity activity) {
        super(activity, activity, zzb, e.f3935h, k.f4053c);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, W0.i] */
    private final Task zza(final LocationRequest locationRequest, C0429p c0429p) {
        final zzbo zzboVar = new zzbo(this, c0429p, new zzbn() { // from class: com.google.android.gms.internal.location.zzax
            @Override // com.google.android.gms.internal.location.zzbn
            public final void zza(zzda zzdaVar, C0427n c0427n, boolean z3, TaskCompletionSource taskCompletionSource) {
                zzdaVar.zzB(c0427n, z3, taskCompletionSource);
            }
        });
        InterfaceC0433u interfaceC0433u = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzay
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzu(zzbo.this, locationRequest, (TaskCompletionSource) obj2);
            }
        };
        ?? obj = new Object();
        obj.f1859b = interfaceC0433u;
        obj.f1860c = zzboVar;
        obj.d = c0429p;
        obj.f1858a = 2436;
        return doRegisterEventListener(obj.a());
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, W0.i] */
    private final Task zzb(final LocationRequest locationRequest, C0429p c0429p) {
        final zzbo zzboVar = new zzbo(this, c0429p, new zzbn() { // from class: com.google.android.gms.internal.location.zzbd
            @Override // com.google.android.gms.internal.location.zzbn
            public final void zza(zzda zzdaVar, C0427n c0427n, boolean z3, TaskCompletionSource taskCompletionSource) {
                zzdaVar.zzC(c0427n, z3, taskCompletionSource);
            }
        });
        InterfaceC0433u interfaceC0433u = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbf
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzv(zzbo.this, locationRequest, (TaskCompletionSource) obj2);
            }
        };
        ?? obj = new Object();
        obj.f1859b = interfaceC0433u;
        obj.f1860c = zzboVar;
        obj.d = c0429p;
        obj.f1858a = 2435;
        return doRegisterEventListener(obj.a());
    }

    public final Task<Void> flushLocations() {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzav
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzda) obj).zzr((TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2422;
        return doWrite(a3.a());
    }

    public final Task<Location> getCurrentLocation(int i3, CancellationToken cancellationToken) {
        u.b(i3);
        C0808d c0808d = new C0808d(60000L, 0, i3, Long.MAX_VALUE, false, 0, null, new WorkSource(null), null);
        if (cancellationToken != null) {
            F.a("cancellationToken may not be already canceled", !cancellationToken.isCancellationRequested());
        }
        E a3 = AbstractC0437y.a();
        a3.f247c = new zzbh(c0808d, cancellationToken);
        a3.f246b = 2415;
        Task<Location> doRead = doRead(a3.a());
        if (cancellationToken != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationToken);
            doRead.continueWith(new zzbi(taskCompletionSource));
            return taskCompletionSource.getTask();
        }
        return doRead;
    }

    public final Task<Location> getLastLocation() {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbe
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                ((zzda) obj).zzt(new C0812h(Long.MAX_VALUE, 0, false, null, null), (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2414;
        return doRead(a3.a());
    }

    public final Task<LocationAvailability> getLocationAvailability() {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzba
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((TaskCompletionSource) obj2).setResult(((zzda) obj).zzp());
            }
        };
        a3.f246b = 2416;
        return doRead(a3.a());
    }

    public final Task<Void> removeLocationUpdates(final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbg
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzD(pendingIntent, (TaskCompletionSource) obj2, null);
            }
        };
        a3.f246b = 2418;
        return doWrite(a3.a());
    }

    public final Task<Void> requestLocationUpdates(final LocationRequest locationRequest, final PendingIntent pendingIntent) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzaz
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzw(pendingIntent, locationRequest, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2417;
        return doWrite(a3.a());
    }

    public final Task<Void> setMockLocation(final Location location) {
        boolean z3;
        if (location != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.c(z3);
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzaw
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzz(location, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2421;
        return doWrite(a3.a());
    }

    public final Task<Void> setMockMode(final boolean z3) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbb
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzA(z3, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2420;
        return doWrite(a3.a());
    }

    public zzbp(Context context) {
        super(context, null, zzb, e.f3935h, k.f4053c);
    }

    public final Task<Location> getLastLocation(final C0812h c0812h) {
        E a3 = AbstractC0437y.a();
        a3.f247c = new InterfaceC0433u() { // from class: com.google.android.gms.internal.location.zzbj
            @Override // com.google.android.gms.common.api.internal.InterfaceC0433u
            public final void accept(Object obj, Object obj2) {
                i iVar = zzbp.zzb;
                ((zzda) obj).zzt(C0812h.this, (TaskCompletionSource) obj2);
            }
        };
        a3.f246b = 2414;
        a3.d = new C0539c[]{u.f5904c};
        return doRead(a3.a());
    }

    @Override // v0.InterfaceC0809e
    public final Task<Void> removeLocationUpdates(AbstractC0813i abstractC0813i) {
        return doUnregisterEventListener(AbstractC0644a.n(abstractC0813i, AbstractC0813i.class.getSimpleName()), 2418).continueWith(zzbk.zza, new Continuation() { // from class: com.google.android.gms.internal.location.zzbc
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                i iVar = zzbp.zzb;
                return null;
            }
        });
    }

    @Override // v0.InterfaceC0809e
    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, AbstractC0813i abstractC0813i, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            F.i(looper, "invalid null looper");
        }
        return zza(locationRequest, AbstractC0644a.l(looper, abstractC0813i, AbstractC0813i.class.getSimpleName()));
    }

    public final Task<Void> removeLocationUpdates(j jVar) {
        return doUnregisterEventListener(AbstractC0644a.n(jVar, j.class.getSimpleName()), 2418).continueWith(zzbk.zza, new Continuation() { // from class: com.google.android.gms.internal.location.zzbl
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                i iVar = zzbp.zzb;
                return null;
            }
        });
    }

    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, j jVar, Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
            F.i(looper, "invalid null looper");
        }
        return zzb(locationRequest, AbstractC0644a.l(looper, jVar, j.class.getSimpleName()));
    }

    public final Task<Location> getCurrentLocation(C0808d c0808d, CancellationToken cancellationToken) {
        if (cancellationToken != null) {
            F.a("cancellationToken may not be already canceled", !cancellationToken.isCancellationRequested());
        }
        E a3 = AbstractC0437y.a();
        a3.f247c = new zzbh(c0808d, cancellationToken);
        a3.f246b = 2415;
        Task<Location> doRead = doRead(a3.a());
        if (cancellationToken != null) {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationToken);
            doRead.continueWith(new zzbi(taskCompletionSource));
            return taskCompletionSource.getTask();
        }
        return doRead;
    }

    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, AbstractC0813i abstractC0813i) {
        return zza(locationRequest, AbstractC0644a.m(abstractC0813i, AbstractC0813i.class.getSimpleName(), executor));
    }

    public final Task<Void> requestLocationUpdates(LocationRequest locationRequest, Executor executor, j jVar) {
        return zzb(locationRequest, AbstractC0644a.m(jVar, j.class.getSimpleName(), executor));
    }
}
