package U0;

import L1.m;
import M0.C0066p;
import Y0.C;
import Y0.C0186m;
import Y0.x;
import a1.C0231i;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import d1.p;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final /* synthetic */ class c implements Continuation, p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1723a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1724b;

    public /* synthetic */ c(Object obj, int i3) {
        this.f1724b = obj;
        this.f1723a = i3;
    }

    @Override // d1.p
    public Object get() {
        boolean z3;
        C0186m c0186m = (C0186m) this.f1724b;
        x xVar = c0186m.f2355c;
        int i3 = this.f1723a;
        C0231i j3 = xVar.j(i3);
        if (j3 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Attempt to reject nonexistent batch!", z3, new Object[0]);
        c0186m.f2355c.f(j3);
        c0186m.f2355c.b();
        c0186m.d.h(i3);
        m mVar = c0186m.f2357f;
        mVar.v(((C) mVar.f881b).D(j3.b()));
        return c0186m.f2357f.j(j3.b());
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Task forException;
        d dVar = (d) this.f1724b;
        int i3 = this.f1723a;
        synchronized (dVar) {
            try {
                if (i3 != dVar.f1728m) {
                    AbstractC0832d.s(1, "FirebaseAuthCredentialsProvider", "getToken aborted due to token change", new Object[0]);
                    forException = dVar.P();
                } else if (task.isSuccessful()) {
                    forException = Tasks.forResult(((C0066p) task.getResult()).f1021a);
                } else {
                    forException = Tasks.forException(task.getException());
                }
            } finally {
            }
        }
        return forException;
    }
}
