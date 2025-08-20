package E;

import O0.p;
import Q1.C0087d;
import Q1.x;
import T0.G;
import T0.H;
import T0.InterfaceC0119q;
import T0.Q;
import W0.C0129b;
import W0.K;
import W0.RunnableC0140m;
import W0.s;
import W1.B;
import W1.C0173z;
import W1.F0;
import W1.p0;
import Y0.C0186m;
import Y0.O;
import Y0.RunnableC0181h;
import Y0.RunnableC0185l;
import Y1.C0204i;
import Y1.W;
import Y1.Y;
import Y1.b0;
import Y1.m0;
import a1.AbstractC0230h;
import a1.C0231i;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.StrictMode;
import androidx.profileinstaller.ProfileInstallerInitializer;
import c1.AbstractC0384b;
import c1.C0390h;
import c1.C0399q;
import c1.C0402t;
import c1.EnumC0389g;
import c1.EnumC0403u;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.AbstractC0482m;
import f1.InterfaceC0559a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import n1.A0;
import n1.H0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f468a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f469b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f470c;

    public /* synthetic */ g(int i3, Object obj, Object obj2) {
        this.f468a = i3;
        this.f469b = obj;
        this.f470c = obj2;
    }

    private final void a() {
        O0.o oVar = (O0.o) this.f469b;
        f1.b bVar = (f1.b) this.f470c;
        synchronized (oVar) {
            try {
                if (oVar.f1237b == null) {
                    oVar.f1236a.add(bVar);
                } else {
                    oVar.f1237b.add(bVar.get());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void b() {
        S1.g gVar = (S1.g) this.f469b;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f470c;
        HashMap hashMap = S1.g.f1520h;
        gVar.getClass();
        try {
            HashMap hashMap2 = S1.g.f1520h;
            synchronized (hashMap2) {
                for (Map.Entry entry : hashMap2.entrySet()) {
                    FirebaseFirestore firebaseFirestore = (FirebaseFirestore) entry.getKey();
                    Tasks.await(firebaseFirestore.j());
                    S1.g.a(firebaseFirestore);
                }
            }
            gVar.n();
            taskCompletionSource.setResult(null);
        } catch (Exception e3) {
            taskCompletionSource.setException(e3);
        }
    }

    private final void c() {
        Task a3;
        S1.n nVar = (S1.n) this.f469b;
        x xVar = (x) this.f470c;
        try {
            A1.b bVar = S1.g.i(nVar).f4395k;
            synchronized (bVar) {
                bVar.M();
                s sVar = (s) bVar.f6b;
                sVar.e();
                a3 = sVar.d.a(new RunnableC0140m(sVar, 2));
            }
            Tasks.await(a3);
            xVar.a(null);
        } catch (Exception e3) {
            AbstractC0832d.y(xVar, e3);
        }
    }

    private final void d() {
        Task a3;
        S1.n nVar = (S1.n) this.f469b;
        x xVar = (x) this.f470c;
        try {
            A1.b bVar = S1.g.i(nVar).f4395k;
            synchronized (bVar) {
                bVar.M();
                s sVar = (s) bVar.f6b;
                sVar.e();
                a3 = sVar.d.a(new RunnableC0140m(sVar, 1));
            }
            Tasks.await(a3);
            xVar.a(null);
        } catch (Exception e3) {
            AbstractC0832d.y(xVar, e3);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        InterfaceC0559a interfaceC0559a;
        boolean z3;
        C0173z c0173z;
        Set<String> unmodifiableSet;
        switch (this.f468a) {
            case 0:
                ((ProfileInstallerInitializer) this.f469b).getClass();
                if (Build.VERSION.SDK_INT >= 28) {
                    handler = k.a(Looper.getMainLooper());
                } else {
                    handler = new Handler(Looper.getMainLooper());
                }
                handler.postDelayed(new h((Context) this.f470c, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            case 1:
                p pVar = (p) this.f469b;
                f1.b bVar = (f1.b) this.f470c;
                if (pVar.f1240b == p.d) {
                    synchronized (pVar) {
                        interfaceC0559a = pVar.f1239a;
                        pVar.f1239a = null;
                        pVar.f1240b = bVar;
                    }
                    interfaceC0559a.a(bVar);
                    return;
                }
                throw new IllegalStateException("provide() can be called only once.");
            case 2:
                a();
                return;
            case 3:
                P0.a aVar = (P0.a) this.f469b;
                Process.setThreadPriority(aVar.f1257c);
                StrictMode.ThreadPolicy threadPolicy = aVar.d;
                if (threadPolicy != null) {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
                ((Runnable) this.f470c).run();
                return;
            case 4:
                Callable callable = (Callable) this.f469b;
                d0.j jVar = (d0.j) this.f470c;
                try {
                    Object call = callable.call();
                    P0.i iVar = (P0.i) jVar.f4627b;
                    iVar.getClass();
                    if (call == null) {
                        call = j.h.f5265i;
                    }
                    if (j.h.f5264f.g(iVar, null, call)) {
                        j.h.c(iVar);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    jVar.y(e3);
                    return;
                }
            case 5:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f470c;
                HashMap hashMap = C0087d.f1409i;
                C0087d c0087d = (C0087d) this.f469b;
                c0087d.getClass();
                try {
                    c0087d.h();
                    C0087d.f1409i.clear();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Exception e4) {
                    taskCompletionSource.setException(e4);
                    return;
                }
            case 6:
                String str = (String) this.f469b;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f470c;
                HashMap hashMap2 = R1.e.f1478c;
                try {
                    try {
                        J0.h.e(str).b();
                    } catch (IllegalStateException unused) {
                    }
                    taskCompletionSource2.setResult(null);
                    return;
                } catch (Exception e5) {
                    taskCompletionSource2.setException(e5);
                    return;
                }
            case 7:
                S1.n nVar = (S1.n) this.f469b;
                x xVar = (x) this.f470c;
                try {
                    Tasks.await(S1.g.i(nVar).a());
                    xVar.a(null);
                    return;
                } catch (Exception e6) {
                    AbstractC0832d.y(xVar, e6);
                    return;
                }
            case 8:
                c();
                return;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                Boolean bool = (Boolean) this.f469b;
                x xVar2 = (x) this.f470c;
                HashMap hashMap3 = S1.g.f1520h;
                try {
                    if (bool.booleanValue()) {
                        AbstractC0832d.f5941a = 1;
                    } else {
                        AbstractC0832d.f5941a = 2;
                    }
                    xVar2.a(null);
                    return;
                } catch (Exception e7) {
                    AbstractC0832d.y(xVar2, e7);
                    return;
                }
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                b();
                return;
            case 11:
                d();
                return;
            case A0.EXPECTED_COUNT_FIELD_NUMBER /* 12 */:
                S1.n nVar2 = (S1.n) this.f469b;
                x xVar3 = (x) this.f470c;
                try {
                    Tasks.await(S1.g.i(nVar2).l());
                    xVar3.a(null);
                    return;
                } catch (Exception e8) {
                    AbstractC0832d.y(xVar3, e8);
                    return;
                }
            case 13:
                S1.n nVar3 = (S1.n) this.f469b;
                x xVar4 = (x) this.f470c;
                try {
                    FirebaseFirestore i3 = S1.g.i(nVar3);
                    Tasks.await(i3.j());
                    S1.g.a(i3);
                    xVar4.a(null);
                    return;
                } catch (Exception e9) {
                    AbstractC0832d.y(xVar4, e9);
                    return;
                }
            case 14:
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) this.f470c;
                FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f469b;
                firebaseFirestore.getClass();
                try {
                    O.m0(firebaseFirestore.f4387b, firebaseFirestore.f4388c, firebaseFirestore.d);
                    taskCompletionSource3.setResult(null);
                    return;
                } catch (H e10) {
                    taskCompletionSource3.setException(e10);
                    return;
                }
            case 15:
                ((M1.g) ((T0.O) this.f469b).f1617b.f1477b).c((Q) this.f470c);
                return;
            case 16:
                W0.H h3 = ((s) this.f469b).f1896i;
                if (!h3.f1793b.f3770h) {
                    AbstractC0832d.s(1, "H", "The network is disabled. The task returned by 'awaitPendingWrites()' will not complete until the network is enabled.", new Object[0]);
                }
                int e11 = h3.f1792a.f2355c.e();
                TaskCompletionSource taskCompletionSource4 = (TaskCompletionSource) this.f470c;
                if (e11 == -1) {
                    taskCompletionSource4.setResult(null);
                    return;
                }
                HashMap hashMap4 = h3.f1800j;
                if (!hashMap4.containsKey(Integer.valueOf(e11))) {
                    hashMap4.put(Integer.valueOf(e11), new ArrayList());
                }
                ((List) hashMap4.get(Integer.valueOf(e11))).add(taskCompletionSource4);
                return;
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                C0186m c0186m = ((s) this.f469b).f1894g;
                c0186m.getClass();
                c0186m.f2353a.S("Configure indexes", new RunnableC0185l(c0186m, (ArrayList) this.f470c, 1));
                return;
            case H0.BYTES_VALUE_FIELD_NUMBER /* 18 */:
                ((HashSet) ((s) this.f469b).f1897j.d).remove((InterfaceC0119q) this.f470c);
                return;
            case 19:
                C0129b c0129b = (C0129b) this.f470c;
                ((HashSet) ((s) this.f469b).f1897j.d).add(c0129b);
                c0129b.a(null, null);
                return;
            case 20:
                s sVar = (s) this.f469b;
                if (sVar.f1896i != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("SyncEngine not yet initialized", z3, new Object[0]);
                U0.e eVar = (U0.e) this.f470c;
                AbstractC0832d.s(1, "FirestoreClient", "Credential changed. Current user: %s", eVar.f1731a);
                W0.H h4 = sVar.f1896i;
                boolean equals = h4.f1802l.equals(eVar);
                h4.f1802l = eVar;
                if (!equals) {
                    HashMap hashMap5 = h4.f1800j;
                    for (Map.Entry entry : hashMap5.entrySet()) {
                        for (TaskCompletionSource taskCompletionSource5 : (List) entry.getValue()) {
                            taskCompletionSource5.setException(new H("'waitForPendingWrites' task is cancelled due to User change.", G.CANCELLED));
                        }
                    }
                    hashMap5.clear();
                    C0186m c0186m2 = h4.f1792a;
                    List h5 = c0186m2.f2355c.h();
                    c0186m2.c(eVar);
                    RunnableC0181h runnableC0181h = new RunnableC0181h(c0186m2, 0);
                    AbstractC0708h abstractC0708h = c0186m2.f2353a;
                    abstractC0708h.S("Start IndexManager", runnableC0181h);
                    abstractC0708h.S("Start MutationQueue", new RunnableC0181h(c0186m2, 1));
                    List h6 = c0186m2.f2355c.h();
                    Q0.e eVar2 = Z0.h.f2647c;
                    for (List<C0231i> list : Arrays.asList(h5, h6)) {
                        for (C0231i c0231i : list) {
                            for (AbstractC0230h abstractC0230h : c0231i.d) {
                                eVar2 = eVar2.f(abstractC0230h.f2696a);
                            }
                        }
                    }
                    h4.b(c0186m2.f2357f.j(eVar2), null);
                }
                C0402t c0402t = h4.f1793b;
                if (c0402t.f3770h) {
                    AbstractC0832d.s(1, "RemoteStore", "Restarting streams for new credential.", new Object[0]);
                    c0402t.f3770h = false;
                    c0402t.a();
                    c0402t.f3769g.e(1);
                    c0402t.f3772j.b();
                    c0402t.f3771i.b();
                    c0402t.b();
                    return;
                }
                return;
            case 21:
                F0 f02 = (F0) this.f469b;
                A1.b bVar2 = f02.f1940f;
                String str2 = "dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.getTileOverlayTile" + ((String) c0173z.f2208c);
                new A1.b((Object) ((M1.f) ((C0173z) bVar2.f6b).f2207b), (Object) str2, (Object) B.d).h0(new ArrayList(Arrays.asList((String) bVar2.f5a, (p0) this.f470c, Long.valueOf(f02.d))), new A1.g(8, f02, str2));
                return;
            case 22:
                ((C0186m) this.f469b).f2361j.e((V0.e) this.f470c);
                return;
            case 23:
                ((C0186m) this.f469b).f2355c.g((AbstractC0482m) this.f470c);
                return;
            case 24:
                K k3 = (K) this.f469b;
                if (AbstractC0832d.u()) {
                    HashMap hashMap6 = new HashMap();
                    b0 b0Var = (b0) this.f470c;
                    if (b0Var.f2446b == 0) {
                        unmodifiableSet = Collections.emptySet();
                    } else {
                        HashSet hashSet = new HashSet(b0Var.f2446b);
                        for (int i4 = 0; i4 < b0Var.f2446b; i4++) {
                            hashSet.add(new String(b0Var.e(i4), 0));
                        }
                        unmodifiableSet = Collections.unmodifiableSet(hashSet);
                    }
                    for (String str3 : unmodifiableSet) {
                        if (C0390h.d.contains(str3.toLowerCase(Locale.ENGLISH))) {
                            C0204i c0204i = b0.d;
                            BitSet bitSet = Y.d;
                            hashMap6.put(str3, (String) b0Var.c(new W(str3, c0204i)));
                        }
                    }
                    if (!hashMap6.isEmpty()) {
                        AbstractC0384b abstractC0384b = (AbstractC0384b) k3.d;
                        AbstractC0832d.s(1, abstractC0384b.getClass().getSimpleName(), "(%x) Stream received headers: %s", Integer.valueOf(System.identityHashCode(abstractC0384b)), hashMap6);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                m0 m0Var = (m0) this.f470c;
                boolean e12 = m0Var.e();
                AbstractC0384b abstractC0384b2 = (AbstractC0384b) ((K) this.f469b).d;
                if (e12) {
                    AbstractC0832d.s(1, abstractC0384b2.getClass().getSimpleName(), "(%x) Stream closed.", Integer.valueOf(System.identityHashCode(abstractC0384b2)));
                } else {
                    AbstractC0832d.s(2, abstractC0384b2.getClass().getSimpleName(), "(%x) Stream closed with status: %s.", Integer.valueOf(System.identityHashCode(abstractC0384b2)), m0Var);
                }
                AbstractC0708h.B("Can't handle server close on non-started stream!", abstractC0384b2.d(), new Object[0]);
                abstractC0384b2.a(EnumC0403u.f3778e, m0Var);
                return;
            case 26:
                ((ConnectivityManager) ((L1.m) this.f469b).f882c).unregisterNetworkCallback((Z1.a) this.f470c);
                return;
            case 27:
                ((Context) ((L1.m) this.f469b).f881b).unregisterReceiver((Z1.b) this.f470c);
                return;
            case 28:
                C0402t c0402t2 = (C0402t) this.f469b;
                c0402t2.getClass();
                EnumC0389g enumC0389g = EnumC0389g.f3721b;
                EnumC0389g enumC0389g2 = (EnumC0389g) this.f470c;
                boolean equals2 = enumC0389g2.equals(enumC0389g);
                C0399q c0399q = c0402t2.f3769g;
                if (!equals2 || !V.c(c0399q.f3757a, 2)) {
                    if ((!enumC0389g2.equals(EnumC0389g.f3720a) || !V.c(c0399q.f3757a, 3)) && c0402t2.f3770h) {
                        AbstractC0832d.s(1, "RemoteStore", "Restarting streams for network reachability change.", new Object[0]);
                        c0402t2.f3770h = false;
                        c0402t2.a();
                        c0399q.e(1);
                        c0402t2.f3772j.b();
                        c0402t2.f3771i.b();
                        c0402t2.b();
                        return;
                    }
                    return;
                }
                return;
            default:
                TaskCompletionSource taskCompletionSource6 = (TaskCompletionSource) this.f469b;
                try {
                    taskCompletionSource6.setResult(((Callable) this.f470c).call());
                    return;
                } catch (Exception e13) {
                    taskCompletionSource6.setException(e13);
                    throw new RuntimeException(e13);
                }
        }
    }
}
