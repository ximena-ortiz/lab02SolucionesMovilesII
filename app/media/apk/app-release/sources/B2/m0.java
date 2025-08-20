package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public final class m0 extends G2.b {

    /* renamed from: b  reason: collision with root package name */
    public final i0 f153b;

    /* renamed from: c  reason: collision with root package name */
    public t0 f154c;
    public final /* synthetic */ r0 d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ InterfaceC0005b0 f155e;

    public m0(i0 i0Var, r0 r0Var, InterfaceC0005b0 interfaceC0005b0) {
        this.d = r0Var;
        this.f155e = interfaceC0005b0;
        this.f153b = i0Var;
    }

    @Override // G2.b
    public final void b(Object obj, Object obj2) {
        boolean z3;
        InterfaceC0005b0 interfaceC0005b0;
        G2.k kVar = (G2.k) obj;
        if (obj2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        i0 i0Var = this.f153b;
        if (z3) {
            interfaceC0005b0 = i0Var;
        } else {
            interfaceC0005b0 = this.f154c;
        }
        if (interfaceC0005b0 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.k.f656a;
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar, this, interfaceC0005b0)) {
                if (atomicReferenceFieldUpdater.get(kVar) != this) {
                    return;
                }
            }
            if (z3) {
                t0 t0Var = this.f154c;
                kotlin.jvm.internal.i.b(t0Var);
                i0Var.e(t0Var);
            }
        }
    }

    @Override // G2.b
    public final E0.d c(Object obj) {
        G2.k kVar = (G2.k) obj;
        if (this.d.w() == this.f155e) {
            return null;
        }
        return G2.a.f638e;
    }
}
