package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* loaded from: classes.dex */
public abstract class i0 extends G2.k implements O, InterfaceC0005b0, u2.l {
    public r0 d;

    @Override // B2.O
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        r0 i3 = i();
        while (true) {
            Object w3 = i3.w();
            if (w3 instanceof i0) {
                if (w3 == this) {
                    Q q3 = E.f89j;
                    do {
                        atomicReferenceFieldUpdater2 = r0.f165a;
                        if (atomicReferenceFieldUpdater2.compareAndSet(i3, w3, q3)) {
                            return;
                        }
                    } while (atomicReferenceFieldUpdater2.get(i3) == w3);
                } else {
                    return;
                }
            } else if (!(w3 instanceof InterfaceC0005b0) || ((InterfaceC0005b0) w3).c() == null) {
                return;
            } else {
                while (true) {
                    Object f3 = f();
                    if (f3 instanceof G2.r) {
                        G2.k kVar = ((G2.r) f3).f671a;
                        return;
                    } else if (f3 == this) {
                        G2.k kVar2 = (G2.k) f3;
                        return;
                    } else {
                        kotlin.jvm.internal.i.c(f3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        G2.k kVar3 = (G2.k) f3;
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = G2.k.f658c;
                        G2.r rVar = (G2.r) atomicReferenceFieldUpdater3.get(kVar3);
                        if (rVar == null) {
                            rVar = new G2.r(kVar3);
                            atomicReferenceFieldUpdater3.lazySet(kVar3, rVar);
                        }
                        do {
                            atomicReferenceFieldUpdater = G2.k.f656a;
                            if (atomicReferenceFieldUpdater.compareAndSet(this, f3, rVar)) {
                                kVar3.d();
                                return;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == f3);
                    }
                }
            }
        }
    }

    @Override // B2.InterfaceC0005b0
    public final t0 c() {
        return null;
    }

    public InterfaceC0011e0 getParent() {
        return i();
    }

    public final r0 i() {
        r0 r0Var = this.d;
        if (r0Var != null) {
            return r0Var;
        }
        kotlin.jvm.internal.i.g("job");
        throw null;
    }

    @Override // B2.InterfaceC0005b0
    public final boolean isActive() {
        return true;
    }

    public abstract void j(Throwable th);

    @Override // G2.k
    public final String toString() {
        return getClass().getSimpleName() + '@' + E.i(this) + "[job@" + E.i(i()) + ']';
    }
}
