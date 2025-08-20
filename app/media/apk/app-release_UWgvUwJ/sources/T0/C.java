package T0;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;
import d1.C0514f;
/* loaded from: classes.dex */
public final /* synthetic */ class C implements d1.o, Continuation {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirebaseFirestore f1580a;

    public /* synthetic */ C(FirebaseFirestore firebaseFirestore) {
        this.f1580a = firebaseFirestore;
    }

    @Override // d1.o
    public Object apply(Object obj) {
        W0.s sVar;
        FirebaseFirestore firebaseFirestore = this.f1580a;
        C0514f c0514f = (C0514f) obj;
        synchronized (firebaseFirestore.f4395k) {
            Z0.f fVar = firebaseFirestore.f4388c;
            String str = firebaseFirestore.d;
            J j3 = firebaseFirestore.f4394j;
            sVar = new W0.s(firebaseFirestore.f4387b, new E0.f(fVar, str, j3.f1605a, j3.f1606b), firebaseFirestore.f4389e, firebaseFirestore.f4390f, c0514f, firebaseFirestore.f4396l, (W0.y) firebaseFirestore.f4386a.apply(j3));
        }
        return sVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        FirebaseFirestore firebaseFirestore = this.f1580a;
        firebaseFirestore.getClass();
        W0.C c3 = (W0.C) task.getResult();
        if (c3 != null) {
            return new Y(c3, firebaseFirestore);
        }
        return null;
    }
}
