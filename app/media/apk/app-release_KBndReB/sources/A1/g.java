package A1;

import C1.AbstractActivityC0042e;
import J0.q;
import M0.AbstractC0065o;
import M0.I;
import N0.w;
import Q1.C0098o;
import T0.C0107e;
import T0.C0108f;
import T0.E;
import T0.G;
import T0.H;
import W0.C;
import W0.x;
import W1.C0170w;
import W1.C0173z;
import W1.t0;
import W1.x0;
import Y0.C0186m;
import Y0.C0190q;
import Y0.J;
import Y0.K;
import Y0.O;
import Y0.T;
import Y0.r;
import Y1.C0199d;
import Y1.c0;
import Y1.d0;
import a.AbstractC0221a;
import a1.AbstractC0230h;
import a1.C0231i;
import a1.C0232j;
import android.app.PendingIntent;
import android.content.Context;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.os.Build;
import android.os.Trace;
import android.util.SparseArray;
import c1.C0390h;
import c1.C0396n;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0503x;
import com.google.protobuf.Q;
import d1.C0514f;
import d1.InterfaceC0517i;
import f1.InterfaceC0559a;
import f2.AbstractC0562c;
import f2.C0561b;
import j1.C0593a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import m1.C0634c;
import m1.EnumC0633b;
import n1.C0667k;
import n1.C0669l;
import n1.C0671m;
import n1.H0;
import n1.K0;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final /* synthetic */ class g implements OnFailureListener, InterfaceC0559a, OnCompleteListener, Continuation, M1.c, d1.p, d1.o, O0.e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f11b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f12c;

    public /* synthetic */ g(int i3, Object obj, Object obj2) {
        this.f10a = i3;
        this.f11b = obj;
        this.f12c = obj2;
    }

    @Override // f1.InterfaceC0559a
    public void a(f1.b bVar) {
        ((InterfaceC0559a) this.f11b).a(bVar);
        ((InterfaceC0559a) this.f12c).a(bVar);
    }

    @Override // d1.o
    public Object apply(Object obj) {
        Object obj2 = this.f12c;
        Object obj3 = this.f11b;
        boolean z3 = true;
        switch (this.f10a) {
            case 13:
                String str = (String) obj2;
                Cursor cursor = (Cursor) obj;
                ((C0173z) obj3).getClass();
                if (cursor == null) {
                    return null;
                }
                int i3 = 2;
                try {
                    C0634c C3 = C0634c.C(cursor.getBlob(2));
                    if (C3.y().equals(EnumC0633b.FIRST)) {
                        i3 = 1;
                    }
                    return new V0.i(str, new V0.h(C0173z.t(C3.z(), C3.A()), i3), new Z0.n(new q(cursor.getInt(1), cursor.getLong(0))));
                } catch (Q e3) {
                    AbstractC0708h.r("NamedQuery failed to parse: %s", e3);
                    throw null;
                }
            default:
                Z0.k kVar = (Z0.k) obj;
                if (!((C) obj3).g(kVar) && !((Set) obj2).contains(kVar.f2653a)) {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }

    @Override // M1.c
    public void b(Object obj) {
        boolean z3 = obj instanceof List;
        x0 x0Var = (x0) this.f11b;
        if (z3) {
            List list = (List) obj;
            if (list.size() > 1) {
                x0Var.b(new C0170w(list.get(2), (String) list.get(0), (String) list.get(1)));
                return;
            } else if (list.get(0) == null) {
                x0Var.b(new C0170w("", "null-error", "Flutter api returned null value for non-null return value."));
                return;
            } else {
                x0Var.a((t0) list.get(0));
                return;
            }
        }
        x0Var.b(n1.C.k((String) this.f12c));
    }

    @Override // O0.e
    public Object c(w wVar) {
        String str;
        int i3;
        switch (this.f10a) {
            case H0.STRING_VALUE_FIELD_NUMBER /* 17 */:
                Context context = (Context) wVar.a(Context.class);
                switch (((J0.i) this.f12c).f771a) {
                    case 0:
                        ApplicationInfo applicationInfo = context.getApplicationInfo();
                        if (applicationInfo != null) {
                            str = String.valueOf(applicationInfo.targetSdkVersion);
                            break;
                        } else {
                            str = "";
                            break;
                        }
                    case 1:
                        ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                        if (applicationInfo2 != null && Build.VERSION.SDK_INT >= 24) {
                            i3 = applicationInfo2.minSdkVersion;
                            str = String.valueOf(i3);
                            break;
                        } else {
                            str = "";
                            break;
                        }
                        break;
                    case 2:
                        int i4 = Build.VERSION.SDK_INT;
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
                            str = "tv";
                            break;
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
                            str = "watch";
                            break;
                        } else if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            str = "auto";
                            break;
                        } else if (i4 >= 26 && context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                            str = "embedded";
                            break;
                        } else {
                            str = "";
                            break;
                        }
                    default:
                        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                        if (installerPackageName != null) {
                            str = FirebaseCommonRegistrar.a(installerPackageName);
                            break;
                        } else {
                            str = "";
                            break;
                        }
                }
                return new C0593a((String) this.f11b, str);
            default:
                String str2 = (String) this.f11b;
                O0.b bVar = (O0.b) this.f12c;
                try {
                    Trace.beginSection(str2);
                    return bVar.f1210e.c(wVar);
                } finally {
                    Trace.endSection();
                }
        }
    }

    /* JADX WARN: Type inference failed for: r10v19, types: [Y0.q, java.lang.Object] */
    @Override // d1.p
    public Object get() {
        boolean z3;
        boolean z4;
        Long l3;
        Long l4;
        Long l5 = null;
        Object obj = this.f12c;
        Object obj2 = this.f11b;
        boolean z5 = true;
        switch (this.f10a) {
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                return ((C0186m) obj2).f2361j.d((String) obj);
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                C0186m c0186m = (C0186m) obj2;
                I i3 = (I) obj;
                C0231i c0231i = (C0231i) i3.f957b;
                c0186m.f2355c.k(c0231i, (AbstractC0482m) i3.f959g);
                Iterator it = c0231i.b().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    ArrayList arrayList = (ArrayList) i3.d;
                    List list = c0231i.d;
                    if (hasNext) {
                        Z0.h hVar = (Z0.h) it.next();
                        Y0.C c3 = c0186m.f2356e;
                        Z0.k m3 = c3.m(hVar);
                        Z0.n nVar = (Z0.n) ((Q0.c) i3.f960h).g(hVar);
                        if (nVar != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        AbstractC0708h.B("docVersions should contain every doc in the write.", z3, new Object[0]);
                        if (m3.f2655c.compareTo(nVar) < 0) {
                            int size = list.size();
                            if (arrayList.size() == size) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            AbstractC0708h.B("Mismatch between mutations length (%d) and results length (%d)", z4, Integer.valueOf(size), Integer.valueOf(arrayList.size()));
                            for (int i4 = 0; i4 < size; i4++) {
                                AbstractC0230h abstractC0230h = (AbstractC0230h) list.get(i4);
                                if (abstractC0230h.f2696a.equals(m3.f2653a)) {
                                    abstractC0230h.b(m3, (C0232j) arrayList.get(i4));
                                }
                            }
                            if (!V.c(m3.f2654b, 1)) {
                                c3.c(m3, (Z0.n) i3.f958c);
                            }
                        }
                    } else {
                        c0186m.f2355c.f(c0231i);
                        c0186m.f2355c.b();
                        c0186m.d.h(c0231i.f2699a);
                        L1.m mVar = c0186m.f2357f;
                        HashSet hashSet = new HashSet();
                        for (int i5 = 0; i5 < arrayList.size(); i5++) {
                            if (!((C0232j) arrayList.get(i5)).f2703b.isEmpty()) {
                                hashSet.add(((AbstractC0230h) list.get(i5)).f2696a);
                            }
                        }
                        mVar.v(((Y0.C) mVar.f881b).D(hashSet));
                        return c0186m.f2357f.j(c0231i.b());
                    }
                }
            case 11:
                SparseArray sparseArray = ((C0186m) obj2).f2362k;
                r rVar = (r) obj;
                x xVar = rVar.f2375b;
                long j3 = -1;
                if (xVar.f1906a == -1) {
                    AbstractC0832d.s(1, "LruGarbageCollector", "Garbage collection skipped; disabled", new Object[0]);
                    return new Object();
                }
                Object obj3 = rVar.f2374a;
                O o3 = ((J) obj3).f2286a;
                Cursor k02 = o3.p0("PRAGMA page_count").k0();
                try {
                    if (k02.moveToFirst()) {
                        l3 = Long.valueOf(k02.getLong(0));
                        k02.close();
                    } else {
                        k02.close();
                        l3 = null;
                    }
                    long longValue = l3.longValue();
                    Cursor k03 = o3.p0("PRAGMA page_size").k0();
                    try {
                        if (k03.moveToFirst()) {
                            l4 = Long.valueOf(k03.getLong(0));
                            k03.close();
                        } else {
                            k03.close();
                            l4 = null;
                        }
                        long longValue2 = l4.longValue() * longValue;
                        long j4 = xVar.f1906a;
                        if (longValue2 < j4) {
                            AbstractC0832d.s(1, "LruGarbageCollector", "Garbage collection skipped; Cache size " + longValue2 + " is lower than threshold " + j4, new Object[0]);
                            return new Object();
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        O o4 = ((J) obj3).f2286a;
                        long j5 = o4.f2298f.f2318f;
                        Cursor k04 = o4.p0("SELECT COUNT(*) FROM (SELECT sequence_number FROM target_documents GROUP BY path HAVING COUNT(*) = 1 AND target_id = 0)").k0();
                        try {
                            if (k04.moveToFirst()) {
                                l5 = Long.valueOf(k04.getLong(0));
                            }
                            k04.close();
                            int longValue3 = (int) ((10 / 100.0f) * ((float) (l5.longValue() + j5)));
                            if (longValue3 > 1000) {
                                AbstractC0832d.s(1, "LruGarbageCollector", V.d(longValue3, "Capping sequence numbers to collect down to the maximum of 1000 from "), new Object[0]);
                                longValue3 = 1000;
                            }
                            long currentTimeMillis2 = System.currentTimeMillis();
                            if (longValue3 != 0) {
                                final ?? obj4 = new Object();
                                obj4.f2371a = longValue3;
                                obj4.f2372b = new PriorityQueue(longValue3, C0190q.f2370c);
                                InterfaceC0517i interfaceC0517i = new InterfaceC0517i() { // from class: Y0.o
                                    @Override // d1.InterfaceC0517i
                                    public final void accept(Object obj5) {
                                        switch (r2) {
                                            case 0:
                                                obj4.a(Long.valueOf(((W) obj5).f2321c));
                                                return;
                                            default:
                                                obj4.a((Long) obj5);
                                                return;
                                        }
                                    }
                                };
                                T t2 = ((J) obj3).f2286a.f2298f;
                                Cursor k05 = t2.f2314a.p0("SELECT target_proto FROM targets").k0();
                                while (k05.moveToNext()) {
                                    try {
                                        interfaceC0517i.accept(t2.k(k05.getBlob(0)));
                                    } finally {
                                    }
                                }
                                k05.close();
                                InterfaceC0517i interfaceC0517i2 = new InterfaceC0517i() { // from class: Y0.o
                                    @Override // d1.InterfaceC0517i
                                    public final void accept(Object obj5) {
                                        switch (r2) {
                                            case 0:
                                                obj4.a(Long.valueOf(((W) obj5).f2321c));
                                                return;
                                            default:
                                                obj4.a((Long) obj5);
                                                return;
                                        }
                                    }
                                };
                                k02 = ((J) obj3).f2286a.p0("select sequence_number from target_documents group by path having COUNT(*) = 1 AND target_id = 0").k0();
                                while (k02.moveToNext()) {
                                    try {
                                        interfaceC0517i2.accept(Long.valueOf(k02.getLong(0)));
                                    } finally {
                                    }
                                }
                                k02.close();
                                j3 = ((Long) ((PriorityQueue) obj4.f2372b).peek()).longValue();
                            }
                            long currentTimeMillis3 = System.currentTimeMillis();
                            T t3 = ((J) obj3).f2286a.f2298f;
                            int[] iArr = new int[1];
                            b p02 = t3.f2314a.p0("SELECT target_id FROM targets WHERE last_listen_sequence_number <= ?");
                            int i6 = longValue3;
                            p02.F(Long.valueOf(j3));
                            p02.O(new K(t3, sparseArray, iArr, 1));
                            t3.m();
                            int i7 = iArr[0];
                            long currentTimeMillis4 = System.currentTimeMillis();
                            final J j6 = (J) obj3;
                            j6.getClass();
                            final int[] iArr2 = new int[1];
                            final ArrayList arrayList2 = new ArrayList();
                            final Z0.m[] mVarArr = {Z0.m.f2660b};
                            while (true) {
                                O o5 = j6.f2286a;
                                int i8 = i7;
                                b p03 = o5.p0("select path from target_documents group by path having COUNT(*) = 1 AND target_id = 0 AND sequence_number <= ? AND path > ? LIMIT ?");
                                long j7 = j3;
                                p03.F(Long.valueOf(j3), n1.C.p(mVarArr[0]), 100);
                                if (p03.O(new InterfaceC0517i() { // from class: Y0.I
                                    @Override // d1.InterfaceC0517i
                                    public final void accept(Object obj5) {
                                        boolean moveToFirst;
                                        J j8 = J.this;
                                        j8.getClass();
                                        Z0.m m4 = n1.C.m(((Cursor) obj5).getString(0));
                                        Z0.h hVar2 = new Z0.h(m4);
                                        boolean n3 = j8.f2289g.n(hVar2);
                                        O o6 = j8.f2286a;
                                        Z0.m mVar2 = hVar2.f2648a;
                                        if (n3) {
                                            moveToFirst = true;
                                        } else {
                                            A1.b p04 = o6.p0("SELECT 1 FROM document_mutations WHERE path = ?");
                                            p04.F(n1.C.p(mVar2));
                                            Cursor k06 = p04.k0();
                                            try {
                                                moveToFirst = k06.moveToFirst();
                                                k06.close();
                                            } catch (Throwable th) {
                                                if (k06 != null) {
                                                    try {
                                                        k06.close();
                                                    } catch (Throwable th2) {
                                                        th.addSuppressed(th2);
                                                    }
                                                }
                                                throw th;
                                            }
                                        }
                                        if (!moveToFirst) {
                                            int[] iArr3 = iArr2;
                                            iArr3[0] = iArr3[0] + 1;
                                            arrayList2.add(hVar2);
                                            o6.o0("DELETE FROM target_documents WHERE path = ? AND target_id = 0", n1.C.p(mVar2));
                                        }
                                        mVarArr[0] = m4;
                                    }
                                }) == 100) {
                                    i7 = i8;
                                    j3 = j7;
                                } else {
                                    o5.f2300h.a(arrayList2);
                                    int i9 = iArr2[0];
                                    long currentTimeMillis5 = System.currentTimeMillis();
                                    if (AbstractC0832d.u()) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("LRU Garbage Collection:\n\tCounted targets in " + (currentTimeMillis2 - currentTimeMillis) + "ms\n");
                                        Locale locale = Locale.ROOT;
                                        sb.append("\tDetermined least recently used " + i6 + " sequence numbers in " + (currentTimeMillis3 - currentTimeMillis2) + "ms\n");
                                        String sb2 = sb.toString();
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append(sb2);
                                        sb3.append("\tRemoved " + i8 + " targets in " + (currentTimeMillis4 - currentTimeMillis3) + "ms\n");
                                        String sb4 = sb3.toString();
                                        StringBuilder sb5 = new StringBuilder();
                                        sb5.append(sb4);
                                        sb5.append("\tRemoved " + i9 + " documents in " + (currentTimeMillis5 - currentTimeMillis4) + "ms\n");
                                        String sb6 = sb5.toString();
                                        StringBuilder sb7 = new StringBuilder();
                                        sb7.append(sb6);
                                        sb7.append("Total Duration: " + (currentTimeMillis5 - currentTimeMillis) + "ms");
                                        AbstractC0832d.s(1, "LruGarbageCollector", sb7.toString(), new Object[0]);
                                    }
                                    return new Object();
                                }
                            }
                        } finally {
                            if (k04 != null) {
                                try {
                                    k04.close();
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                }
                            }
                        }
                    } finally {
                        if (k03 != null) {
                            try {
                                k03.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                    }
                } finally {
                    if (k02 != null) {
                        try {
                            k02.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                }
            default:
                C0186m c0186m2 = (C0186m) obj2;
                c0186m2.getClass();
                V0.e eVar = (V0.e) obj;
                V0.e b3 = c0186m2.f2361j.b(eVar.f1741a);
                return Boolean.valueOf((b3 == null || b3.f1743c.f2662a.compareTo(eVar.f1743c.f2662a) < 0) ? false : false);
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        Task continueWithTask;
        switch (this.f10a) {
            case 2:
                boolean isSuccessful = task.isSuccessful();
                C0098o c0098o = (C0098o) this.f11b;
                if (isSuccessful) {
                    c0098o.c(AbstractC0221a.w((AbstractC0065o) this.f12c));
                    return;
                } else {
                    c0098o.a(AbstractC0822g.q(task.getException()));
                    return;
                }
            case 6:
                O0.a aVar = (O0.a) this.f11b;
                aVar.getClass();
                if (task.isSuccessful()) {
                    ((TaskCompletionSource) aVar.f1206f).setResult(((Task) this.f12c).getResult());
                    return;
                } else {
                    aVar.o(task);
                    return;
                }
            default:
                O0.a aVar2 = (O0.a) this.f11b;
                W0.J j3 = (W0.J) this.f12c;
                aVar2.getClass();
                if (!task.isSuccessful()) {
                    aVar2.o(task);
                    return;
                }
                AbstractC0708h.B("A transaction object cannot be used after its update callback has been invoked.", !j3.d, new Object[0]);
                H h3 = j3.f1815e;
                if (h3 != null) {
                    continueWithTask = Tasks.forException(h3);
                } else {
                    HashSet hashSet = new HashSet(j3.f1813b.keySet());
                    Iterator it = j3.f1814c.iterator();
                    while (it.hasNext()) {
                        hashSet.remove(((AbstractC0230h) it.next()).f2696a);
                    }
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        Z0.h hVar = (Z0.h) it2.next();
                        j3.f1814c.add(new AbstractC0230h(hVar, j3.a(hVar)));
                    }
                    j3.d = true;
                    C0390h c0390h = j3.f1812a;
                    ArrayList arrayList = j3.f1814c;
                    c0390h.getClass();
                    C0667k y3 = C0669l.y();
                    y3.d();
                    C0669l.v((C0669l) y3.f4420b, (String) c0390h.f3723a.f2208c);
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        K0 M = c0390h.f3723a.M((AbstractC0230h) it3.next());
                        y3.d();
                        C0669l.w((C0669l) y3.f4420b, M);
                    }
                    C0396n c0396n = c0390h.f3725c;
                    d0 d0Var = n1.C.f5472b;
                    if (d0Var == null) {
                        synchronized (n1.C.class) {
                            try {
                                d0Var = n1.C.f5472b;
                                if (d0Var == null) {
                                    E1.b c3 = d0.c();
                                    c3.d = c0.f2454a;
                                    c3.f506g = d0.b("google.firestore.v1.Firestore", "Commit");
                                    c3.f503a = true;
                                    C0669l x3 = C0669l.x();
                                    C0503x c0503x = AbstractC0562c.f4792a;
                                    c3.f504b = new C0561b(x3);
                                    c3.f505c = new C0561b(C0671m.w());
                                    d0 i3 = c3.i();
                                    n1.C.f5472b = i3;
                                    d0Var = i3;
                                }
                            } finally {
                            }
                        }
                    }
                    c0396n.getClass();
                    TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                    D1.d dVar = c0396n.d;
                    ((Task) dVar.f371a).continueWithTask(((C0514f) dVar.f372b).f4647a, new g(16, dVar, d0Var)).addOnCompleteListener(c0396n.f3747a.f4647a, new E(c0396n, taskCompletionSource, (C0669l) y3.b(), 6));
                    continueWithTask = taskCompletionSource.getTask().continueWith(c0390h.f3724b.f4647a, new R1.d(c0390h, 13)).continueWithTask(d1.m.f4666b, new J0.i(29));
                }
                continueWithTask.addOnCompleteListener(((C0514f) aVar2.f1203b).f4647a, new g(6, aVar2, task));
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        switch (this.f10a) {
            case 0:
                k kVar = (k) this.f11b;
                kVar.getClass();
                boolean z3 = exc instanceof com.google.android.gms.common.api.r;
                L1.i iVar = (L1.i) this.f12c;
                if (z3) {
                    com.google.android.gms.common.api.r rVar = (com.google.android.gms.common.api.r) exc;
                    int statusCode = rVar.getStatusCode();
                    if (statusCode != 6) {
                        if (statusCode == 8502) {
                            iVar.a(null, "SERVICE_STATUS_DISABLED", "Failed to get location. Location services disabled");
                            return;
                        }
                        return;
                    }
                    try {
                        AbstractActivityC0042e abstractActivityC0042e = kVar.f14a;
                        PendingIntent pendingIntent = rVar.getStatus().f3934c;
                        if (pendingIntent != null) {
                            abstractActivityC0042e.startIntentSenderForResult(pendingIntent.getIntentSender(), 4097, null, 0, 0, 0);
                            return;
                        }
                        return;
                    } catch (IntentSender.SendIntentException unused) {
                        iVar.a(null, "SERVICE_STATUS_ERROR", "Could not resolve location request");
                        return;
                    }
                }
                iVar.a(null, "SERVICE_STATUS_ERROR", "Unexpected error type received");
                return;
            default:
                T1.b bVar = (T1.b) this.f11b;
                bVar.getClass();
                HashMap m3 = AbstractC0832d.m(exc);
                ((M1.g) this.f12c).b("firebase_firestore", exc.getMessage(), m3);
                bVar.b();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f10a) {
            case 4:
                C0107e c0107e = (C0107e) this.f11b;
                c0107e.getClass();
                boolean isSuccessful = task.isSuccessful();
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f12c;
                if (isSuccessful) {
                    taskCompletionSource.setResult(new C0108f(c0107e, (Map) task.getResult()));
                    return null;
                }
                taskCompletionSource.setException(task.getException());
                return null;
            case 15:
                C0390h c0390h = (C0390h) this.f11b;
                c0390h.getClass();
                if (!task.isSuccessful()) {
                    if ((task.getException() instanceof H) && ((H) task.getException()).f1600a == G.UNAUTHENTICATED) {
                        C0396n c0396n = c0390h.f3725c;
                        c0396n.f3748b.R();
                        synchronized (c0396n.f3749c) {
                        }
                    }
                    throw task.getException();
                }
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : ((n1.O) task.getResult()).w().v().entrySet()) {
                    Object key = entry.getKey();
                    HashMap hashMap2 = (HashMap) this.f12c;
                    AbstractC0708h.B("%s not present in aliasMap", hashMap2.containsKey(key), entry.getKey());
                    hashMap.put((String) hashMap2.get(entry.getKey()), (H0) entry.getValue());
                }
                return hashMap;
            default:
                D1.d dVar = (D1.d) this.f11b;
                dVar.getClass();
                return Tasks.forResult(((Y1.Q) task.getResult()).n((d0) this.f12c, (C0199d) dVar.f373c));
        }
    }
}
