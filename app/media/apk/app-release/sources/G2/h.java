package G2;

import B2.A;
import B2.B0;
import B2.C0029u;
import B2.C0030v;
import B2.E;
import B2.L;
import B2.X;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import k2.C0602e;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class h extends L implements n2.d, InterfaceC0625d {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f647j = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final A d;

    /* renamed from: e  reason: collision with root package name */
    public final n2.c f648e;

    /* renamed from: f  reason: collision with root package name */
    public Object f649f;

    /* renamed from: i  reason: collision with root package name */
    public final Object f650i;

    public h(A a3, n2.c cVar) {
        super(-1);
        this.d = a3;
        this.f648e = cVar;
        this.f649f = a.f637c;
        this.f650i = a.l(cVar.getContext());
    }

    @Override // B2.L
    public final void d(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0030v) {
            ((C0030v) obj).f175b.invoke(cancellationException);
        }
    }

    @Override // n2.d
    public final n2.d getCallerFrame() {
        n2.c cVar = this.f648e;
        if (!(cVar instanceof n2.d)) {
            return null;
        }
        return cVar;
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return this.f648e.getContext();
    }

    @Override // B2.L
    public final Object j() {
        Object obj = this.f649f;
        this.f649f = a.f637c;
        return obj;
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        Object c0029u;
        n2.c cVar = this.f648e;
        InterfaceC0630i context = cVar.getContext();
        Throwable a3 = j2.f.a(obj);
        if (a3 == null) {
            c0029u = obj;
        } else {
            c0029u = new C0029u(a3, false);
        }
        A a4 = this.d;
        if (a4.f()) {
            this.f649f = c0029u;
            this.f97c = 0;
            a4.e(context, this);
            return;
        }
        X a5 = B0.a();
        if (a5.f112c >= 4294967296L) {
            this.f649f = c0029u;
            this.f97c = 0;
            C0602e c0602e = a5.f113e;
            if (c0602e == null) {
                c0602e = new C0602e();
                a5.f113e = c0602e;
            }
            c0602e.addLast(this);
            return;
        }
        a5.i(true);
        try {
            InterfaceC0630i context2 = cVar.getContext();
            Object m3 = a.m(context2, this.f650i);
            cVar.resumeWith(obj);
            a.g(context2, m3);
            do {
            } while (a5.j());
        } finally {
            try {
            } finally {
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + E.t(this.f648e) + ']';
    }

    @Override // B2.L
    public final InterfaceC0625d f() {
        return this;
    }
}
