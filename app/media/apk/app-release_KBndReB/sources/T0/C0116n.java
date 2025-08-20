package T0;

import W0.C0129b;
import W0.C0134g;
import W0.CallableC0141n;
import a1.AbstractC0230h;
import a1.C0228f;
import a1.C0234l;
import a1.C0235m;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import n0.AbstractC0644a;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: T0.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0116n {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.h f1670a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f1671b;

    public C0116n(Z0.h hVar, FirebaseFirestore firebaseFirestore) {
        hVar.getClass();
        this.f1670a = hVar;
        this.f1671b = firebaseFirestore;
    }

    public final C0115m a(Executor executor, C0134g c0134g, InterfaceC0119q interfaceC0119q) {
        C0115m c0115m;
        C0129b c0129b = new C0129b(executor, new C0113k(0, this, interfaceC0119q));
        W0.C c3 = new W0.C(this.f1670a.f2648a, null);
        A1.b bVar = this.f1671b.f4395k;
        synchronized (bVar) {
            bVar.M();
            W0.s sVar = (W0.s) bVar.f6b;
            c0115m = new C0115m(c0129b, sVar, sVar.b(c3, c0134g, c0129b), 0);
        }
        return c0115m;
    }

    public final Task b() {
        Task f3;
        List singletonList = Collections.singletonList(new AbstractC0230h(this.f1670a, C0235m.f2706c));
        A1.b bVar = this.f1671b.f4395k;
        synchronized (bVar) {
            bVar.M();
            f3 = ((W0.s) bVar.f6b).f(singletonList);
        }
        return f3.continueWith(d1.m.f4666b, d1.r.f4677a);
    }

    public final Task c(int i3) {
        Task continueWith;
        if (i3 == 3) {
            A1.b bVar = this.f1671b.f4395k;
            synchronized (bVar) {
                bVar.M();
                W0.s sVar = (W0.s) bVar.f6b;
                sVar.e();
                continueWith = sVar.d.f4647a.a(new CallableC0141n(sVar, this.f1670a, 0)).continueWith(new J0.i(28));
            }
            return continueWith.continueWith(d1.m.f4666b, new R1.d(this, 1));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        C0134g c0134g = new C0134g();
        c0134g.f1853a = true;
        c0134g.f1854b = true;
        c0134g.f1855c = true;
        taskCompletionSource2.setResult(a(d1.m.f4666b, c0134g, new C0114l(taskCompletionSource, taskCompletionSource2, i3, 0)));
        return taskCompletionSource.getTask();
    }

    public final String d() {
        return this.f1670a.f2648a.c();
    }

    public final Task e(Object obj, d0 d0Var) {
        W0.L v3;
        Task f3;
        AbstractC0644a.j(obj, "Provided data must not be null.");
        AbstractC0644a.j(d0Var, "Provided options must not be null.");
        if (d0Var.f1645a) {
            v3 = this.f1671b.f4392h.t(obj, d0Var.f1646b);
        } else {
            v3 = this.f1671b.f4392h.v(obj);
        }
        List singletonList = Collections.singletonList(v3.a(this.f1670a, C0235m.f2706c));
        A1.b bVar = this.f1671b.f4395k;
        synchronized (bVar) {
            bVar.M();
            f3 = ((W0.s) bVar.f6b).f(singletonList);
        }
        return f3.continueWith(d1.m.f4666b, d1.r.f4677a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0116n)) {
            return false;
        }
        C0116n c0116n = (C0116n) obj;
        if (this.f1670a.equals(c0116n.f1670a) && this.f1671b.equals(c0116n.f1671b)) {
            return true;
        }
        return false;
    }

    public final Task f(C0120s c0120s, Object obj, Object... objArr) {
        boolean z3;
        Task f3;
        boolean z4;
        Z0.j jVar;
        d0.j jVar2 = this.f1671b.f4392h;
        X1.b bVar = d1.r.f4677a;
        if (objArr.length % 2 != 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(c0120s);
            arrayList.add(obj);
            Collections.addAll(arrayList, objArr);
            for (int i3 = 0; i3 < arrayList.size(); i3 += 2) {
                Object obj2 = arrayList.get(i3);
                if (!(obj2 instanceof String) && !(obj2 instanceof C0120s)) {
                    throw new IllegalArgumentException("Excepted field name at argument position " + (i3 + 2) + " but got " + obj2 + " in call to update.  The arguments to update should alternate between field names and values");
                }
            }
            if (arrayList.size() % 2 == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0708h.B("Expected fieldAndValues to contain an even number of elements", z3, new Object[0]);
            W0.K k3 = new W0.K(3);
            F.f b3 = k3.b();
            Z0.l lVar = new Z0.l();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Object next2 = it.next();
                boolean z5 = next instanceof String;
                if (!z5 && !(next instanceof C0120s)) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                AbstractC0708h.B("Expected argument to be String or FieldPath.", z4, new Object[0]);
                if (z5) {
                    jVar = C0120s.a((String) next).f1681a;
                } else {
                    jVar = ((C0120s) next).f1681a;
                }
                if (next2 instanceof C0123v) {
                    b3.a(jVar);
                } else {
                    H0 q3 = jVar2.q(next2, b3.c(jVar));
                    if (q3 != null) {
                        b3.a(jVar);
                        lVar.g(jVar, q3);
                    }
                }
            }
            List singletonList = Collections.singletonList(new C0234l(this.f1670a, lVar, new C0228f((HashSet) k3.f1819c), C0235m.a(true), Collections.unmodifiableList((ArrayList) k3.d)));
            A1.b bVar2 = this.f1671b.f4395k;
            synchronized (bVar2) {
                bVar2.M();
                f3 = ((W0.s) bVar2.f6b).f(singletonList);
            }
            return f3.continueWith(d1.m.f4666b, d1.r.f4677a);
        }
        throw new IllegalArgumentException("Missing value in call to update().  There must be an even number of arguments that alternate between field names and values");
    }

    public final int hashCode() {
        return this.f1671b.hashCode() + (this.f1670a.f2648a.hashCode() * 31);
    }
}
