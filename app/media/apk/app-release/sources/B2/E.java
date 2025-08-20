package B2;

import a.AbstractC0221a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.C0626e;
import l2.C0631j;
import l2.InterfaceC0625d;
import l2.InterfaceC0628g;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import n0.AbstractC0644a;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a */
    public static final E0.d f81a = new E0.d("RESUME_TOKEN", 1);

    /* renamed from: b */
    public static final E0.d f82b = new E0.d("REMOVED_TASK", 1);

    /* renamed from: c */
    public static final E0.d f83c = new E0.d("CLOSED_EMPTY", 1);
    public static final E0.d d = new E0.d("COMPLETING_ALREADY", 1);

    /* renamed from: e */
    public static final E0.d f84e = new E0.d("COMPLETING_WAITING_CHILDREN", 1);

    /* renamed from: f */
    public static final E0.d f85f = new E0.d("COMPLETING_RETRY", 1);

    /* renamed from: g */
    public static final E0.d f86g = new E0.d("TOO_LATE_TO_CANCEL", 1);

    /* renamed from: h */
    public static final E0.d f87h = new E0.d("SEALED", 1);

    /* renamed from: i */
    public static final Q f88i = new Q(false);

    /* renamed from: j */
    public static final Q f89j = new Q(true);

    /* JADX WARN: Type inference failed for: r0v0, types: [B2.r0, B2.s] */
    public static C0027s a() {
        ?? r0Var = new r0(true);
        r0Var.z(null);
        return r0Var;
    }

    public static final G2.e b(A a3) {
        InterfaceC0628g interfaceC0628g = a3.get(B.f77b);
        InterfaceC0630i interfaceC0630i = a3;
        if (interfaceC0628g == null) {
            interfaceC0630i = a3.plus(new C0017h0(null));
        }
        return new G2.e(interfaceC0630i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [B2.I, B2.a] */
    public static I c(C c3, u2.p pVar) {
        ?? abstractC0002a = new AbstractC0002a(q(c3, C0631j.f5426a), true);
        abstractC0002a.P(1, abstractC0002a, pVar);
        return abstractC0002a;
    }

    public static final Object d(H[] hArr, n2.h hVar) {
        if (hArr.length == 0) {
            return k2.o.f5324a;
        }
        C0010e c0010e = new C0010e(hArr);
        C0021l c0021l = new C0021l(1, AbstractC0832d.t(hVar));
        c0021l.s();
        int length = hArr.length;
        C0006c[] c0006cArr = new C0006c[length];
        for (int i3 = 0; i3 < length; i3++) {
            H h3 = hArr[i3];
            h3.start();
            C0006c c0006c = new C0006c(c0010e, c0021l);
            c0006c.f120f = h3.invokeOnCompletion(c0006c);
            c0006cArr[i3] = c0006c;
        }
        C0008d c0008d = new C0008d(c0006cArr);
        for (int i4 = 0; i4 < length; i4++) {
            C0006c c0006c2 = c0006cArr[i4];
            c0006c2.getClass();
            C0006c.f118j.set(c0006c2, c0008d);
        }
        if (!(C0021l.f146i.get(c0021l) instanceof v0)) {
            c0008d.b();
        } else {
            c0021l.u(c0008d);
        }
        Object r3 = c0021l.r();
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        return r3;
    }

    public static final Object e(u2.p pVar, InterfaceC0625d interfaceC0625d) {
        G2.t tVar = new G2.t(interfaceC0625d.getContext(), interfaceC0625d);
        Object H2 = AbstractC0644a.H(tVar, tVar, pVar);
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        return H2;
    }

    public static final Object f(long j3, n2.c cVar) {
        int i3 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        j2.i iVar = j2.i.f5311a;
        if (i3 <= 0) {
            return iVar;
        }
        C0021l c0021l = new C0021l(1, AbstractC0832d.t(cVar));
        c0021l.s();
        if (j3 < Long.MAX_VALUE) {
            h(c0021l.f148e).a(j3, c0021l);
        }
        Object r3 = c0021l.r();
        if (r3 == EnumC0635a.f5431a) {
            return r3;
        }
        return iVar;
    }

    public static final InterfaceC0630i g(InterfaceC0630i interfaceC0630i, InterfaceC0630i interfaceC0630i2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        C0032x c0032x = C0032x.f177c;
        boolean booleanValue = ((Boolean) interfaceC0630i.fold(bool, c0032x)).booleanValue();
        boolean booleanValue2 = ((Boolean) interfaceC0630i2.fold(bool, c0032x)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return interfaceC0630i.plus(interfaceC0630i2);
        }
        C0631j c0631j = C0631j.f5426a;
        InterfaceC0630i interfaceC0630i3 = (InterfaceC0630i) interfaceC0630i.fold(c0631j, new C0032x(2, 2));
        InterfaceC0630i interfaceC0630i4 = interfaceC0630i2;
        if (booleanValue2) {
            interfaceC0630i4 = interfaceC0630i2.fold(c0631j, C0032x.f176b);
        }
        return interfaceC0630i3.plus(interfaceC0630i4);
    }

    public static final J h(InterfaceC0630i interfaceC0630i) {
        J j3;
        InterfaceC0628g interfaceC0628g = interfaceC0630i.get(C0626e.f5425a);
        if (interfaceC0628g instanceof J) {
            j3 = (J) interfaceC0628g;
        } else {
            j3 = null;
        }
        if (j3 == null) {
            return G.f94a;
        }
        return j3;
    }

    public static final String i(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0021l j(InterfaceC0625d interfaceC0625d) {
        C0021l c0021l;
        C0021l c0021l2;
        if (!(interfaceC0625d instanceof G2.h)) {
            return new C0021l(1, interfaceC0625d);
        }
        G2.h hVar = (G2.h) interfaceC0625d;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.h.f647j;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            E0.d dVar = G2.a.d;
            c0021l = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, dVar);
                c0021l2 = null;
                break;
            } else if (obj instanceof C0021l) {
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, dVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                        break;
                    }
                }
                c0021l2 = (C0021l) obj;
                break loop0;
            } else if (obj != dVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0021l2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0021l.f146i;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0021l2);
            if ((obj2 instanceof C0028t) && ((C0028t) obj2).d != null) {
                c0021l2.o();
            } else {
                C0021l.f145f.set(c0021l2, 536870911);
                atomicReferenceFieldUpdater2.set(c0021l2, C0004b.f117a);
                c0021l = c0021l2;
            }
            if (c0021l != null) {
                return c0021l;
            }
        }
        return new C0021l(2, interfaceC0625d);
    }

    public static final void k(InterfaceC0630i interfaceC0630i, Throwable th) {
        try {
            C2.b bVar = (C2.b) interfaceC0630i.get(B.f76a);
            if (bVar != null) {
                bVar.e(interfaceC0630i, th);
            } else {
                G2.a.d(interfaceC0630i, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0708h.a(runtimeException, th);
                th = runtimeException;
            }
            G2.a.d(interfaceC0630i, th);
        }
    }

    public static /* synthetic */ O l(InterfaceC0011e0 interfaceC0011e0, boolean z3, i0 i0Var, int i3) {
        boolean z4 = false;
        if ((i3 & 1) != 0) {
            z3 = false;
        }
        if ((i3 & 2) != 0) {
            z4 = true;
        }
        return interfaceC0011e0.invokeOnCompletion(z3, z4, i0Var);
    }

    public static final boolean m(int i3) {
        if (i3 == 1 || i3 == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object n(java.util.Collection r4, n2.c r5) {
        /*
            boolean r0 = r5 instanceof B2.C0014g
            if (r0 == 0) goto L13
            r0 = r5
            B2.g r0 = (B2.C0014g) r0
            int r1 = r0.f135c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f135c = r1
            goto L18
        L13:
            B2.g r0 = new B2.g
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f134b
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.f135c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.Iterator r4 = r0.f133a
            x0.AbstractC0832d.B(r5)
            goto L3a
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            x0.AbstractC0832d.B(r5)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L3a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L51
            java.lang.Object r5 = r4.next()
            B2.e0 r5 = (B2.InterfaceC0011e0) r5
            r0.f133a = r4
            r0.f135c = r3
            java.lang.Object r5 = r5.join(r0)
            if (r5 != r1) goto L3a
            return r1
        L51:
            j2.i r4 = j2.i.f5311a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.E.n(java.util.Collection, n2.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0050 -> B:41:0x0053). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object o(B2.InterfaceC0011e0[] r6, n2.c r7) {
        /*
            boolean r0 = r7 instanceof B2.C0012f
            if (r0 == 0) goto L13
            r0 = r7
            B2.f r0 = (B2.C0012f) r0
            int r1 = r0.f131e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f131e = r1
            goto L18
        L13:
            B2.f r0 = new B2.f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.d
            m2.a r1 = m2.EnumC0635a.f5431a
            int r2 = r0.f131e
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r6 = r0.f130c
            int r2 = r0.f129b
            java.lang.Object[] r4 = r0.f128a
            B2.e0[] r4 = (B2.InterfaceC0011e0[]) r4
            x0.AbstractC0832d.B(r7)
            r7 = r4
            goto L53
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            x0.AbstractC0832d.B(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L40:
            if (r2 >= r6) goto L55
            r4 = r7[r2]
            r0.f128a = r7
            r0.f129b = r2
            r0.f130c = r6
            r0.f131e = r3
            java.lang.Object r4 = r4.join(r0)
            if (r4 != r1) goto L53
            return r1
        L53:
            int r2 = r2 + r3
            goto L40
        L55:
            j2.i r6 = j2.i.f5311a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.E.o(B2.e0[], n2.c):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [B2.y0, B2.a] */
    public static y0 p(C c3, u2.p pVar) {
        ?? abstractC0002a = new AbstractC0002a(q(c3, C0631j.f5426a), true);
        abstractC0002a.P(1, abstractC0002a, pVar);
        return abstractC0002a;
    }

    public static final InterfaceC0630i q(C c3, InterfaceC0630i interfaceC0630i) {
        InterfaceC0630i g3 = g(c3.d(), interfaceC0630i, true);
        I2.d dVar = M.f98a;
        if (g3 != dVar && g3.get(C0626e.f5425a) == null) {
            return g3.plus(dVar);
        }
        return g3;
    }

    public static final Object r(Object obj) {
        if (obj instanceof C0029u) {
            return AbstractC0832d.n(((C0029u) obj).f172a);
        }
        return obj;
    }

    public static final void s(C0021l c0021l, InterfaceC0625d interfaceC0625d, boolean z3) {
        Object h3;
        F0 f02;
        boolean Q2;
        Object obj = C0021l.f146i.get(c0021l);
        Throwable g3 = c0021l.g(obj);
        if (g3 != null) {
            h3 = AbstractC0832d.n(g3);
        } else {
            h3 = c0021l.h(obj);
        }
        if (z3) {
            kotlin.jvm.internal.i.c(interfaceC0625d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            G2.h hVar = (G2.h) interfaceC0625d;
            n2.c cVar = hVar.f648e;
            InterfaceC0630i context = cVar.getContext();
            Object m3 = G2.a.m(context, hVar.f650i);
            if (m3 != G2.a.f639f) {
                f02 = v(cVar, context, m3);
            } else {
                f02 = null;
            }
            try {
                cVar.resumeWith(h3);
                if (f02 != null) {
                    if (!Q2) {
                        return;
                    }
                }
                return;
            } finally {
                if (f02 == null || f02.Q()) {
                    G2.a.g(context, m3);
                }
            }
        }
        interfaceC0625d.resumeWith(h3);
    }

    public static final String t(InterfaceC0625d interfaceC0625d) {
        String str;
        if (interfaceC0625d instanceof G2.h) {
            return interfaceC0625d.toString();
        }
        try {
            str = interfaceC0625d + '@' + i(interfaceC0625d);
        } catch (Throwable th) {
            str = AbstractC0832d.n(th);
        }
        Throwable a3 = j2.f.a(str);
        String str2 = str;
        if (a3 != null) {
            str2 = interfaceC0625d.getClass().getName() + '@' + i(interfaceC0625d);
        }
        return (String) str2;
    }

    public static final Object u(Object obj) {
        C0007c0 c0007c0;
        InterfaceC0005b0 interfaceC0005b0;
        if (obj instanceof C0007c0) {
            c0007c0 = (C0007c0) obj;
        } else {
            c0007c0 = null;
        }
        if (c0007c0 != null && (interfaceC0005b0 = c0007c0.f122a) != null) {
            return interfaceC0005b0;
        }
        return obj;
    }

    public static final F0 v(InterfaceC0625d interfaceC0625d, InterfaceC0630i interfaceC0630i, Object obj) {
        F0 f02 = null;
        if (!(interfaceC0625d instanceof n2.d)) {
            return null;
        }
        if (interfaceC0630i.get(G0.f95a) != null) {
            n2.d dVar = (n2.d) interfaceC0625d;
            while (true) {
                if (!(dVar instanceof K) && (dVar = dVar.getCallerFrame()) != null) {
                    if (dVar instanceof F0) {
                        f02 = (F0) dVar;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (f02 != null) {
                f02.R(interfaceC0630i, obj);
            }
        }
        return f02;
    }

    public static final Object w(InterfaceC0630i interfaceC0630i, u2.p pVar, InterfaceC0625d interfaceC0625d) {
        InterfaceC0630i g3;
        Object u;
        InterfaceC0630i context = interfaceC0625d.getContext();
        if (!((Boolean) interfaceC0630i.fold(Boolean.FALSE, C0032x.f177c)).booleanValue()) {
            g3 = context.plus(interfaceC0630i);
        } else {
            g3 = g(context, interfaceC0630i, false);
        }
        InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) g3.get(B.f77b);
        if (interfaceC0011e0 != null && !interfaceC0011e0.isActive()) {
            throw interfaceC0011e0.getCancellationException();
        }
        if (g3 == context) {
            G2.t tVar = new G2.t(g3, interfaceC0625d);
            u = AbstractC0644a.H(tVar, tVar, pVar);
        } else {
            C0626e c0626e = C0626e.f5425a;
            if (kotlin.jvm.internal.i.a(g3.get(c0626e), context.get(c0626e))) {
                F0 f02 = new F0(g3, interfaceC0625d);
                InterfaceC0630i interfaceC0630i2 = f02.f115c;
                Object m3 = G2.a.m(interfaceC0630i2, null);
                try {
                    Object H2 = AbstractC0644a.H(f02, f02, pVar);
                    G2.a.g(interfaceC0630i2, m3);
                    u = H2;
                } catch (Throwable th) {
                    G2.a.g(interfaceC0630i2, m3);
                    throw th;
                }
            } else {
                G2.t tVar2 = new G2.t(g3, interfaceC0625d);
                AbstractC0221a.E(pVar, tVar2, tVar2);
                while (true) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = K.f96e;
                    int i3 = atomicIntegerFieldUpdater.get(tVar2);
                    if (i3 != 0) {
                        if (i3 == 2) {
                            u = u(tVar2.w());
                            if (u instanceof C0029u) {
                                throw ((C0029u) u).f172a;
                            }
                        } else {
                            throw new IllegalStateException("Already suspended");
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(tVar2, 0, 1)) {
                        u = EnumC0635a.f5431a;
                        break;
                    }
                }
            }
        }
        EnumC0635a enumC0635a = EnumC0635a.f5431a;
        return u;
    }

    public static final Object x(long j3, u2.p pVar, n2.c cVar) {
        Object c0029u;
        Object C3;
        if (j3 > 0) {
            D0 d02 = new D0(j3, cVar);
            d02.invokeOnCompletion(new P(h(d02.d.getContext()).d(d02.f80e, d02, d02.f115c), 0));
            try {
                kotlin.jvm.internal.q.a(2, pVar);
                c0029u = pVar.invoke(d02, d02);
            } catch (Throwable th) {
                c0029u = new C0029u(th, false);
            }
            Object obj = EnumC0635a.f5431a;
            if (c0029u != obj && (C3 = d02.C(c0029u)) != f84e) {
                if (C3 instanceof C0029u) {
                    Throwable th2 = ((C0029u) C3).f172a;
                    if ((th2 instanceof C0) && ((C0) th2).f79a == d02) {
                        if (c0029u instanceof C0029u) {
                            throw ((C0029u) c0029u).f172a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    c0029u = u(C3);
                }
                return c0029u;
            }
            return obj;
        }
        throw new C0("Timed out immediately", null);
    }
}
