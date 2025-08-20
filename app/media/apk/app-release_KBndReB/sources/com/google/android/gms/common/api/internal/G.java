package com.google.android.gms.common.api.internal;

import W1.C0173z;
import a2.RunnableC0260e;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.common.internal.C0457t;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.tasks.TaskCompletionSource;
import e0.C0537a;
import e0.C0539c;
import e0.C0540d;
import g0.C0567c;
import i.C0576b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class G implements com.google.android.gms.common.api.m, com.google.android.gms.common.api.n {

    /* renamed from: b  reason: collision with root package name */
    public final com.google.android.gms.common.api.g f3954b;

    /* renamed from: c  reason: collision with root package name */
    public final C0415b f3955c;
    public final B d;

    /* renamed from: h  reason: collision with root package name */
    public final int f3958h;

    /* renamed from: i  reason: collision with root package name */
    public final T f3959i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3960j;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ C0422i f3964n;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedList f3953a = new LinkedList();

    /* renamed from: e  reason: collision with root package name */
    public final HashSet f3956e = new HashSet();

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f3957f = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f3961k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    public C0537a f3962l = null;

    /* renamed from: m  reason: collision with root package name */
    public int f3963m = 0;

    public G(C0422i c0422i, com.google.android.gms.common.api.l lVar) {
        this.f3964n = c0422i;
        com.google.android.gms.common.api.g zab = lVar.zab(c0422i.f4036n.getLooper(), this);
        this.f3954b = zab;
        this.f3955c = lVar.getApiKey();
        this.d = new B();
        this.f3958h = lVar.zaa();
        if (zab.requiresSignIn()) {
            this.f3959i = lVar.zac(c0422i.f4027e, c0422i.f4036n);
            return;
        }
        this.f3959i = null;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0421h
    public final void a(int i3) {
        Looper myLooper = Looper.myLooper();
        C0422i c0422i = this.f3964n;
        if (myLooper == c0422i.f4036n.getLooper()) {
            i(i3);
        } else {
            c0422i.f4036n.post(new RunnableC0260e(this, i3, 2));
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0421h
    public final void b() {
        Looper myLooper = Looper.myLooper();
        C0422i c0422i = this.f3964n;
        if (myLooper == c0422i.f4036n.getLooper()) {
            h();
        } else {
            c0422i.f4036n.post(new a2.K(this, 17));
        }
    }

    @Override // com.google.android.gms.common.api.internal.r
    public final void c(C0537a c0537a) {
        p(c0537a, null);
    }

    public final void d(C0537a c0537a) {
        HashSet hashSet = this.f3956e;
        Iterator it = hashSet.iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (com.google.android.gms.common.internal.F.k(c0537a, C0537a.f4739e)) {
                    this.f3954b.getEndpointPackageName();
                }
                throw null;
            }
            throw new ClassCastException();
        }
        hashSet.clear();
    }

    public final void e(Status status) {
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        f(status, null, false);
    }

    public final void f(Status status, RuntimeException runtimeException, boolean z3) {
        boolean z4;
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        boolean z5 = true;
        if (status != null) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (runtimeException != null) {
            z5 = false;
        }
        if (z4 != z5) {
            Iterator it = this.f3953a.iterator();
            while (it.hasNext()) {
                b0 b0Var = (b0) it.next();
                if (!z3 || b0Var.f4003a == 2) {
                    if (status != null) {
                        b0Var.a(status);
                    } else {
                        b0Var.b(runtimeException);
                    }
                    it.remove();
                }
            }
            return;
        }
        throw new IllegalArgumentException("Status XOR exception should be null");
    }

    public final void g() {
        LinkedList linkedList = this.f3953a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            b0 b0Var = (b0) arrayList.get(i3);
            if (this.f3954b.isConnected()) {
                if (k(b0Var)) {
                    linkedList.remove(b0Var);
                }
            } else {
                return;
            }
        }
    }

    public final void h() {
        com.google.android.gms.common.api.g gVar = this.f3954b;
        C0422i c0422i = this.f3964n;
        com.google.android.gms.common.internal.F.d(c0422i.f4036n);
        this.f3962l = null;
        d(C0537a.f4739e);
        if (this.f3960j) {
            zau zauVar = c0422i.f4036n;
            C0415b c0415b = this.f3955c;
            zauVar.removeMessages(11, c0415b);
            c0422i.f4036n.removeMessages(9, c0415b);
            this.f3960j = false;
        }
        Iterator it = this.f3957f.values().iterator();
        while (it.hasNext()) {
            O o3 = (O) it.next();
            o3.f3978a.getClass();
            try {
                AbstractC0431s abstractC0431s = o3.f3978a;
                ((InterfaceC0433u) ((Q) abstractC0431s).f3982c.f1859b).accept(gVar, new TaskCompletionSource());
            } catch (DeadObjectException unused) {
                a(3);
                gVar.disconnect("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        g();
        j();
    }

    public final void i(int i3) {
        C0422i c0422i = this.f3964n;
        com.google.android.gms.common.internal.F.d(c0422i.f4036n);
        this.f3962l = null;
        this.f3960j = true;
        String lastDisconnectMessage = this.f3954b.getLastDisconnectMessage();
        B b3 = this.d;
        b3.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i3 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i3 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(lastDisconnectMessage);
        }
        b3.a(new Status(20, sb.toString(), null, null), true);
        zau zauVar = c0422i.f4036n;
        C0415b c0415b = this.f3955c;
        zauVar.sendMessageDelayed(Message.obtain(zauVar, 9, c0415b), 5000L);
        zau zauVar2 = c0422i.f4036n;
        zauVar2.sendMessageDelayed(Message.obtain(zauVar2, 11, c0415b), 120000L);
        ((SparseIntArray) c0422i.f4029g.f2207b).clear();
        for (O o3 : this.f3957f.values()) {
            o3.f3980c.run();
        }
    }

    public final void j() {
        C0422i c0422i = this.f3964n;
        zau zauVar = c0422i.f4036n;
        C0415b c0415b = this.f3955c;
        zauVar.removeMessages(12, c0415b);
        zau zauVar2 = c0422i.f4036n;
        zauVar2.sendMessageDelayed(zauVar2.obtainMessage(12, c0415b), c0422i.f4024a);
    }

    public final boolean k(b0 b0Var) {
        if (!(b0Var instanceof K)) {
            com.google.android.gms.common.api.g gVar = this.f3954b;
            b0Var.d(this.d, gVar.requiresSignIn());
            try {
                b0Var.c(this);
            } catch (DeadObjectException unused) {
                a(1);
                gVar.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        K k3 = (K) b0Var;
        C0539c[] g3 = k3.g(this);
        C0539c c0539c = null;
        if (g3 != null && g3.length != 0) {
            C0539c[] availableFeatures = this.f3954b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new C0539c[0];
            }
            C0576b c0576b = new C0576b(availableFeatures.length);
            for (C0539c c0539c2 : availableFeatures) {
                c0576b.put(c0539c2.f4746a, Long.valueOf(c0539c2.h()));
            }
            for (C0539c c0539c3 : g3) {
                Long l3 = (Long) c0576b.getOrDefault(c0539c3.f4746a, null);
                if (l3 == null || l3.longValue() < c0539c3.h()) {
                    c0539c = c0539c3;
                    break;
                }
            }
        }
        if (c0539c == null) {
            com.google.android.gms.common.api.g gVar2 = this.f3954b;
            b0Var.d(this.d, gVar2.requiresSignIn());
            try {
                b0Var.c(this);
            } catch (DeadObjectException unused2) {
                a(1);
                gVar2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        Log.w("GoogleApiManager", this.f3954b.getClass().getName() + " could not execute call because it requires feature (" + c0539c.f4746a + ", " + c0539c.h() + ").");
        if (this.f3964n.f4037o && k3.f(this)) {
            H h3 = new H(this.f3955c, c0539c);
            int indexOf = this.f3961k.indexOf(h3);
            if (indexOf >= 0) {
                H h4 = (H) this.f3961k.get(indexOf);
                this.f3964n.f4036n.removeMessages(15, h4);
                zau zauVar = this.f3964n.f4036n;
                Message obtain = Message.obtain(zauVar, 15, h4);
                this.f3964n.getClass();
                zauVar.sendMessageDelayed(obtain, 5000L);
                return false;
            }
            this.f3961k.add(h3);
            zau zauVar2 = this.f3964n.f4036n;
            Message obtain2 = Message.obtain(zauVar2, 15, h3);
            this.f3964n.getClass();
            zauVar2.sendMessageDelayed(obtain2, 5000L);
            zau zauVar3 = this.f3964n.f4036n;
            Message obtain3 = Message.obtain(zauVar3, 16, h3);
            this.f3964n.getClass();
            zauVar3.sendMessageDelayed(obtain3, 120000L);
            C0537a c0537a = new C0537a(2, null);
            if (!l(c0537a)) {
                this.f3964n.d(c0537a, this.f3958h);
                return false;
            }
            return false;
        }
        k3.b(new com.google.android.gms.common.api.w(c0539c));
        return true;
    }

    public final boolean l(C0537a c0537a) {
        synchronized (C0422i.f4022r) {
            try {
                C0422i c0422i = this.f3964n;
                if (c0422i.f4033k != null && c0422i.f4034l.contains(this.f3955c)) {
                    C c3 = this.f3964n.f4033k;
                    int i3 = this.f3958h;
                    c3.getClass();
                    c0 c0Var = new c0(c0537a, i3);
                    AtomicReference atomicReference = c3.f3944b;
                    while (true) {
                        if (atomicReference.compareAndSet(null, c0Var)) {
                            c3.f3945c.post(new d0(0, c3, c0Var));
                            break;
                        } else if (atomicReference.get() != null && atomicReference.get() != null) {
                            break;
                        }
                    }
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean m(boolean z3) {
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        com.google.android.gms.common.api.g gVar = this.f3954b;
        if (gVar.isConnected() && this.f3957f.size() == 0) {
            B b3 = this.d;
            if (((Map) b3.f3941a).isEmpty() && ((Map) b3.f3942b).isEmpty()) {
                gVar.disconnect("Timing out service connection.");
                return true;
            } else if (z3) {
                j();
            }
        }
        return false;
    }

    public final void n() {
        C0422i c0422i = this.f3964n;
        com.google.android.gms.common.internal.F.d(c0422i.f4036n);
        com.google.android.gms.common.api.g gVar = this.f3954b;
        if (!gVar.isConnected() && !gVar.isConnecting()) {
            try {
                C0173z c0173z = c0422i.f4029g;
                Context context = c0422i.f4027e;
                c0173z.getClass();
                com.google.android.gms.common.internal.F.h(context);
                int i3 = 0;
                if (gVar.requiresGooglePlayServices()) {
                    int minApkVersion = gVar.getMinApkVersion();
                    SparseIntArray sparseIntArray = (SparseIntArray) c0173z.f2207b;
                    int i4 = sparseIntArray.get(minApkVersion, -1);
                    if (i4 != -1) {
                        i3 = i4;
                    } else {
                        int i5 = 0;
                        while (true) {
                            if (i5 < sparseIntArray.size()) {
                                int keyAt = sparseIntArray.keyAt(i5);
                                if (keyAt > minApkVersion && sparseIntArray.get(keyAt) == 0) {
                                    break;
                                }
                                i5++;
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        if (i3 == -1) {
                            i3 = ((C0540d) c0173z.f2208c).c(context, minApkVersion);
                        }
                        sparseIntArray.put(minApkVersion, i3);
                    }
                }
                if (i3 != 0) {
                    C0537a c0537a = new C0537a(i3, null);
                    Log.w("GoogleApiManager", "The service for " + gVar.getClass().getName() + " is not available: " + c0537a.toString());
                    p(c0537a, null);
                    return;
                }
                Y1.d0 d0Var = new Y1.d0(c0422i, gVar, this.f3955c);
                if (gVar.requiresSignIn()) {
                    T t2 = this.f3959i;
                    com.google.android.gms.common.internal.F.h(t2);
                    B0.a aVar = t2.f3989f;
                    if (aVar != null) {
                        aVar.disconnect();
                    }
                    Integer valueOf = Integer.valueOf(System.identityHashCode(t2));
                    C0447i c0447i = t2.f3988e;
                    c0447i.f4117g = valueOf;
                    Handler handler = t2.f3986b;
                    t2.f3989f = (B0.a) t2.f3987c.buildClient(t2.f3985a, handler.getLooper(), c0447i, (Object) c0447i.f4116f, (com.google.android.gms.common.api.m) t2, (com.google.android.gms.common.api.n) t2);
                    t2.f3990h = d0Var;
                    Set set = t2.d;
                    if (set != null && !set.isEmpty()) {
                        B0.a aVar2 = t2.f3989f;
                        aVar2.getClass();
                        aVar2.connect(new C0457t(aVar2));
                    } else {
                        handler.post(new a2.K(t2, 19));
                    }
                }
                try {
                    gVar.connect(d0Var);
                } catch (SecurityException e3) {
                    p(new C0537a(10), e3);
                }
            } catch (IllegalStateException e4) {
                p(new C0537a(10), e4);
            }
        }
    }

    public final void o(b0 b0Var) {
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        boolean isConnected = this.f3954b.isConnected();
        LinkedList linkedList = this.f3953a;
        if (isConnected) {
            if (k(b0Var)) {
                j();
                return;
            } else {
                linkedList.add(b0Var);
                return;
            }
        }
        linkedList.add(b0Var);
        C0537a c0537a = this.f3962l;
        if (c0537a != null && c0537a.f4741b != 0 && c0537a.f4742c != null) {
            p(c0537a, null);
        } else {
            n();
        }
    }

    public final void p(C0537a c0537a, RuntimeException runtimeException) {
        B0.a aVar;
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        T t2 = this.f3959i;
        if (t2 != null && (aVar = t2.f3989f) != null) {
            aVar.disconnect();
        }
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        this.f3962l = null;
        ((SparseIntArray) this.f3964n.f4029g.f2207b).clear();
        d(c0537a);
        if ((this.f3954b instanceof C0567c) && c0537a.f4741b != 24) {
            C0422i c0422i = this.f3964n;
            c0422i.f4025b = true;
            zau zauVar = c0422i.f4036n;
            zauVar.sendMessageDelayed(zauVar.obtainMessage(19), 300000L);
        }
        if (c0537a.f4741b == 4) {
            e(C0422i.f4021q);
        } else if (this.f3953a.isEmpty()) {
            this.f3962l = c0537a;
        } else if (runtimeException != null) {
            com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
            f(null, runtimeException, false);
        } else if (this.f3964n.f4037o) {
            f(C0422i.e(this.f3955c, c0537a), null, true);
            if (!this.f3953a.isEmpty() && !l(c0537a) && !this.f3964n.d(c0537a, this.f3958h)) {
                if (c0537a.f4741b == 18) {
                    this.f3960j = true;
                }
                if (this.f3960j) {
                    zau zauVar2 = this.f3964n.f4036n;
                    Message obtain = Message.obtain(zauVar2, 9, this.f3955c);
                    this.f3964n.getClass();
                    zauVar2.sendMessageDelayed(obtain, 5000L);
                    return;
                }
                e(C0422i.e(this.f3955c, c0537a));
            }
        } else {
            e(C0422i.e(this.f3955c, c0537a));
        }
    }

    public final void q() {
        com.google.android.gms.common.internal.F.d(this.f3964n.f4036n);
        Status status = C0422i.f4020p;
        e(status);
        this.d.a(status, false);
        for (C0427n c0427n : (C0427n[]) this.f3957f.keySet().toArray(new C0427n[0])) {
            o(new Z(c0427n, new TaskCompletionSource()));
        }
        d(new C0537a(4));
        com.google.android.gms.common.api.g gVar = this.f3954b;
        if (gVar.isConnected()) {
            gVar.onUserSignOut(new j1.c(this, 17));
        }
    }
}
