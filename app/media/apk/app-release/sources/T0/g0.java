package T0;

import c1.C0390h;
import c1.C0396n;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.protobuf.C0503x;
import d1.C0514f;
import f2.AbstractC0562c;
import f2.C0561b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import n0.AbstractC0644a;
import n1.C0657f;
import n1.C0659g;
import n1.C0661h;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public final W0.J f1654a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseFirestore f1655b;

    public g0(W0.J j3, FirebaseFirestore firebaseFirestore) {
        j3.getClass();
        this.f1654a = j3;
        firebaseFirestore.getClass();
        this.f1655b = firebaseFirestore;
    }

    public final C0118p a(C0116n c0116n) {
        this.f1655b.k(c0116n);
        try {
            return (C0118p) Tasks.await(b(c0116n));
        } catch (InterruptedException e3) {
            throw new RuntimeException(e3);
        } catch (ExecutionException e4) {
            if (e4.getCause() instanceof H) {
                throw ((H) e4.getCause());
            }
            throw new RuntimeException(e4.getCause());
        }
    }

    public final Task b(C0116n c0116n) {
        Task continueWithTask;
        W0.J j3 = this.f1654a;
        List<Z0.h> singletonList = Collections.singletonList(c0116n.f1670a);
        AbstractC0708h.B("A transaction object cannot be used after its update callback has been invoked.", !j3.d, new Object[0]);
        if (j3.f1814c.size() != 0) {
            continueWithTask = Tasks.forException(new H("Firestore transactions require all reads to be executed before all writes.", G.INVALID_ARGUMENT));
        } else {
            C0390h c0390h = j3.f1812a;
            c0390h.getClass();
            C0657f y3 = C0659g.y();
            y3.d();
            C0659g.v((C0659g) y3.f4420b, (String) c0390h.f3723a.f2208c);
            for (Z0.h hVar : singletonList) {
                String L3 = c0390h.f3723a.L(hVar);
                y3.d();
                C0659g.w((C0659g) y3.f4420b, L3);
            }
            ArrayList arrayList = new ArrayList();
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            C0396n c0396n = c0390h.f3725c;
            Y1.d0 d0Var = n1.C.f5471a;
            if (d0Var == null) {
                synchronized (n1.C.class) {
                    try {
                        d0Var = n1.C.f5471a;
                        if (d0Var == null) {
                            E1.b c3 = Y1.d0.c();
                            c3.d = Y1.c0.f2455b;
                            c3.f506g = Y1.d0.b("google.firestore.v1.Firestore", "BatchGetDocuments");
                            c3.f503a = true;
                            C0659g x3 = C0659g.x();
                            C0503x c0503x = AbstractC0562c.f4792a;
                            c3.f504b = new C0561b(x3);
                            c3.f505c = new C0561b(C0661h.v());
                            Y1.d0 i3 = c3.i();
                            n1.C.f5471a = i3;
                            d0Var = i3;
                        }
                    } finally {
                    }
                }
            }
            L1.m mVar = new L1.m(c0390h, arrayList, singletonList, taskCompletionSource);
            D1.d dVar = c0396n.d;
            ((Task) dVar.f371a).continueWithTask(((C0514f) dVar.f372b).f4647a, new A1.g(16, dVar, d0Var)).addOnCompleteListener(c0396n.f3747a.f4647a, new E(c0396n, mVar, (C0659g) y3.b(), 4));
            continueWithTask = taskCompletionSource.getTask().continueWithTask(d1.m.f4666b, new R1.d(j3, 7));
        }
        return continueWithTask.continueWith(d1.m.f4666b, new R1.d(this, 3));
    }

    public final void c(C0116n c0116n, Map map, d0 d0Var) {
        W0.L v3;
        FirebaseFirestore firebaseFirestore = this.f1655b;
        firebaseFirestore.k(c0116n);
        AbstractC0644a.j(map, "Provided data must not be null.");
        AbstractC0644a.j(d0Var, "Provided options must not be null.");
        boolean z3 = d0Var.f1645a;
        d0.j jVar = firebaseFirestore.f4392h;
        if (z3) {
            v3 = jVar.t(map, d0Var.f1646b);
        } else {
            v3 = jVar.v(map);
        }
        W0.J j3 = this.f1654a;
        Z0.h hVar = c0116n.f1670a;
        List singletonList = Collections.singletonList(v3.a(hVar, j3.a(hVar)));
        AbstractC0708h.B("A transaction object cannot be used after its update callback has been invoked.", !j3.d, new Object[0]);
        j3.f1814c.addAll(singletonList);
        j3.f1816f.add(hVar);
    }
}
