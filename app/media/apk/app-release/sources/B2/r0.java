package B2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.C0623b;
import l2.C0631j;
import l2.InterfaceC0625d;
import l2.InterfaceC0628g;
import l2.InterfaceC0629h;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class r0 implements InterfaceC0011e0, InterfaceC0026q, w0 {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f165a = AtomicReferenceFieldUpdater.newUpdater(r0.class, Object.class, "_state");

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f166b = AtomicReferenceFieldUpdater.newUpdater(r0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public r0(boolean z3) {
        Q q3;
        if (z3) {
            q3 = E.f89j;
        } else {
            q3 = E.f88i;
        }
        this._state = q3;
    }

    public static C0025p E(G2.k kVar) {
        while (kVar.h()) {
            G2.k d = kVar.d();
            if (d == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.k.f657b;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (G2.k) obj;
                    if (!kVar.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = d;
            }
        }
        while (true) {
            kVar = kVar.g();
            if (!kVar.h()) {
                if (kVar instanceof C0025p) {
                    return (C0025p) kVar;
                }
                if (kVar instanceof t0) {
                    return null;
                }
            }
        }
    }

    public static String K(Object obj) {
        if (obj instanceof l0) {
            l0 l0Var = (l0) obj;
            if (l0Var.d()) {
                return "Cancelling";
            }
            if (!l0Var.e()) {
                return "Active";
            }
            return "Completing";
        } else if (obj instanceof InterfaceC0005b0) {
            if (((InterfaceC0005b0) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof C0029u) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    public static CancellationException L(r0 r0Var, Throwable th) {
        CancellationException cancellationException;
        r0Var.getClass();
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        } else {
            cancellationException = null;
        }
        if (cancellationException == null) {
            return new C0013f0(r0Var.m(), th, r0Var);
        }
        return cancellationException;
    }

    public boolean A() {
        return false;
    }

    public final boolean B(Object obj) {
        Object M;
        do {
            M = M(w(), obj);
            if (M == E.d) {
                return false;
            }
            if (M == E.f84e) {
                return true;
            }
        } while (M == E.f85f);
        g(M);
        return true;
    }

    public final Object C(Object obj) {
        Object M;
        C0029u c0029u;
        do {
            M = M(w(), obj);
            if (M == E.d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0029u) {
                    c0029u = (C0029u) obj;
                } else {
                    c0029u = null;
                }
                if (c0029u != null) {
                    th = c0029u.f172a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (M == E.f85f);
        return M;
    }

    public String D() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Throwable, B2.w] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r6v0, types: [B2.r0, java.lang.Object] */
    public final void F(t0 t0Var, Throwable th) {
        Object f3 = t0Var.f();
        kotlin.jvm.internal.i.c(f3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        G2.k kVar = (G2.k) f3;
        ?? r12 = 0;
        while (!kVar.equals(t0Var)) {
            if (kVar instanceof AbstractC0015g0) {
                i0 i0Var = (i0) kVar;
                try {
                    i0Var.j(th);
                } catch (Throwable th2) {
                    if (r12 != 0) {
                        AbstractC0708h.a(r12, th2);
                    } else {
                        r12 = new RuntimeException("Exception in completion handler " + i0Var + " for " + ((Object) this), th2);
                    }
                }
            }
            kVar = kVar.g();
            r12 = r12;
        }
        if (r12 != 0) {
            y(r12);
        }
        l(th);
    }

    public final void I(i0 i0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        G2.k kVar = new G2.k();
        i0Var.getClass();
        G2.k.f657b.lazySet(kVar, i0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = G2.k.f656a;
        atomicReferenceFieldUpdater2.lazySet(kVar, i0Var);
        loop0: while (true) {
            if (i0Var.f() == i0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(i0Var, i0Var, kVar)) {
                    if (atomicReferenceFieldUpdater2.get(i0Var) != i0Var) {
                        break;
                    }
                }
                kVar.e(i0Var);
                break loop0;
            }
            break;
        }
        G2.k g3 = i0Var.g();
        do {
            atomicReferenceFieldUpdater = f165a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, i0Var, g3)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == i0Var);
    }

    public final int J(Object obj) {
        boolean z3 = obj instanceof Q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f165a;
        if (z3) {
            if (((Q) obj).f103a) {
                return 0;
            }
            Q q3 = E.f89j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, q3)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        } else if (!(obj instanceof C0003a0)) {
            return 0;
        } else {
            t0 t0Var = ((C0003a0) obj).f116a;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, t0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
    }

    public final Object M(Object obj, Object obj2) {
        C0007c0 c0007c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        l0 l0Var;
        C0029u c0029u;
        C0025p c0025p;
        if (!(obj instanceof InterfaceC0005b0)) {
            return E.d;
        }
        if (((obj instanceof Q) || (obj instanceof i0)) && !(obj instanceof C0025p) && !(obj2 instanceof C0029u)) {
            InterfaceC0005b0 interfaceC0005b0 = (InterfaceC0005b0) obj;
            if (obj2 instanceof InterfaceC0005b0) {
                c0007c0 = new C0007c0((InterfaceC0005b0) obj2);
            } else {
                c0007c0 = obj2;
            }
            do {
                atomicReferenceFieldUpdater = f165a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0005b0, c0007c0)) {
                    G(obj2);
                    o(interfaceC0005b0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0005b0);
            return E.f85f;
        }
        InterfaceC0005b0 interfaceC0005b02 = (InterfaceC0005b0) obj;
        t0 v3 = v(interfaceC0005b02);
        if (v3 == null) {
            return E.f85f;
        }
        C0025p c0025p2 = null;
        if (interfaceC0005b02 instanceof l0) {
            l0Var = (l0) interfaceC0005b02;
        } else {
            l0Var = null;
        }
        if (l0Var == null) {
            l0Var = new l0(v3, null);
        }
        synchronized (l0Var) {
            if (l0Var.e()) {
                return E.d;
            }
            l0.f149b.set(l0Var, 1);
            if (l0Var != interfaceC0005b02) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f165a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC0005b02, l0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC0005b02) {
                        return E.f85f;
                    }
                }
            }
            boolean d = l0Var.d();
            if (obj2 instanceof C0029u) {
                c0029u = (C0029u) obj2;
            } else {
                c0029u = null;
            }
            if (c0029u != null) {
                l0Var.a(c0029u.f172a);
            }
            Throwable b3 = l0Var.b();
            if (d) {
                b3 = null;
            }
            if (b3 != null) {
                F(v3, b3);
            }
            if (interfaceC0005b02 instanceof C0025p) {
                c0025p = (C0025p) interfaceC0005b02;
            } else {
                c0025p = null;
            }
            if (c0025p == null) {
                t0 c3 = interfaceC0005b02.c();
                if (c3 != null) {
                    c0025p2 = E(c3);
                }
            } else {
                c0025p2 = c0025p;
            }
            if (c0025p2 != null) {
                while (E.l(c0025p2.f162e, false, new k0(this, l0Var, c0025p2, obj2), 1) == u0.f173a) {
                    c0025p2 = E(c0025p2);
                    if (c0025p2 == null) {
                        return q(l0Var, obj2);
                    }
                }
                return E.f84e;
            }
            return q(l0Var, obj2);
        }
    }

    @Override // B2.InterfaceC0011e0
    public final InterfaceC0024o attachChild(InterfaceC0026q interfaceC0026q) {
        O l3 = E.l(this, true, new C0025p(interfaceC0026q), 2);
        kotlin.jvm.internal.i.c(l3, "null cannot be cast to non-null type kotlinx.coroutines.ChildHandle");
        return (InterfaceC0024o) l3;
    }

    @Override // B2.InterfaceC0011e0
    public void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C0013f0(m(), null, this);
        }
        k(cancellationException);
    }

    public final boolean f(InterfaceC0005b0 interfaceC0005b0, t0 t0Var, i0 i0Var) {
        boolean z3;
        m0 m0Var = new m0(i0Var, this, interfaceC0005b0);
        do {
            G2.k d = t0Var.d();
            if (d == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.k.f657b;
                Object obj = atomicReferenceFieldUpdater.get(t0Var);
                while (true) {
                    d = (G2.k) obj;
                    if (!d.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(d);
                }
            }
            G2.k.f657b.lazySet(i0Var, d);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = G2.k.f656a;
            atomicReferenceFieldUpdater2.lazySet(i0Var, t0Var);
            m0Var.f154c = t0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(d, t0Var, m0Var)) {
                    if (m0Var.a(d) == null) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                } else if (atomicReferenceFieldUpdater2.get(d) != t0Var) {
                    z3 = false;
                    break;
                }
            }
            if (z3) {
                return true;
            }
        } while (!z3);
        return false;
    }

    @Override // l2.InterfaceC0630i
    public final Object fold(Object obj, u2.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0628g get(InterfaceC0629h interfaceC0629h) {
        return AbstractC0708h.s(this, interfaceC0629h);
    }

    @Override // B2.InterfaceC0011e0
    public final CancellationException getCancellationException() {
        Object w3 = w();
        CancellationException cancellationException = null;
        if (w3 instanceof l0) {
            Throwable b3 = ((l0) w3).b();
            if (b3 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (b3 instanceof CancellationException) {
                    cancellationException = (CancellationException) b3;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = m();
                    }
                    return new C0013f0(concat, b3, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        } else if (!(w3 instanceof InterfaceC0005b0)) {
            if (w3 instanceof C0029u) {
                return L(this, ((C0029u) w3).f172a);
            }
            return new C0013f0(getClass().getSimpleName().concat(" has completed normally"), null, this);
        } else {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
    }

    @Override // B2.InterfaceC0011e0
    public final z2.b getChildren() {
        return new z2.e(new n0(this, null), 0);
    }

    public Object getCompleted() {
        return r();
    }

    public final Throwable getCompletionExceptionOrNull() {
        C0029u c0029u;
        Object w3 = w();
        if (!(w3 instanceof InterfaceC0005b0)) {
            if (w3 instanceof C0029u) {
                c0029u = (C0029u) w3;
            } else {
                c0029u = null;
            }
            if (c0029u == null) {
                return null;
            }
            return c0029u.f172a;
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    @Override // l2.InterfaceC0628g
    public final InterfaceC0629h getKey() {
        return B.f77b;
    }

    public void h(Object obj) {
        g(obj);
    }

    public final Object i(InterfaceC0625d interfaceC0625d) {
        Object w3;
        do {
            w3 = w();
            if (!(w3 instanceof InterfaceC0005b0)) {
                if (!(w3 instanceof C0029u)) {
                    return E.u(w3);
                }
                throw ((C0029u) w3).f172a;
            }
        } while (J(w3) < 0);
        j0 j0Var = new j0(this, AbstractC0832d.t(interfaceC0625d));
        j0Var.s();
        j0Var.u(new C0018i(invokeOnCompletion(false, true, new P(j0Var, 2)), 1));
        Object r3 = j0Var.r();
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        return r3;
    }

    @Override // B2.InterfaceC0011e0
    public final O invokeOnCompletion(u2.l lVar) {
        return invokeOnCompletion(false, true, lVar);
    }

    @Override // B2.InterfaceC0011e0
    public boolean isActive() {
        Object w3 = w();
        if ((w3 instanceof InterfaceC0005b0) && ((InterfaceC0005b0) w3).isActive()) {
            return true;
        }
        return false;
    }

    public final boolean j(Object obj) {
        boolean z3;
        E0.d dVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        E0.d dVar2 = E.d;
        if (u()) {
            do {
                Object w3 = w();
                if ((w3 instanceof InterfaceC0005b0) && (!(w3 instanceof l0) || !((l0) w3).e())) {
                    dVar2 = M(w3, new C0029u(p(obj), false));
                } else {
                    dVar2 = E.d;
                    break;
                }
            } while (dVar2 == E.f85f);
            if (dVar2 == E.f84e) {
                return true;
            }
        }
        if (dVar2 == E.d) {
            Throwable th = null;
            Throwable th2 = null;
            loop1: while (true) {
                Object w4 = w();
                if (w4 instanceof l0) {
                    synchronized (w4) {
                        try {
                            l0 l0Var = (l0) w4;
                            l0Var.getClass();
                            if (l0.d.get(l0Var) == E.f87h) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                dVar = E.f86g;
                            } else {
                                boolean d = ((l0) w4).d();
                                if (th2 == null) {
                                    th2 = p(obj);
                                }
                                ((l0) w4).a(th2);
                                Throwable b3 = ((l0) w4).b();
                                if (!d) {
                                    th = b3;
                                }
                                if (th != null) {
                                    F(((l0) w4).f151a, th);
                                }
                                dVar = E.d;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } else if (w4 instanceof InterfaceC0005b0) {
                    if (th2 == null) {
                        th2 = p(obj);
                    }
                    InterfaceC0005b0 interfaceC0005b0 = (InterfaceC0005b0) w4;
                    if (interfaceC0005b0.isActive()) {
                        t0 v3 = v(interfaceC0005b0);
                        if (v3 == null) {
                            continue;
                        } else {
                            l0 l0Var2 = new l0(v3, th2);
                            do {
                                atomicReferenceFieldUpdater = f165a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0005b0, l0Var2)) {
                                    F(v3, th2);
                                    dVar = E.d;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0005b0);
                        }
                    } else {
                        Object M = M(w4, new C0029u(th2, false));
                        if (M != E.d) {
                            if (M != E.f85f) {
                                dVar2 = M;
                                break;
                            }
                        } else {
                            throw new IllegalStateException(("Cannot happen in " + w4).toString());
                        }
                    }
                } else {
                    dVar = E.f86g;
                    break;
                }
            }
            dVar2 = dVar;
        }
        if (dVar2 != E.d && dVar2 != E.f84e) {
            if (dVar2 == E.f86g) {
                return false;
            }
            g(dVar2);
        }
        return true;
    }

    @Override // B2.InterfaceC0011e0
    public final Object join(InterfaceC0625d interfaceC0625d) {
        Object w3;
        j2.i iVar;
        do {
            w3 = w();
            boolean z3 = w3 instanceof InterfaceC0005b0;
            iVar = j2.i.f5311a;
            if (!z3) {
                InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) interfaceC0625d.getContext().get(B.f77b);
                if (interfaceC0011e0 != null && !interfaceC0011e0.isActive()) {
                    throw interfaceC0011e0.getCancellationException();
                }
                return iVar;
            }
        } while (J(w3) < 0);
        C0021l c0021l = new C0021l(1, AbstractC0832d.t(interfaceC0625d));
        c0021l.s();
        c0021l.u(new C0018i(invokeOnCompletion(false, true, new P(c0021l, 3)), 1));
        Object r3 = c0021l.r();
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        if (r3 != enumC0635a) {
            r3 = iVar;
        }
        if (r3 == enumC0635a) {
            return r3;
        }
        return iVar;
    }

    public void k(CancellationException cancellationException) {
        j(cancellationException);
    }

    public final boolean l(Throwable th) {
        if (A()) {
            return true;
        }
        boolean z3 = th instanceof CancellationException;
        InterfaceC0024o interfaceC0024o = (InterfaceC0024o) f166b.get(this);
        if (interfaceC0024o != null && interfaceC0024o != u0.f173a) {
            if (interfaceC0024o.b(th) || z3) {
                return true;
            }
            return false;
        }
        return z3;
    }

    public String m() {
        return "Job was cancelled";
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i minusKey(InterfaceC0629h interfaceC0629h) {
        return AbstractC0708h.E(this, interfaceC0629h);
    }

    public boolean n(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        if (j(th) && t()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [B2.w, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Throwable, B2.w] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [B2.r0, java.lang.Object] */
    public final void o(InterfaceC0005b0 interfaceC0005b0, Object obj) {
        C0029u c0029u;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f166b;
        InterfaceC0024o interfaceC0024o = (InterfaceC0024o) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0024o != null) {
            interfaceC0024o.a();
            atomicReferenceFieldUpdater.set(this, u0.f173a);
        }
        ?? r12 = 0;
        if (obj instanceof C0029u) {
            c0029u = (C0029u) obj;
        } else {
            c0029u = null;
        }
        if (c0029u != null) {
            th = c0029u.f172a;
        } else {
            th = null;
        }
        if (interfaceC0005b0 instanceof i0) {
            try {
                ((i0) interfaceC0005b0).j(th);
                return;
            } catch (Throwable th2) {
                y(new RuntimeException("Exception in completion handler " + interfaceC0005b0 + " for " + ((Object) this), th2));
                return;
            }
        }
        t0 c3 = interfaceC0005b0.c();
        if (c3 != null) {
            Object f3 = c3.f();
            kotlin.jvm.internal.i.c(f3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            G2.k kVar = (G2.k) f3;
            while (!kVar.equals(c3)) {
                if (kVar instanceof i0) {
                    i0 i0Var = (i0) kVar;
                    try {
                        i0Var.j(th);
                    } catch (Throwable th3) {
                        if (r12 != 0) {
                            AbstractC0708h.a(r12, th3);
                        } else {
                            r12 = new RuntimeException("Exception in completion handler " + i0Var + " for " + ((Object) this), th3);
                        }
                    }
                }
                kVar = kVar.g();
                r12 = r12;
            }
            if (r12 != 0) {
                y(r12);
            }
        }
    }

    public final Throwable p(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        r0 r0Var = (r0) ((w0) obj);
        Object w3 = r0Var.w();
        CancellationException cancellationException = null;
        if (w3 instanceof l0) {
            th = ((l0) w3).b();
        } else if (w3 instanceof C0029u) {
            th = ((C0029u) w3).f172a;
        } else if (!(w3 instanceof InterfaceC0005b0)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + w3).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = th;
        }
        if (cancellationException == null) {
            cancellationException = new C0013f0("Parent job is ".concat(K(w3)), th, r0Var);
        }
        return cancellationException;
    }

    @Override // l2.InterfaceC0630i
    public final InterfaceC0630i plus(InterfaceC0630i context) {
        kotlin.jvm.internal.i.e(context, "context");
        if (context == C0631j.f5426a) {
            return this;
        }
        return (InterfaceC0630i) context.fold(this, C0623b.f5421c);
    }

    public final Object q(l0 l0Var, Object obj) {
        C0029u c0029u;
        Throwable s2;
        Object obj2;
        Throwable th = null;
        if (obj instanceof C0029u) {
            c0029u = (C0029u) obj;
        } else {
            c0029u = null;
        }
        if (c0029u != null) {
            th = c0029u.f172a;
        }
        synchronized (l0Var) {
            l0Var.d();
            ArrayList<Throwable> f3 = l0Var.f(th);
            s2 = s(l0Var, f3);
            if (s2 != null && f3.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f3.size()));
                for (Throwable th2 : f3) {
                    if (th2 != s2 && th2 != s2 && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        AbstractC0708h.a(s2, th2);
                    }
                }
            }
        }
        if (s2 != null && s2 != th) {
            obj = new C0029u(s2, false);
        }
        if (s2 != null && (l(s2) || x(s2))) {
            kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0029u.f171b.compareAndSet((C0029u) obj, 0, 1);
        }
        G(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f165a;
        if (obj instanceof InterfaceC0005b0) {
            obj2 = new C0007c0((InterfaceC0005b0) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, l0Var, obj2) && atomicReferenceFieldUpdater.get(this) == l0Var) {
        }
        o(l0Var, obj);
        return obj;
    }

    public final Object r() {
        Object w3 = w();
        if (!(w3 instanceof InterfaceC0005b0)) {
            if (!(w3 instanceof C0029u)) {
                return E.u(w3);
            }
            throw ((C0029u) w3).f172a;
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    public final Throwable s(l0 l0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!l0Var.d()) {
                return null;
            }
            return new C0013f0(m(), null, this);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof C0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th3 = (Throwable) next;
                if (th3 != th2 && (th3 instanceof C0)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    @Override // B2.InterfaceC0011e0
    public final boolean start() {
        int J3;
        do {
            J3 = J(w());
            if (J3 == 0) {
                return false;
            }
        } while (J3 != 1);
        return true;
    }

    public boolean t() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(D() + '{' + K(w()) + '}');
        sb.append('@');
        sb.append(E.i(this));
        return sb.toString();
    }

    public boolean u() {
        return this instanceof C0027s;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [B2.t0, G2.k] */
    public final t0 v(InterfaceC0005b0 interfaceC0005b0) {
        t0 c3 = interfaceC0005b0.c();
        if (c3 == null) {
            if (interfaceC0005b0 instanceof Q) {
                return new G2.k();
            }
            if (interfaceC0005b0 instanceof i0) {
                I((i0) interfaceC0005b0);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + interfaceC0005b0).toString());
        }
        return c3;
    }

    public final Object w() {
        while (true) {
            Object obj = f165a.get(this);
            if (!(obj instanceof G2.q)) {
                return obj;
            }
            ((G2.q) obj).a(this);
        }
    }

    public boolean x(Throwable th) {
        return false;
    }

    public final void z(InterfaceC0011e0 interfaceC0011e0) {
        u0 u0Var = u0.f173a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f166b;
        if (interfaceC0011e0 == null) {
            atomicReferenceFieldUpdater.set(this, u0Var);
            return;
        }
        interfaceC0011e0.start();
        InterfaceC0024o attachChild = interfaceC0011e0.attachChild(this);
        atomicReferenceFieldUpdater.set(this, attachChild);
        if (!(w() instanceof InterfaceC0005b0)) {
            attachChild.a();
            atomicReferenceFieldUpdater.set(this, u0Var);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [B2.t0, G2.k] */
    @Override // B2.InterfaceC0011e0
    public final O invokeOnCompletion(boolean z3, boolean z4, u2.l lVar) {
        i0 i0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable th;
        if (z3) {
            i0Var = lVar instanceof AbstractC0015g0 ? (AbstractC0015g0) lVar : null;
            if (i0Var == null) {
                i0Var = new C0009d0(lVar);
            }
        } else {
            i0Var = lVar instanceof i0 ? (i0) lVar : null;
            if (i0Var == null) {
                i0Var = new P(lVar, 1);
            }
        }
        i0Var.d = this;
        while (true) {
            Object w3 = w();
            if (w3 instanceof Q) {
                Q q3 = (Q) w3;
                if (q3.f103a) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f165a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, w3, i0Var)) {
                        if (atomicReferenceFieldUpdater2.get(this) != w3) {
                            break;
                        }
                    }
                    return i0Var;
                }
                ?? kVar = new G2.k();
                C0003a0 c0003a0 = q3.f103a ? kVar : new C0003a0(kVar);
                do {
                    atomicReferenceFieldUpdater = f165a;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, q3, c0003a0)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == q3);
            } else if (w3 instanceof InterfaceC0005b0) {
                t0 c3 = ((InterfaceC0005b0) w3).c();
                if (c3 == null) {
                    kotlin.jvm.internal.i.c(w3, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    I((i0) w3);
                } else {
                    O o3 = u0.f173a;
                    if (z3 && (w3 instanceof l0)) {
                        synchronized (w3) {
                            try {
                                th = ((l0) w3).b();
                                if (th != null) {
                                    if ((lVar instanceof C0025p) && !((l0) w3).e()) {
                                    }
                                }
                                if (f((InterfaceC0005b0) w3, c3, i0Var)) {
                                    if (th == null) {
                                        return i0Var;
                                    }
                                    o3 = i0Var;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } else {
                        th = null;
                    }
                    if (th != null) {
                        if (z4) {
                            lVar.invoke(th);
                        }
                        return o3;
                    } else if (f((InterfaceC0005b0) w3, c3, i0Var)) {
                        return i0Var;
                    }
                }
            } else {
                if (z4) {
                    C0029u c0029u = w3 instanceof C0029u ? (C0029u) w3 : null;
                    lVar.invoke(c0029u != null ? c0029u.f172a : null);
                }
                return u0.f173a;
            }
        }
    }

    public void H() {
    }

    public void G(Object obj) {
    }

    public void g(Object obj) {
    }

    public void y(C0031w c0031w) {
        throw c0031w;
    }
}
