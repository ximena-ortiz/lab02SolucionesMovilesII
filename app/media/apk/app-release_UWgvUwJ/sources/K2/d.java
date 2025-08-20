package K2;

import B2.C0021l;
import B2.E;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m2.EnumC0635a;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d extends h implements a {

    /* renamed from: g  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f809g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    public d(boolean z3) {
        super(z3 ? 1 : 0);
        E0.d dVar;
        if (z3) {
            dVar = null;
        } else {
            dVar = e.f810a;
        }
        this.owner = dVar;
    }

    public final Object c(n2.c cVar) {
        int i3;
        boolean z3;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f816f;
            int i4 = atomicIntegerFieldUpdater.get(this);
            if (i4 > 1) {
                do {
                    i3 = atomicIntegerFieldUpdater.get(this);
                    if (i3 > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1));
            } else if (i4 <= 0) {
                z3 = true;
                break;
            } else if (atomicIntegerFieldUpdater.compareAndSet(this, i4, i4 - 1)) {
                f809g.set(this, null);
                z3 = false;
                break;
            }
        }
        j2.i iVar = j2.i.f5311a;
        if (z3) {
            if (!z3) {
                if (!z3) {
                    throw new IllegalStateException("unexpected");
                }
                throw new IllegalStateException("This mutex is already locked by the specified owner: null".toString());
            }
            C0021l j3 = E.j(AbstractC0832d.t(cVar));
            try {
                a(new c(this, j3));
                Object r3 = j3.r();
                EnumC0635a enumC0635a = EnumC0635a.f5431a;
                if (r3 != enumC0635a) {
                    r3 = iVar;
                }
                if (r3 == enumC0635a) {
                    return r3;
                }
                return iVar;
            } catch (Throwable th) {
                j3.z();
                throw th;
            }
        }
        return iVar;
    }

    public final void d() {
        while (Math.max(h.f816f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f809g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            E0.d dVar = e.f810a;
            if (obj != dVar) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, dVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                b();
                return;
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(E.i(this));
        sb.append("[isLocked=");
        boolean z3 = false;
        if (Math.max(h.f816f.get(this), 0) == 0) {
            z3 = true;
        }
        sb.append(z3);
        sb.append(",owner=");
        sb.append(f809g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
