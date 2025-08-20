package B2;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import k2.C0602e;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public abstract class W extends X implements J {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f109f = AtomicReferenceFieldUpdater.newUpdater(W.class, Object.class, "_queue");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f110i = AtomicReferenceFieldUpdater.newUpdater(W.class, Object.class, "_delayed");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f111j = AtomicIntegerFieldUpdater.newUpdater(W.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // B2.J
    public final void a(long j3, C0021l c0021l) {
        long j4 = 0;
        if (j3 > 0) {
            if (j3 >= 9223372036854L) {
                j4 = Long.MAX_VALUE;
            } else {
                j4 = 1000000 * j3;
            }
        }
        if (j4 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            S s2 = new S(this, j4 + nanoTime, c0021l);
            p(nanoTime, s2);
            c0021l.u(new C0018i(s2, 1));
        }
    }

    public O d(long j3, D0 d02, InterfaceC0630i interfaceC0630i) {
        return G.f94a.d(j3, d02, interfaceC0630i);
    }

    @Override // B2.A
    public final void e(InterfaceC0630i interfaceC0630i, Runnable runnable) {
        l(runnable);
    }

    public void l(Runnable runnable) {
        if (m(runnable)) {
            Thread h3 = h();
            if (Thread.currentThread() != h3) {
                LockSupport.unpark(h3);
                return;
            }
            return;
        }
        F.f91k.l(runnable);
    }

    public final boolean m(Runnable runnable) {
        boolean z3;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f111j.get(this) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            } else if (obj instanceof G2.n) {
                G2.n nVar = (G2.n) obj;
                int a3 = nVar.a(runnable);
                if (a3 == 0) {
                    return true;
                }
                if (a3 != 1) {
                    if (a3 == 2) {
                        return false;
                    }
                } else {
                    G2.n c3 = nVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                }
            } else if (obj == E.f83c) {
                return false;
            } else {
                G2.n nVar2 = new G2.n(8, true);
                nVar2.a((Runnable) obj);
                nVar2.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
        }
    }

    public final boolean n() {
        boolean z3;
        C0602e c0602e = this.f113e;
        if (c0602e != null) {
            z3 = c0602e.isEmpty();
        } else {
            z3 = true;
        }
        if (!z3) {
            return false;
        }
        V v3 = (V) f110i.get(this);
        if (v3 != null && G2.y.f678b.get(v3) != 0) {
            return false;
        }
        Object obj = f109f.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof G2.n) {
            long j3 = G2.n.f662f.get((G2.n) obj);
            if (((int) (1073741823 & j3)) == ((int) ((j3 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == E.f83c) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x008a A[EDGE_INSN: B:100:0x008a->B:56:0x008a ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long o() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.W.o():long");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [B2.V, java.lang.Object] */
    public final void p(long j3, U u) {
        boolean z3;
        int d;
        Thread h3;
        if (f111j.get(this) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        U u3 = null;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110i;
        if (z3) {
            d = 1;
        } else {
            V v3 = (V) atomicReferenceFieldUpdater.get(this);
            if (v3 == null) {
                ?? obj = new Object();
                obj.f108c = j3;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, obj) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.i.b(obj2);
                v3 = (V) obj2;
            }
            d = u.d(j3, v3, this);
        }
        if (d != 0) {
            if (d != 1) {
                if (d != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
            k(j3, u);
            return;
        }
        V v4 = (V) atomicReferenceFieldUpdater.get(this);
        if (v4 != null) {
            u3 = v4.b();
        }
        if (u3 == u && Thread.currentThread() != (h3 = h())) {
            LockSupport.unpark(h3);
        }
    }

    @Override // B2.X
    public void shutdown() {
        U u;
        B0.f78a.set(null);
        f111j.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f109f;
            Object obj = atomicReferenceFieldUpdater.get(this);
            E0.d dVar = E.f83c;
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else if (obj instanceof G2.n) {
                ((G2.n) obj).b();
                break;
            } else if (obj != dVar) {
                G2.n nVar = new G2.n(8, true);
                nVar.a((Runnable) obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                break loop0;
            } else {
                break;
            }
        }
        do {
        } while (o() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            V v3 = (V) f110i.get(this);
            if (v3 != null) {
                synchronized (v3) {
                    if (G2.y.f678b.get(v3) > 0) {
                        u = v3.d(0);
                    } else {
                        u = null;
                    }
                }
                if (u != null) {
                    k(nanoTime, u);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
