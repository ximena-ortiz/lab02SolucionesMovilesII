package B2;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k2.C0602e;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
/* renamed from: B2.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0021l extends L implements InterfaceC0020k, n2.d, H0 {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f145f = AtomicIntegerFieldUpdater.newUpdater(C0021l.class, "_decisionAndIndex");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f146i = AtomicReferenceFieldUpdater.newUpdater(C0021l.class, Object.class, "_state");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f147j = AtomicReferenceFieldUpdater.newUpdater(C0021l.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;
    public final InterfaceC0625d d;

    /* renamed from: e  reason: collision with root package name */
    public final InterfaceC0630i f148e;

    public C0021l(int i3, InterfaceC0625d interfaceC0625d) {
        super(i3);
        this.d = interfaceC0625d;
        this.f148e = interfaceC0625d.getContext();
        this._decisionAndIndex = 536870911;
        this._state = C0004b.f117a;
    }

    public static Object C(v0 v0Var, Object obj, int i3, u2.l lVar) {
        AbstractC0019j abstractC0019j;
        if (!(obj instanceof C0029u) && E.m(i3)) {
            if (lVar != null || (v0Var instanceof AbstractC0019j)) {
                if (v0Var instanceof AbstractC0019j) {
                    abstractC0019j = (AbstractC0019j) v0Var;
                } else {
                    abstractC0019j = null;
                }
                return new C0028t(obj, abstractC0019j, lVar, (CancellationException) null, 16);
            }
            return obj;
        }
        return obj;
    }

    public static void x(v0 v0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + v0Var + ", already has " + obj).toString());
    }

    public final void A(Object obj, int i3, u2.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f146i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof v0) {
                Object C3 = C((v0) obj2, obj, i3, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, C3)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!w()) {
                    o();
                }
                p(i3);
                return;
            }
            if (obj2 instanceof C0022m) {
                C0022m c0022m = (C0022m) obj2;
                c0022m.getClass();
                if (C0022m.f152c.compareAndSet(c0022m, 0, 1)) {
                    if (lVar != null) {
                        l(lVar, c0022m.f172a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final void B(A a3) {
        G2.h hVar;
        A a4;
        int i3;
        j2.i iVar = j2.i.f5311a;
        InterfaceC0625d interfaceC0625d = this.d;
        if (interfaceC0625d instanceof G2.h) {
            hVar = (G2.h) interfaceC0625d;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            a4 = hVar.d;
        } else {
            a4 = null;
        }
        if (a4 == a3) {
            i3 = 4;
        } else {
            i3 = this.f97c;
        }
        A(iVar, i3, null);
    }

    public final E0.d D(Object obj, u2.l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f146i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj2 instanceof v0;
            E0.d dVar = E.f81a;
            if (z3) {
                Object C3 = C((v0) obj2, obj, this.f97c, lVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, C3)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!w()) {
                    o();
                }
                return dVar;
            }
            boolean z4 = obj2 instanceof C0028t;
            return null;
        }
    }

    @Override // B2.InterfaceC0020k
    public final void a(Object obj, u2.l lVar) {
        A(obj, this.f97c, lVar);
    }

    @Override // B2.InterfaceC0020k
    public final E0.d b(Object obj, u2.l lVar) {
        return D(obj, lVar);
    }

    @Override // B2.H0
    public final void c(G2.u uVar, int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        do {
            atomicIntegerFieldUpdater = f145f;
            i4 = atomicIntegerFieldUpdater.get(this);
            if ((i4 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, ((i4 >> 29) << 29) + i3));
        v(uVar);
    }

    @Override // B2.L
    public final void d(Object obj, CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f146i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof v0)) {
                if (obj2 instanceof C0029u) {
                    return;
                }
                if (obj2 instanceof C0028t) {
                    C0028t c0028t = (C0028t) obj2;
                    if (c0028t.f170e == null) {
                        C0028t a3 = C0028t.a(c0028t, null, cancellationException, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a3)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj2) {
                                break;
                            }
                        }
                        AbstractC0019j abstractC0019j = c0028t.f168b;
                        if (abstractC0019j != null) {
                            k(abstractC0019j, cancellationException);
                        }
                        u2.l lVar = c0028t.f169c;
                        if (lVar != null) {
                            l(lVar, cancellationException);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once");
                }
                C0028t c0028t2 = new C0028t(obj2, (AbstractC0019j) null, (u2.l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0028t2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            throw new IllegalStateException("Not completed");
        }
    }

    @Override // B2.InterfaceC0020k
    public final void e(Object obj) {
        p(this.f97c);
    }

    @Override // B2.L
    public final InterfaceC0625d f() {
        return this.d;
    }

    @Override // B2.L
    public final Throwable g(Object obj) {
        Throwable g3 = super.g(obj);
        if (g3 == null) {
            return null;
        }
        return g3;
    }

    @Override // n2.d
    public final n2.d getCallerFrame() {
        InterfaceC0625d interfaceC0625d = this.d;
        if (interfaceC0625d instanceof n2.d) {
            return (n2.d) interfaceC0625d;
        }
        return null;
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return this.f148e;
    }

    @Override // B2.L
    public final Object h(Object obj) {
        if (obj instanceof C0028t) {
            return ((C0028t) obj).f167a;
        }
        return obj;
    }

    @Override // B2.L
    public final Object j() {
        return f146i.get(this);
    }

    public final void k(AbstractC0019j abstractC0019j, Throwable th) {
        try {
            abstractC0019j.a(th);
        } catch (Throwable th2) {
            E.k(this.f148e, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(u2.l lVar, Throwable th) {
        try {
            lVar.invoke(th);
        } catch (Throwable th2) {
            E.k(this.f148e, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(G2.u uVar, Throwable th) {
        InterfaceC0630i interfaceC0630i = this.f148e;
        int i3 = f145f.get(this) & 536870911;
        if (i3 != 536870911) {
            try {
                uVar.g(i3, interfaceC0630i);
                return;
            } catch (Throwable th2) {
                E.k(interfaceC0630i, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
    }

    public final boolean n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f146i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = false;
            if (!(obj instanceof v0)) {
                return false;
            }
            if ((obj instanceof AbstractC0019j) || (obj instanceof G2.u)) {
                z3 = true;
            }
            C0022m c0022m = new C0022m(this, th, z3);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0022m)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            v0 v0Var = (v0) obj;
            if (v0Var instanceof AbstractC0019j) {
                k((AbstractC0019j) obj, th);
            } else if (v0Var instanceof G2.u) {
                m((G2.u) obj, th);
            }
            if (!w()) {
                o();
            }
            p(this.f97c);
            return true;
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f147j;
        O o3 = (O) atomicReferenceFieldUpdater.get(this);
        if (o3 == null) {
            return;
        }
        o3.a();
        atomicReferenceFieldUpdater.set(this, u0.f173a);
    }

    public final void p(int i3) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i4;
        boolean z3;
        do {
            atomicIntegerFieldUpdater = f145f;
            i4 = atomicIntegerFieldUpdater.get(this);
            int i5 = i4 >> 29;
            if (i5 != 0) {
                if (i5 == 1) {
                    if (i3 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    InterfaceC0625d interfaceC0625d = this.d;
                    if (!z3 && (interfaceC0625d instanceof G2.h) && E.m(i3) == E.m(this.f97c)) {
                        A a3 = ((G2.h) interfaceC0625d).d;
                        InterfaceC0630i context = ((G2.h) interfaceC0625d).f648e.getContext();
                        if (a3.f()) {
                            a3.e(context, this);
                            return;
                        }
                        X a4 = B0.a();
                        if (a4.f112c >= 4294967296L) {
                            C0602e c0602e = a4.f113e;
                            if (c0602e == null) {
                                c0602e = new C0602e();
                                a4.f113e = c0602e;
                            }
                            c0602e.addLast(this);
                            return;
                        }
                        a4.i(true);
                        try {
                            E.s(this, interfaceC0625d, true);
                            do {
                            } while (a4.j());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                    E.s(this, interfaceC0625d, z3);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i4, 1073741824 + (536870911 & i4)));
    }

    public Throwable q(r0 r0Var) {
        return r0Var.getCancellationException();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        boolean w3 = w();
        do {
            atomicIntegerFieldUpdater = f145f;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 == 2) {
                    if (w3) {
                        z();
                    }
                    Object obj = f146i.get(this);
                    if (!(obj instanceof C0029u)) {
                        if (E.m(this.f97c)) {
                            InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) this.f148e.get(B.f77b);
                            if (interfaceC0011e0 != null && !interfaceC0011e0.isActive()) {
                                CancellationException cancellationException = interfaceC0011e0.getCancellationException();
                                d(obj, cancellationException);
                                throw cancellationException;
                            }
                        }
                        return h(obj);
                    }
                    throw ((C0029u) obj).f172a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 536870912 + (536870911 & i3)));
        if (((O) f147j.get(this)) == null) {
            t();
        }
        if (w3) {
            z();
        }
        return EnumC0635a.f5431a;
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        Throwable a3 = j2.f.a(obj);
        if (a3 != null) {
            obj = new C0029u(a3, false);
        }
        A(obj, this.f97c, null);
    }

    public final void s() {
        O t2 = t();
        if (t2 != null && !(f146i.get(this) instanceof v0)) {
            t2.a();
            f147j.set(this, u0.f173a);
        }
    }

    public final O t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) this.f148e.get(B.f77b);
        if (interfaceC0011e0 == null) {
            return null;
        }
        O l3 = E.l(interfaceC0011e0, true, new C0023n(this), 2);
        do {
            atomicReferenceFieldUpdater = f147j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, l3)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return l3;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(y());
        sb.append('(');
        sb.append(E.t(this.d));
        sb.append("){");
        Object obj = f146i.get(this);
        if (obj instanceof v0) {
            str = "Active";
        } else if (obj instanceof C0022m) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(E.i(this));
        return sb.toString();
    }

    public final void u(u2.l lVar) {
        AbstractC0019j c0018i;
        if (lVar instanceof AbstractC0019j) {
            c0018i = (AbstractC0019j) lVar;
        } else {
            c0018i = new C0018i(lVar, 2);
        }
        v(c0018i);
    }

    public final void v(v0 v0Var) {
        boolean z3;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f146i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0004b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, v0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if (obj instanceof AbstractC0019j) {
                z3 = true;
            } else {
                z3 = obj instanceof G2.u;
            }
            Throwable th = null;
            if (!z3) {
                if (obj instanceof C0029u) {
                    C0029u c0029u = (C0029u) obj;
                    c0029u.getClass();
                    if (C0029u.f171b.compareAndSet(c0029u, 0, 1)) {
                        if (obj instanceof C0022m) {
                            if (!(obj instanceof C0029u)) {
                                c0029u = null;
                            }
                            if (c0029u != null) {
                                th = c0029u.f172a;
                            }
                            if (v0Var instanceof AbstractC0019j) {
                                k((AbstractC0019j) v0Var, th);
                                return;
                            }
                            kotlin.jvm.internal.i.c(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m((G2.u) v0Var, th);
                            return;
                        }
                        return;
                    }
                    x(v0Var, obj);
                    throw null;
                } else if (obj instanceof C0028t) {
                    C0028t c0028t = (C0028t) obj;
                    if (c0028t.f168b == null) {
                        if (v0Var instanceof G2.u) {
                            return;
                        }
                        kotlin.jvm.internal.i.c(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                        AbstractC0019j abstractC0019j = (AbstractC0019j) v0Var;
                        Throwable th2 = c0028t.f170e;
                        if (th2 != null) {
                            k(abstractC0019j, th2);
                            return;
                        }
                        C0028t a3 = C0028t.a(c0028t, abstractC0019j, null, 29);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a3)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        return;
                    }
                    x(v0Var, obj);
                    throw null;
                } else if (v0Var instanceof G2.u) {
                    return;
                } else {
                    kotlin.jvm.internal.i.c(v0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    C0028t c0028t2 = new C0028t(obj, (AbstractC0019j) v0Var, (u2.l) null, (CancellationException) null, 28);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0028t2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    return;
                }
            }
            x(v0Var, obj);
            throw null;
        }
    }

    public final boolean w() {
        if (this.f97c == 2) {
            InterfaceC0625d interfaceC0625d = this.d;
            kotlin.jvm.internal.i.c(interfaceC0625d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (G2.h.f647j.get((G2.h) interfaceC0625d) != null) {
                return true;
            }
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        G2.h hVar;
        InterfaceC0625d interfaceC0625d = this.d;
        Throwable th = null;
        if (interfaceC0625d instanceof G2.h) {
            hVar = (G2.h) interfaceC0625d;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.h.f647j;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                E0.d dVar = G2.a.d;
                if (obj == dVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, this)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != dVar) {
                            break;
                        }
                    }
                    break loop0;
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                o();
                n(th);
            }
        }
    }
}
