package F;

import T0.C0116n;
import T0.d0;
import W0.K;
import W0.L;
import W0.s;
import W0.z;
import Y1.AbstractC0200e;
import Y1.D;
import Y1.m0;
import Y1.s0;
import Z0.j;
import a1.C0229g;
import a1.C0235m;
import a1.InterfaceC0238p;
import a2.C0302s0;
import a2.C0314w0;
import a2.InterfaceC0253b1;
import a2.RunnableC0245G;
import a2.RunnableC0297q0;
import a2.RunnableC0308u0;
import android.os.Bundle;
import androidx.lifecycle.EnumC0335k;
import androidx.lifecycle.EnumC0336l;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import c.C0371d;
import c.m;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import kotlin.jvm.internal.i;
import n0.AbstractC0644a;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final class f implements InterfaceC0253b1 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f556a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f557b;

    /* renamed from: c  reason: collision with root package name */
    public Object f558c;

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, F.e] */
    public f(g gVar) {
        this.f557b = gVar;
        ?? obj = new Object();
        obj.f555c = new h.f();
        this.f558c = obj;
    }

    public void a(j jVar) {
        ((HashSet) ((K) this.f557b).f1819c).add(jVar);
    }

    public void b(j jVar, InterfaceC0238p interfaceC0238p) {
        ((ArrayList) ((K) this.f557b).d).add(new C0229g(jVar, interfaceC0238p));
    }

    public f c(j jVar) {
        j jVar2;
        j jVar3 = (j) this.f558c;
        if (jVar3 == null) {
            jVar2 = null;
        } else {
            jVar2 = (j) jVar3.a(jVar);
        }
        f fVar = new f((K) this.f557b, jVar2, false);
        if (jVar2 != null) {
            for (int i3 = 0; i3 < jVar2.f2642a.size(); i3++) {
                fVar.p(jVar2.g(i3));
            }
        }
        return fVar;
    }

    public Task d() {
        Task f3;
        q();
        this.f556a = true;
        if (!((ArrayList) this.f558c).isEmpty()) {
            A1.b bVar = ((FirebaseFirestore) this.f557b).f4395k;
            synchronized (bVar) {
                bVar.M();
                f3 = ((s) bVar.f6b).f((ArrayList) this.f558c);
            }
            return f3;
        }
        return Tasks.forResult(null);
    }

    public IllegalArgumentException e(String str) {
        String str2;
        j jVar = (j) this.f558c;
        if (jVar != null && !jVar.h()) {
            str2 = " (found in field " + jVar.c() + ")";
        } else {
            str2 = "";
        }
        return new IllegalArgumentException(z.l("Invalid data. ", str, str2));
    }

    public void f(double d, double d3) {
        boolean z3 = this.f556a;
        double[] dArr = (double[]) this.f557b;
        double d4 = 1.0d;
        if (!z3) {
            d4 = 1.0d / (((dArr[7] * d3) + (dArr[3] * d)) + dArr[15]);
        }
        double d5 = ((dArr[4] * d3) + (dArr[0] * d) + dArr[12]) * d4;
        double d6 = ((dArr[5] * d3) + (dArr[1] * d) + dArr[13]) * d4;
        double[] dArr2 = (double[]) this.f558c;
        if (d5 < dArr2[0]) {
            dArr2[0] = d5;
        } else if (d5 > dArr2[1]) {
            dArr2[1] = d5;
        }
        if (d6 < dArr2[2]) {
            dArr2[2] = d6;
        } else if (d6 > dArr2[3]) {
            dArr2[3] = d6;
        }
    }

    public boolean g() {
        String str;
        K k3 = (K) this.f557b;
        int g3 = V.g(k3.f1818b);
        if (g3 == 0 || g3 == 1 || g3 == 2) {
            return true;
        }
        if (g3 == 3 || g3 == 4) {
            return false;
        }
        int i3 = k3.f1818b;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 == 5) {
                            str = "ArrayArgument";
                        } else {
                            throw null;
                        }
                    } else {
                        str = "Argument";
                    }
                } else {
                    str = "Update";
                }
            } else {
                str = "MergeSet";
            }
        } else {
            str = "Set";
        }
        AbstractC0708h.r("Unexpected case for UserDataSource: %s", str);
        throw null;
    }

    public void h() {
        g gVar = (g) this.f557b;
        t i3 = gVar.i();
        if (i3.f3408c == EnumC0336l.f3399b) {
            i3.a(new a(gVar, 0));
            final e eVar = (e) this.f558c;
            eVar.getClass();
            if (!eVar.f553a) {
                i3.a(new p() { // from class: F.b
                    @Override // androidx.lifecycle.p
                    public final void l(r rVar, EnumC0335k enumC0335k) {
                        e this$0 = e.this;
                        i.e(this$0, "this$0");
                    }
                });
                eVar.f553a = true;
                this.f556a = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void i(Bundle bundle) {
        Bundle bundle2;
        if (!this.f556a) {
            h();
        }
        t i3 = ((g) this.f557b).i();
        if (i3.f3408c.compareTo(EnumC0336l.d) < 0) {
            e eVar = (e) this.f558c;
            if (eVar.f553a) {
                if (!eVar.f554b) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    eVar.d = bundle2;
                    eVar.f554b = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.");
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + i3.f3408c).toString());
    }

    public void j(Bundle outBundle) {
        i.e(outBundle, "outBundle");
        e eVar = (e) this.f558c;
        eVar.getClass();
        Bundle bundle = new Bundle();
        Bundle bundle2 = (Bundle) eVar.d;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        h.f fVar = (h.f) eVar.f555c;
        fVar.getClass();
        h.d dVar = new h.d(fVar);
        fVar.f4819c.put(dVar, Boolean.FALSE);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            bundle.putBundle((String) entry.getKey(), ((d) entry.getValue()).a());
        }
        if (!bundle.isEmpty()) {
            outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
        }
    }

    public void k(C0116n c0116n, Map map, d0 d0Var) {
        L v3;
        FirebaseFirestore firebaseFirestore = (FirebaseFirestore) this.f557b;
        firebaseFirestore.k(c0116n);
        AbstractC0644a.j(map, "Provided data must not be null.");
        AbstractC0644a.j(d0Var, "Provided options must not be null.");
        q();
        boolean z3 = d0Var.f1645a;
        d0.j jVar = firebaseFirestore.f4392h;
        if (z3) {
            v3 = jVar.t(map, d0Var.f1646b);
        } else {
            v3 = jVar.v(map);
        }
        ((ArrayList) this.f558c).add(v3.a(c0116n.f1670a, C0235m.f2706c));
    }

    public void l(ScheduledFuture scheduledFuture) {
        synchronized (this.f557b) {
            if (!this.f556a) {
                this.f558c = scheduledFuture;
            }
        }
    }

    public void m(boolean z3) {
        C0314w0 c0314w0 = (C0314w0) this.f558c;
        c0314w0.getClass();
        c0314w0.f3315k.execute(new RunnableC0297q0(c0314w0, (C0302s0) this.f557b, z3));
    }

    public void n(m0 m0Var) {
        C0314w0 c0314w0 = (C0314w0) this.f558c;
        c0314w0.f3313i.m(2, "{0} SHUTDOWN with {1}", ((C0302s0) this.f557b).a(), C0314w0.j(m0Var));
        this.f556a = true;
        c0314w0.f3315k.execute(new RunnableC0245G(15, this, m0Var));
    }

    public void o() {
        AbstractC0832d.l("transportShutdown() must be called before transportTerminated().", this.f556a);
        C0314w0 c0314w0 = (C0314w0) this.f558c;
        AbstractC0200e abstractC0200e = c0314w0.f3313i;
        C0302s0 c0302s0 = (C0302s0) this.f557b;
        abstractC0200e.m(2, "{0} Terminated", c0302s0.a());
        D d = (D) c0314w0.f3311g.f2405c.remove(Long.valueOf(c0302s0.a().f2409c));
        RunnableC0297q0 runnableC0297q0 = new RunnableC0297q0(c0314w0, c0302s0, false);
        s0 s0Var = c0314w0.f3315k;
        s0Var.execute(runnableC0297q0);
        Iterator it = c0314w0.f3314j.iterator();
        if (!it.hasNext()) {
            s0Var.execute(new RunnableC0308u0(this, 1));
        } else if (it.next() == null) {
            c0302s0.f();
            throw null;
        } else {
            throw new ClassCastException();
        }
    }

    public void p(String str) {
        if (!str.isEmpty()) {
            if (g() && str.startsWith("__") && str.endsWith("__")) {
                throw e("Document fields cannot begin and end with \"__\"");
            }
            return;
        }
        throw e("Document fields must not be empty");
    }

    public void q() {
        if (!this.f556a) {
            return;
        }
        throw new IllegalStateException("A write batch can no longer be used after commit() has been called.");
    }

    public f(FirebaseFirestore firebaseFirestore) {
        this.f558c = new ArrayList();
        this.f556a = false;
        this.f557b = firebaseFirestore;
    }

    public f(m mVar, C0371d c0371d) {
        this.f557b = new Object();
        this.f558c = new ArrayList();
    }

    public f(K k3, j jVar, boolean z3) {
        this.f557b = k3;
        this.f558c = jVar;
        this.f556a = z3;
    }

    public f(boolean z3, double[] dArr, double[] dArr2) {
        this.f556a = z3;
        this.f557b = dArr;
        this.f558c = dArr2;
    }

    public f(C0314w0 c0314w0, C0302s0 c0302s0) {
        this.f558c = c0314w0;
        this.f556a = false;
        this.f557b = c0302s0;
    }

    public f(Object obj) {
        this.f557b = obj;
    }
}
