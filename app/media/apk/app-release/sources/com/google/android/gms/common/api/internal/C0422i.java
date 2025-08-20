package com.google.android.gms.common.api.internal;

import W1.C0173z;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0444f;
import com.google.android.gms.common.internal.AbstractC0451m;
import com.google.android.gms.common.internal.C0448j;
import com.google.android.gms.common.internal.C0457t;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzd;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0537a;
import e0.C0540d;
import g0.C0566b;
import i.C0577c;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import l0.AbstractC0614a;
import n0.AbstractC0644a;
/* renamed from: com.google.android.gms.common.api.internal.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0422i implements Handler.Callback {

    /* renamed from: p  reason: collision with root package name */
    public static final Status f4020p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: q  reason: collision with root package name */
    public static final Status f4021q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: r  reason: collision with root package name */
    public static final Object f4022r = new Object();

    /* renamed from: s  reason: collision with root package name */
    public static C0422i f4023s;

    /* renamed from: a  reason: collision with root package name */
    public long f4024a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f4025b;

    /* renamed from: c  reason: collision with root package name */
    public com.google.android.gms.common.internal.v f4026c;
    public C0566b d;

    /* renamed from: e  reason: collision with root package name */
    public final Context f4027e;

    /* renamed from: f  reason: collision with root package name */
    public final C0540d f4028f;

    /* renamed from: g  reason: collision with root package name */
    public final C0173z f4029g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicInteger f4030h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicInteger f4031i;

    /* renamed from: j  reason: collision with root package name */
    public final ConcurrentHashMap f4032j;

    /* renamed from: k  reason: collision with root package name */
    public C f4033k;

    /* renamed from: l  reason: collision with root package name */
    public final C0577c f4034l;

    /* renamed from: m  reason: collision with root package name */
    public final C0577c f4035m;

    /* renamed from: n  reason: collision with root package name */
    public final zau f4036n;

    /* renamed from: o  reason: collision with root package name */
    public volatile boolean f4037o;

    public C0422i(Context context, Looper looper) {
        C0540d c0540d = C0540d.d;
        this.f4024a = 10000L;
        this.f4025b = false;
        boolean z3 = true;
        this.f4030h = new AtomicInteger(1);
        this.f4031i = new AtomicInteger(0);
        this.f4032j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f4033k = null;
        this.f4034l = new C0577c(0);
        this.f4035m = new C0577c(0);
        this.f4037o = true;
        this.f4027e = context;
        zau zauVar = new zau(looper, this);
        this.f4036n = zauVar;
        this.f4028f = c0540d;
        this.f4029g = new C0173z(15);
        PackageManager packageManager = context.getPackageManager();
        if (AbstractC0614a.f5400e == null) {
            AbstractC0614a.f5400e = Boolean.valueOf((Build.VERSION.SDK_INT < 26 || !packageManager.hasSystemFeature("android.hardware.type.automotive")) ? false : z3);
        }
        if (AbstractC0614a.f5400e.booleanValue()) {
            this.f4037o = false;
        }
        zauVar.sendMessage(zauVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f4022r) {
            try {
                C0422i c0422i = f4023s;
                if (c0422i != null) {
                    c0422i.f4031i.incrementAndGet();
                    zau zauVar = c0422i.f4036n;
                    zauVar.sendMessageAtFrontOfQueue(zauVar.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Status e(C0415b c0415b, C0537a c0537a) {
        String str = c0415b.f4001b.f3938c;
        String valueOf = String.valueOf(c0537a);
        return new Status(17, "API: " + str + " is not available on this device. Connection failed with: " + valueOf, c0537a.f4742c, c0537a);
    }

    public static C0422i h(Context context) {
        C0422i c0422i;
        synchronized (f4022r) {
            try {
                if (f4023s == null) {
                    Looper looper = AbstractC0451m.a().getLooper();
                    Context applicationContext = context.getApplicationContext();
                    Object obj = C0540d.f4749c;
                    f4023s = new C0422i(applicationContext, looper);
                }
                c0422i = f4023s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0422i;
    }

    public final void b(C c3) {
        synchronized (f4022r) {
            try {
                if (this.f4033k != c3) {
                    this.f4033k = c3;
                    this.f4034l.clear();
                }
                this.f4034l.addAll(c3.f3946e);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        if (this.f4025b) {
            return false;
        }
        com.google.android.gms.common.internal.u uVar = (com.google.android.gms.common.internal.u) C0457t.b().f4155a;
        if (uVar != null && !uVar.f4157b) {
            return false;
        }
        int i3 = ((SparseIntArray) this.f4029g.f2207b).get(203400000, -1);
        if (i3 != -1 && i3 != 0) {
            return false;
        }
        return true;
    }

    public final boolean d(C0537a c0537a, int i3) {
        PendingIntent pendingIntent;
        boolean z3;
        boolean booleanValue;
        boolean isInstantApp;
        PendingIntent pendingIntent2;
        Boolean bool;
        C0540d c0540d = this.f4028f;
        Context context = this.f4027e;
        c0540d.getClass();
        synchronized (AbstractC0644a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = AbstractC0644a.f5460a;
            pendingIntent = null;
            if (context2 != null && (bool = AbstractC0644a.f5461b) != null && context2 == applicationContext) {
                booleanValue = bool.booleanValue();
            }
            AbstractC0644a.f5461b = null;
            if (Build.VERSION.SDK_INT >= 26) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                isInstantApp = applicationContext.getPackageManager().isInstantApp();
                AbstractC0644a.f5461b = Boolean.valueOf(isInstantApp);
            } else {
                try {
                    context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                    AbstractC0644a.f5461b = Boolean.TRUE;
                } catch (ClassNotFoundException unused) {
                    AbstractC0644a.f5461b = Boolean.FALSE;
                }
            }
            AbstractC0644a.f5460a = applicationContext;
            booleanValue = AbstractC0644a.f5461b.booleanValue();
        }
        if (!booleanValue) {
            int i4 = c0537a.f4741b;
            if (i4 == 0 || (pendingIntent2 = c0537a.f4742c) == null) {
                Intent a3 = c0540d.a(context, i4, null);
                if (a3 != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a3, zzd.zza | 134217728);
                }
                pendingIntent2 = pendingIntent;
            }
            if (pendingIntent2 != null) {
                int i5 = c0537a.f4741b;
                int i6 = GoogleApiActivity.f3923b;
                Intent intent = new Intent(context, GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent2);
                intent.putExtra("failing_client_id", i3);
                intent.putExtra("notify_manager", true);
                c0540d.g(context, i5, PendingIntent.getActivity(context, 0, intent, zap.zaa | 134217728));
                return true;
            }
        }
        return false;
    }

    public final G f(com.google.android.gms.common.api.l lVar) {
        C0415b apiKey = lVar.getApiKey();
        ConcurrentHashMap concurrentHashMap = this.f4032j;
        G g3 = (G) concurrentHashMap.get(apiKey);
        if (g3 == null) {
            g3 = new G(this, lVar);
            concurrentHashMap.put(apiKey, g3);
        }
        if (g3.f3954b.requiresSignIn()) {
            this.f4035m.add(apiKey);
        }
        g3.n();
        return g3;
    }

    public final void g(TaskCompletionSource taskCompletionSource, int i3, com.google.android.gms.common.api.l lVar) {
        long j3;
        long j4;
        if (i3 != 0) {
            C0415b apiKey = lVar.getApiKey();
            L l3 = null;
            if (c()) {
                com.google.android.gms.common.internal.u uVar = (com.google.android.gms.common.internal.u) C0457t.b().f4155a;
                boolean z3 = true;
                if (uVar != null) {
                    if (uVar.f4157b) {
                        G g3 = (G) this.f4032j.get(apiKey);
                        if (g3 != null) {
                            com.google.android.gms.common.api.g gVar = g3.f3954b;
                            if (gVar instanceof AbstractC0444f) {
                                AbstractC0444f abstractC0444f = (AbstractC0444f) gVar;
                                if (abstractC0444f.hasConnectionInfo() && !abstractC0444f.isConnecting()) {
                                    C0448j a3 = L.a(g3, abstractC0444f, i3);
                                    if (a3 != null) {
                                        g3.f3963m++;
                                        z3 = a3.f4120c;
                                    }
                                }
                            }
                        }
                        z3 = uVar.f4158c;
                    }
                }
                if (z3) {
                    j3 = System.currentTimeMillis();
                } else {
                    j3 = 0;
                }
                if (z3) {
                    j4 = SystemClock.elapsedRealtime();
                } else {
                    j4 = 0;
                }
                l3 = new L(this, i3, apiKey, j3, j4);
            }
            if (l3 != null) {
                Task task = taskCompletionSource.getTask();
                zau zauVar = this.f4036n;
                zauVar.getClass();
                task.addOnCompleteListener(new E(zauVar, 0), l3);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0107  */
    /* JADX WARN: Type inference failed for: r3v42, types: [com.google.android.gms.common.api.l, g0.b] */
    /* JADX WARN: Type inference failed for: r3v56, types: [com.google.android.gms.common.api.l, g0.b] */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.google.android.gms.common.api.l, g0.b] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r20) {
        /*
            Method dump skipped, instructions count: 1164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.api.internal.C0422i.handleMessage(android.os.Message):boolean");
    }

    public final Task i(com.google.android.gms.common.api.l lVar, AbstractC0431s abstractC0431s, AbstractC0438z abstractC0438z, Runnable runnable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        g(taskCompletionSource, abstractC0431s.f4045b, lVar);
        Z z3 = new Z(new O(abstractC0431s, abstractC0438z, runnable), taskCompletionSource);
        zau zauVar = this.f4036n;
        zauVar.sendMessage(zauVar.obtainMessage(8, new N(z3, this.f4031i.get(), lVar)));
        return taskCompletionSource.getTask();
    }

    public final void j(C0537a c0537a, int i3) {
        if (!d(c0537a, i3)) {
            zau zauVar = this.f4036n;
            zauVar.sendMessage(zauVar.obtainMessage(5, i3, 0, c0537a));
        }
    }
}
