package D2;

import B2.AbstractC0002a;
import B2.C0013f0;
import B2.C0029u;
import B2.E;
import B2.l0;
import B2.r0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class p extends AbstractC0002a implements q, f {
    public final b d;

    public p(InterfaceC0630i interfaceC0630i, b bVar) {
        super(interfaceC0630i, true);
        this.d = bVar;
    }

    @Override // B2.AbstractC0002a
    public final void N(Throwable th, boolean z3) {
        if (!this.d.e(th, false) && !z3) {
            E.k(this.f115c, th);
        }
    }

    @Override // B2.AbstractC0002a
    public final void O(Object obj) {
        j2.i iVar = (j2.i) obj;
        this.d.e(null, false);
    }

    public final void Q(o oVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        b bVar = this.d;
        bVar.getClass();
        do {
            atomicReferenceFieldUpdater = b.f405m;
            if (atomicReferenceFieldUpdater.compareAndSet(bVar, null, oVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(bVar) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(bVar);
            E0.d dVar = d.f424q;
            if (obj == dVar) {
                E0.d dVar2 = d.f425r;
                while (!atomicReferenceFieldUpdater.compareAndSet(bVar, dVar, dVar2)) {
                    if (atomicReferenceFieldUpdater.get(bVar) != dVar) {
                        break;
                    }
                }
                oVar.invoke(bVar.j());
                return;
            } else if (obj == d.f425r) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked");
            } else {
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        }
    }

    @Override // D2.s
    public final Object c(Object obj) {
        return this.d.c(obj);
    }

    @Override // B2.r0, B2.InterfaceC0011e0
    public final void cancel(CancellationException cancellationException) {
        Object w3 = w();
        if (!(w3 instanceof C0029u)) {
            if (!(w3 instanceof l0) || !((l0) w3).d()) {
                if (cancellationException == null) {
                    cancellationException = new C0013f0(m(), null, this);
                }
                k(cancellationException);
            }
        }
    }

    @Override // B2.r0
    public final void k(CancellationException cancellationException) {
        CancellationException L3 = r0.L(this, cancellationException);
        this.d.e(L3, true);
        j(L3);
    }
}
