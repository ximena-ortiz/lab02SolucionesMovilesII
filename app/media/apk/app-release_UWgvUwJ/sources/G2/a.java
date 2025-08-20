package G2;

import B2.A;
import B2.A0;
import B2.B;
import B2.B0;
import B2.C0029u;
import B2.C0030v;
import B2.C0031w;
import B2.E;
import B2.F0;
import B2.InterfaceC0011e0;
import B2.X;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k2.C0602e;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final E0.d f635a = new E0.d("NO_DECISION", 1);

    /* renamed from: b  reason: collision with root package name */
    public static final E0.d f636b = new E0.d("CLOSED", 1);

    /* renamed from: c  reason: collision with root package name */
    public static final E0.d f637c = new E0.d("UNDEFINED", 1);
    public static final E0.d d = new E0.d("REUSABLE_CLAIMED", 1);

    /* renamed from: e  reason: collision with root package name */
    public static final E0.d f638e = new E0.d("CONDITION_FALSE", 1);

    /* renamed from: f  reason: collision with root package name */
    public static final E0.d f639f = new E0.d("NO_THREAD_ELEMENTS", 1);

    /* JADX WARN: Type inference failed for: r4v1, types: [B2.w, java.lang.RuntimeException] */
    public static final C0031w a(u2.l lVar, Object obj, C0031w c0031w) {
        try {
            lVar.invoke(obj);
        } catch (Throwable th) {
            if (c0031w != null && c0031w.getCause() != th) {
                AbstractC0708h.a(c0031w, th);
            } else {
                return new RuntimeException("Exception in undelivered element handler for " + obj, th);
            }
        }
        return c0031w;
    }

    public static final Object b(u uVar, long j3, u2.p pVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        while (true) {
            if (uVar.f672c >= j3 && !uVar.c()) {
                return uVar;
            }
            Object obj = d.f642a.get(uVar);
            E0.d dVar = f636b;
            if (obj == dVar) {
                return dVar;
            }
            u uVar2 = (u) ((d) obj);
            if (uVar2 == null) {
                uVar2 = (u) pVar.invoke(Long.valueOf(uVar.f672c + 1), uVar);
                do {
                    atomicReferenceFieldUpdater = d.f642a;
                    if (atomicReferenceFieldUpdater.compareAndSet(uVar, null, uVar2)) {
                        if (uVar.c()) {
                            uVar.d();
                        }
                    }
                } while (atomicReferenceFieldUpdater.get(uVar) == null);
            }
            uVar = uVar2;
        }
    }

    public static final u c(Object obj) {
        if (obj != f636b) {
            return (u) obj;
        }
        throw new IllegalStateException("Does not contain segment");
    }

    public static final void d(InterfaceC0630i interfaceC0630i, Throwable th) {
        Throwable runtimeException;
        for (C2.b bVar : f.f645a) {
            try {
                bVar.e(interfaceC0630i, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    AbstractC0708h.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
            }
        }
        try {
            AbstractC0708h.a(th, new g(interfaceC0630i));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean e(Object obj) {
        if (obj == f636b) {
            return true;
        }
        return false;
    }

    public static final Object f(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void g(InterfaceC0630i interfaceC0630i, Object obj) {
        if (obj == f639f) {
            return;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            A0[] a0Arr = zVar.f681b;
            int length = a0Arr.length - 1;
            if (length < 0) {
                return;
            }
            A0 a02 = a0Arr[length];
            kotlin.jvm.internal.i.b(null);
            Object obj2 = zVar.f680a[length];
            throw null;
        }
        Object fold = interfaceC0630i.fold(null, x.f676c);
        kotlin.jvm.internal.i.c(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        W0.z.k(fold);
        throw null;
    }

    public static final void h(InterfaceC0625d interfaceC0625d, Object obj, u2.l lVar) {
        Object c0029u;
        F0 f02;
        if (interfaceC0625d instanceof h) {
            h hVar = (h) interfaceC0625d;
            Throwable a3 = j2.f.a(obj);
            if (a3 == null) {
                if (lVar != null) {
                    c0029u = new C0030v(obj, lVar);
                } else {
                    c0029u = obj;
                }
            } else {
                c0029u = new C0029u(a3, false);
            }
            n2.c cVar = hVar.f648e;
            cVar.getContext();
            A a4 = hVar.d;
            if (a4.f()) {
                hVar.f649f = c0029u;
                hVar.f97c = 1;
                a4.e(cVar.getContext(), hVar);
                return;
            }
            X a5 = B0.a();
            if (a5.f112c >= 4294967296L) {
                hVar.f649f = c0029u;
                hVar.f97c = 1;
                C0602e c0602e = a5.f113e;
                if (c0602e == null) {
                    c0602e = new C0602e();
                    a5.f113e = c0602e;
                }
                c0602e.addLast(hVar);
                return;
            }
            a5.i(true);
            try {
                InterfaceC0011e0 interfaceC0011e0 = (InterfaceC0011e0) cVar.getContext().get(B.f77b);
                if (interfaceC0011e0 != null && !interfaceC0011e0.isActive()) {
                    CancellationException cancellationException = interfaceC0011e0.getCancellationException();
                    hVar.d(c0029u, cancellationException);
                    hVar.resumeWith(AbstractC0832d.n(cancellationException));
                } else {
                    Object obj2 = hVar.f650i;
                    InterfaceC0630i context = cVar.getContext();
                    Object m3 = m(context, obj2);
                    if (m3 != f639f) {
                        f02 = E.v(cVar, context, m3);
                    } else {
                        f02 = null;
                    }
                    cVar.resumeWith(obj);
                    if (f02 == null || f02.Q()) {
                        g(context, m3);
                    }
                }
                do {
                } while (a5.j());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        interfaceC0625d.resumeWith(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARN: Type inference failed for: r8v0, types: [x2.f, x2.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long j(java.lang.String r23, long r24, long r26, long r28) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G2.a.j(java.lang.String, long, long, long):long");
    }

    public static int k(String str, int i3, int i4, int i5, int i6) {
        if ((i6 & 4) != 0) {
            i4 = 1;
        }
        if ((i6 & 8) != 0) {
            i5 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        }
        return (int) j(str, i3, i4, i5);
    }

    public static final Object l(InterfaceC0630i interfaceC0630i) {
        Object fold = interfaceC0630i.fold(0, x.f675b);
        kotlin.jvm.internal.i.b(fold);
        return fold;
    }

    public static final Object m(InterfaceC0630i interfaceC0630i, Object obj) {
        if (obj == null) {
            obj = l(interfaceC0630i);
        }
        if (obj == 0) {
            return f639f;
        }
        if (obj instanceof Integer) {
            return interfaceC0630i.fold(new z(((Number) obj).intValue(), interfaceC0630i), x.d);
        }
        W0.z.k(obj);
        throw null;
    }
}
