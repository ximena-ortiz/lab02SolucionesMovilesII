package D2;

import B2.C0021l;
import B2.C0031w;
import B2.H0;
import B2.InterfaceC0020k;
import G2.u;
import W0.z;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.InterfaceC0625d;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public class b implements f {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f398c = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");
    public static final AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f399e = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f400f = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f401i = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f402j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* renamed from: k  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f403k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* renamed from: l  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f404l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* renamed from: m  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f405m = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;

    /* renamed from: a  reason: collision with root package name */
    public final int f406a;

    /* renamed from: b  reason: collision with root package name */
    public final u2.l f407b;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public b(int i3, u2.l lVar) {
        long j3;
        this.f406a = i3;
        this.f407b = lVar;
        if (i3 >= 0) {
            j jVar = d.f409a;
            if (i3 != 0) {
                if (i3 != Integer.MAX_VALUE) {
                    j3 = i3;
                } else {
                    j3 = Long.MAX_VALUE;
                }
            } else {
                j3 = 0;
            }
            this.bufferEnd = j3;
            this.completedExpandBuffersAndPauseFlag = f399e.get(this);
            j jVar2 = new j(0L, null, this, 3);
            this.sendSegment = jVar2;
            this.receiveSegment = jVar2;
            if (q()) {
                jVar2 = d.f409a;
                kotlin.jvm.internal.i.c(jVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = jVar2;
            this._closeCause = d.f426s;
            return;
        }
        throw new IllegalArgumentException(z.e("Invalid channel capacity: ", i3, ", should be >=0").toString());
    }

    public static final j a(b bVar, long j3, j jVar) {
        Object b3;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        long j5;
        bVar.getClass();
        j jVar2 = d.f409a;
        c cVar = c.f408a;
        loop0: while (true) {
            b3 = G2.a.b(jVar, j3, cVar);
            if (!G2.a.e(b3)) {
                u c3 = G2.a.c(b3);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f401i;
                    u uVar = (u) atomicReferenceFieldUpdater.get(bVar);
                    if (uVar.f672c >= c3.f672c) {
                        break loop0;
                    } else if (!c3.i()) {
                        break;
                    } else {
                        while (!atomicReferenceFieldUpdater.compareAndSet(bVar, uVar, c3)) {
                            if (atomicReferenceFieldUpdater.get(bVar) != uVar) {
                                if (c3.e()) {
                                    c3.d();
                                }
                            }
                        }
                        if (uVar.e()) {
                            uVar.d();
                        }
                    }
                }
            } else {
                break;
            }
        }
        boolean e3 = G2.a.e(b3);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
        if (e3) {
            bVar.o();
            if (jVar.f672c * d.f410b >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) G2.a.c(b3);
        long j6 = jVar3.f672c;
        if (j6 > j3) {
            long j7 = d.f410b * j6;
            do {
                atomicLongFieldUpdater = f398c;
                j4 = atomicLongFieldUpdater.get(bVar);
                j5 = 1152921504606846975L & j4;
                if (j5 >= j7) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(bVar, j4, j5 + (((int) (j4 >> 60)) << 60)));
            if (j6 * d.f410b >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
            jVar3.a();
            return null;
        }
        return jVar3;
    }

    public static final int b(b bVar, j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) {
        bVar.getClass();
        jVar.m(i3, obj);
        if (z3) {
            return bVar.w(jVar, i3, obj, j3, obj2, z3);
        }
        Object k3 = jVar.k(i3);
        if (k3 == null) {
            if (bVar.d(j3)) {
                if (jVar.j(i3, null, d.d)) {
                    return 1;
                }
            } else if (obj2 == null) {
                return 3;
            } else {
                if (jVar.j(i3, null, obj2)) {
                    return 2;
                }
            }
        } else if (k3 instanceof H0) {
            jVar.m(i3, null);
            if (bVar.t(k3, obj)) {
                jVar.n(i3, d.f416i);
                return 0;
            }
            E0.d dVar = d.f418k;
            if (jVar.f433f.getAndSet((i3 * 2) + 1, dVar) != dVar) {
                jVar.l(i3, true);
            }
            return 5;
        }
        return bVar.w(jVar, i3, obj, j3, obj2, z3);
    }

    public static void m(b bVar) {
        bVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f400f;
        if ((atomicLongFieldUpdater.addAndGet(bVar, 1L) & 4611686018427387904L) != 0) {
            do {
            } while ((atomicLongFieldUpdater.get(bVar) & 4611686018427387904L) != 0);
        }
    }

    public static boolean u(Object obj) {
        if (obj instanceof InterfaceC0020k) {
            kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return d.a((InterfaceC0020k) obj, j2.i.f5311a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
        return r1;
     */
    @Override // D2.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.b.c(java.lang.Object):java.lang.Object");
    }

    @Override // D2.r
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        e(cancellationException, true);
    }

    public final boolean d(long j3) {
        if (j3 >= f399e.get(this) && j3 >= d.get(this) + this.f406a) {
            return false;
        }
        return true;
    }

    public final boolean e(Throwable th, boolean z3) {
        boolean z4;
        long j3;
        long j4;
        long j5;
        Object obj;
        E0.d dVar;
        long j6;
        long j7;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f398c;
        if (z3) {
            do {
                j7 = atomicLongFieldUpdater.get(this);
                if (((int) (j7 >> 60)) != 0) {
                    break;
                }
                j jVar = d.f409a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j7, (1 << 60) + (j7 & 1152921504606846975L)));
        }
        E0.d dVar2 = d.f426s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f404l;
            if (atomicReferenceFieldUpdater.compareAndSet(this, dVar2, th)) {
                z4 = true;
                break;
            } else if (atomicReferenceFieldUpdater.get(this) != dVar2) {
                z4 = false;
                break;
            }
        }
        if (z3) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (3 << 60) + (j6 & 1152921504606846975L)));
        } else {
            do {
                j3 = atomicLongFieldUpdater.get(this);
                int i3 = (int) (j3 >> 60);
                if (i3 != 0) {
                    if (i3 != 1) {
                        break;
                    }
                    j4 = j3 & 1152921504606846975L;
                    j5 = 3;
                } else {
                    j4 = j3 & 1152921504606846975L;
                    j5 = 2;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j3, (j5 << 60) + j4));
        }
        o();
        if (z4) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f405m;
                obj = atomicReferenceFieldUpdater2.get(this);
                if (obj == null) {
                    dVar = d.f424q;
                } else {
                    dVar = d.f425r;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, dVar)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                kotlin.jvm.internal.q.a(1, obj);
                ((u2.l) obj).invoke(j());
            }
        }
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
        r1 = (D2.j) ((G2.d) G2.d.f643b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final D2.j f(long r13) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.b.f(long):D2.j");
    }

    public final void g(long j3) {
        C0031w a3;
        j jVar = (j) f402j.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d;
            long j4 = atomicLongFieldUpdater.get(this);
            if (j3 < Math.max(this.f406a + j4, f399e.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j4, j4 + 1)) {
                long j5 = d.f410b;
                long j6 = j4 / j5;
                int i3 = (int) (j4 % j5);
                if (jVar.f672c != j6) {
                    j i4 = i(j6, jVar);
                    if (i4 == null) {
                        continue;
                    } else {
                        jVar = i4;
                    }
                }
                Object v3 = v(jVar, i3, j4, null);
                if (v3 == d.f422o) {
                    if (j4 < l()) {
                        jVar.a();
                    }
                } else {
                    jVar.a();
                    u2.l lVar = this.f407b;
                    if (lVar != null && (a3 = G2.a.a(lVar, v3, null)) != null) {
                        throw a3;
                    }
                }
            }
        }
    }

    public final void h() {
        Object b3;
        if (q()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f403k;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = f399e.getAndIncrement(this);
            long j3 = andIncrement / d.f410b;
            if (l() <= andIncrement) {
                if (jVar.f672c < j3 && jVar.b() != null) {
                    r(j3, jVar);
                }
                m(this);
                return;
            }
            if (jVar.f672c != j3) {
                c cVar = c.f408a;
                while (true) {
                    b3 = G2.a.b(jVar, j3, cVar);
                    if (!G2.a.e(b3)) {
                        u c3 = G2.a.c(b3);
                        while (true) {
                            u uVar = (u) atomicReferenceFieldUpdater.get(this);
                            if (uVar.f672c >= c3.f672c) {
                                break;
                            } else if (!c3.i()) {
                                break;
                            } else {
                                while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, c3)) {
                                    if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                        if (c3.e()) {
                                            c3.d();
                                        }
                                    }
                                }
                                if (uVar.e()) {
                                    uVar.d();
                                }
                            }
                        }
                    } else {
                        break;
                    }
                }
                j jVar2 = null;
                if (G2.a.e(b3)) {
                    o();
                    r(j3, jVar);
                    m(this);
                } else {
                    j jVar3 = (j) G2.a.c(b3);
                    long j4 = jVar3.f672c;
                    if (j4 > j3) {
                        long j5 = j4 * d.f410b;
                        if (f399e.compareAndSet(this, andIncrement + 1, j5)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f400f;
                            if ((atomicLongFieldUpdater.addAndGet(this, j5 - andIncrement) & 4611686018427387904L) != 0) {
                                do {
                                } while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0);
                            }
                        } else {
                            m(this);
                        }
                    } else {
                        jVar2 = jVar3;
                    }
                }
                if (jVar2 == null) {
                    continue;
                } else {
                    jVar = jVar2;
                }
            }
            int i3 = (int) (andIncrement % d.f410b);
            Object k3 = jVar.k(i3);
            boolean z3 = k3 instanceof H0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
            if (!z3 || andIncrement < atomicLongFieldUpdater2.get(this) || !jVar.j(i3, k3, d.f414g)) {
                while (true) {
                    Object k4 = jVar.k(i3);
                    if (k4 instanceof H0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (jVar.j(i3, k4, new t((H0) k4))) {
                                break loop0;
                            }
                        } else if (jVar.j(i3, k4, d.f414g)) {
                            if (u(k4)) {
                                jVar.n(i3, d.d);
                                break;
                            } else {
                                jVar.n(i3, d.f417j);
                                jVar.h();
                            }
                        }
                    } else if (k4 != d.f417j) {
                        if (k4 == null) {
                            if (jVar.j(i3, k4, d.f412e)) {
                                break loop0;
                            }
                        } else if (k4 == d.d || k4 == d.f415h || k4 == d.f416i || k4 == d.f418k || k4 == d.f419l) {
                            break loop0;
                        } else if (k4 != d.f413f) {
                            throw new IllegalStateException(("Unexpected cell state: " + k4).toString());
                        }
                    } else {
                        break;
                    }
                }
            } else if (u(k3)) {
                jVar.n(i3, d.d);
                break;
            } else {
                jVar.n(i3, d.f417j);
                jVar.h();
                m(this);
            }
        }
        m(this);
    }

    public final j i(long j3, j jVar) {
        Object b3;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j4;
        j jVar2 = d.f409a;
        c cVar = c.f408a;
        loop0: while (true) {
            b3 = G2.a.b(jVar, j3, cVar);
            if (!G2.a.e(b3)) {
                u c3 = G2.a.c(b3);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f402j;
                    u uVar = (u) atomicReferenceFieldUpdater.get(this);
                    if (uVar.f672c >= c3.f672c) {
                        break loop0;
                    } else if (!c3.i()) {
                        break;
                    } else {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, c3)) {
                            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                if (c3.e()) {
                                    c3.d();
                                }
                            }
                        }
                        if (uVar.e()) {
                            uVar.d();
                        }
                    }
                }
            } else {
                break;
            }
        }
        if (G2.a.e(b3)) {
            o();
            if (jVar.f672c * d.f410b >= l()) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) G2.a.c(b3);
        boolean q3 = q();
        long j5 = jVar3.f672c;
        if (!q3 && j3 <= f399e.get(this) / d.f410b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f403k;
                u uVar2 = (u) atomicReferenceFieldUpdater2.get(this);
                if (uVar2.f672c >= j5 || !jVar3.i()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, uVar2, jVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != uVar2) {
                        if (jVar3.e()) {
                            jVar3.d();
                        }
                    }
                }
                if (uVar2.e()) {
                    uVar2.d();
                }
            }
        }
        if (j5 > j3) {
            long j6 = d.f410b * j5;
            do {
                atomicLongFieldUpdater = d;
                j4 = atomicLongFieldUpdater.get(this);
                if (j4 >= j6) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, j6));
            if (j5 * d.f410b >= l()) {
                return null;
            }
            jVar3.a();
            return null;
        }
        return jVar3;
    }

    public final Throwable j() {
        return (Throwable) f404l.get(this);
    }

    public final Throwable k() {
        Throwable j3 = j();
        if (j3 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return j3;
    }

    public final long l() {
        return f398c.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
        r0 = (D2.j) ((G2.d) G2.d.f643b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.b.n(long, boolean):boolean");
    }

    public final boolean o() {
        return n(f398c.get(this), false);
    }

    public boolean p() {
        return false;
    }

    public final boolean q() {
        long j3 = f399e.get(this);
        if (j3 != 0 && j3 != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(long r5, D2.j r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f672c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            G2.d r0 = r7.b()
            D2.j r0 = (D2.j) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.c()
            if (r5 == 0) goto L22
            G2.d r5 = r7.b()
            D2.j r5 = (D2.j) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = D2.b.f403k
            java.lang.Object r6 = r5.get(r4)
            G2.u r6 = (G2.u) r6
            long r0 = r6.f672c
            long r2 = r7.f672c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.e()
            if (r5 == 0) goto L49
            r6.d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.e()
            if (r5 == 0) goto L22
            r7.d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.b.r(long, D2.j):void");
    }

    public final void s(H0 h02, boolean z3) {
        Throwable k3;
        if (h02 instanceof InterfaceC0020k) {
            InterfaceC0625d interfaceC0625d = (InterfaceC0625d) h02;
            if (z3) {
                k3 = j();
                if (k3 == null) {
                    k3 = new NoSuchElementException("Channel was closed");
                }
            } else {
                k3 = k();
            }
            interfaceC0625d.resumeWith(AbstractC0832d.n(k3));
        } else if (h02 instanceof a) {
            a aVar = (a) h02;
            C0021l c0021l = aVar.f396b;
            kotlin.jvm.internal.i.b(c0021l);
            aVar.f396b = null;
            aVar.f395a = d.f419l;
            Throwable j3 = aVar.f397c.j();
            if (j3 == null) {
                c0021l.resumeWith(Boolean.FALSE);
            } else {
                c0021l.resumeWith(AbstractC0832d.n(j3));
            }
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + h02).toString());
        }
    }

    public final boolean t(Object obj, Object obj2) {
        G2.p pVar = null;
        if (obj instanceof a) {
            kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            a aVar = (a) obj;
            C0021l c0021l = aVar.f396b;
            kotlin.jvm.internal.i.b(c0021l);
            aVar.f396b = null;
            aVar.f395a = obj2;
            Boolean bool = Boolean.TRUE;
            u2.l lVar = aVar.f397c.f407b;
            if (lVar != null) {
                pVar = new G2.p(lVar, obj2, c0021l.f148e);
            }
            return d.a(c0021l, bool, pVar);
        } else if (obj instanceof InterfaceC0020k) {
            kotlin.jvm.internal.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0020k interfaceC0020k = (InterfaceC0020k) obj;
            u2.l lVar2 = this.f407b;
            if (lVar2 != null) {
                pVar = new G2.p(lVar2, obj2, interfaceC0020k.getContext());
            }
            return d.a(interfaceC0020k, obj2, pVar);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x019c, code lost:
        r3 = (D2.j) r3.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a3, code lost:
        if (r3 != null) goto L94;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019c A[EDGE_INSN: B:97:0x019c->B:75:0x019c ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D2.b.toString():java.lang.String");
    }

    public final Object v(j jVar, int i3, long j3, a aVar) {
        Object k3 = jVar.k(i3);
        AtomicReferenceArray atomicReferenceArray = jVar.f433f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f398c;
        if (k3 == null) {
            if (j3 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (aVar == null) {
                    return d.f421n;
                }
                if (jVar.j(i3, k3, aVar)) {
                    h();
                    return d.f420m;
                }
            }
        } else if (k3 == d.d && jVar.j(i3, k3, d.f416i)) {
            h();
            Object obj = atomicReferenceArray.get(i3 * 2);
            jVar.m(i3, null);
            return obj;
        }
        while (true) {
            Object k4 = jVar.k(i3);
            if (k4 != null && k4 != d.f412e) {
                if (k4 == d.d) {
                    if (jVar.j(i3, k4, d.f416i)) {
                        h();
                        Object obj2 = atomicReferenceArray.get(i3 * 2);
                        jVar.m(i3, null);
                        return obj2;
                    }
                } else {
                    E0.d dVar = d.f417j;
                    if (k4 == dVar) {
                        return d.f422o;
                    }
                    if (k4 == d.f415h) {
                        return d.f422o;
                    }
                    if (k4 == d.f419l) {
                        h();
                        return d.f422o;
                    } else if (k4 != d.f414g && jVar.j(i3, k4, d.f413f)) {
                        boolean z3 = k4 instanceof t;
                        if (z3) {
                            k4 = ((t) k4).f440a;
                        }
                        if (u(k4)) {
                            jVar.n(i3, d.f416i);
                            h();
                            Object obj3 = atomicReferenceArray.get(i3 * 2);
                            jVar.m(i3, null);
                            return obj3;
                        }
                        jVar.n(i3, dVar);
                        jVar.h();
                        if (z3) {
                            h();
                        }
                        return d.f422o;
                    }
                }
            } else if (j3 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (jVar.j(i3, k4, d.f415h)) {
                    h();
                    return d.f422o;
                }
            } else if (aVar == null) {
                return d.f421n;
            } else {
                if (jVar.j(i3, k4, aVar)) {
                    h();
                    return d.f420m;
                }
            }
        }
    }

    public final int w(j jVar, int i3, Object obj, long j3, Object obj2, boolean z3) {
        while (true) {
            Object k3 = jVar.k(i3);
            if (k3 == null) {
                if (d(j3) && !z3) {
                    if (jVar.j(i3, null, d.d)) {
                        return 1;
                    }
                } else if (z3) {
                    if (jVar.j(i3, null, d.f417j)) {
                        jVar.h();
                        return 4;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (jVar.j(i3, null, obj2)) {
                        return 2;
                    }
                }
            } else if (k3 == d.f412e) {
                if (jVar.j(i3, k3, d.d)) {
                    return 1;
                }
            } else {
                E0.d dVar = d.f418k;
                if (k3 == dVar) {
                    jVar.m(i3, null);
                    return 5;
                } else if (k3 == d.f415h) {
                    jVar.m(i3, null);
                    return 5;
                } else if (k3 == d.f419l) {
                    jVar.m(i3, null);
                    o();
                    return 4;
                } else {
                    jVar.m(i3, null);
                    if (k3 instanceof t) {
                        k3 = ((t) k3).f440a;
                    }
                    if (t(k3, obj)) {
                        jVar.n(i3, d.f416i);
                        return 0;
                    } else if (jVar.f433f.getAndSet((i3 * 2) + 1, dVar) == dVar) {
                        return 5;
                    } else {
                        jVar.l(i3, true);
                        return 5;
                    }
                }
            }
        }
    }
}
