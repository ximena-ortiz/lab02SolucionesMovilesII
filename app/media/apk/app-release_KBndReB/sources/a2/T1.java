package a2;

import Y1.AbstractC0200e;
import Y1.C0196a;
import Y1.C0197b;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
/* loaded from: classes.dex */
public final class T1 extends AbstractC0200e {
    public final AbstractC0200e d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ U1 f2908e;

    public T1(U1 u12, AbstractC0200e abstractC0200e) {
        this.f2908e = u12;
        this.d = abstractC0200e;
    }

    @Override // Y1.AbstractC0200e
    public final void o(Y1.m0 m0Var) {
        this.d.o(m0Var);
        this.f2908e.f2971c.execute(new G1.b(this, 9));
    }

    @Override // Y1.AbstractC0200e
    public final void p(Y1.g0 g0Var) {
        C0196a c0196a = U1.d;
        C0197b c0197b = g0Var.f2483b;
        if (c0197b.f2442a.get(c0196a) == null) {
            Collections.emptyList();
            C0197b c0197b2 = C0197b.f2441b;
            c0197b.getClass();
            S1 s12 = new S1(this.f2908e);
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(c0196a, s12);
            for (Map.Entry entry : c0197b.f2442a.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put((C0196a) entry.getKey(), entry.getValue());
                }
            }
            this.d.p(new Y1.g0(g0Var.f2482a, new C0197b(identityHashMap), g0Var.f2484c));
            return;
        }
        throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
    }
}
