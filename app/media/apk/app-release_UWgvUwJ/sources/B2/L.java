package B2;

import java.util.concurrent.CancellationException;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public abstract class L extends I2.h {

    /* renamed from: c  reason: collision with root package name */
    public int f97c;

    public L(int i3) {
        super(0L, I2.j.f737g);
        this.f97c = i3;
    }

    public abstract void d(Object obj, CancellationException cancellationException);

    public abstract InterfaceC0625d f();

    public Throwable g(Object obj) {
        C0029u c0029u;
        if (obj instanceof C0029u) {
            c0029u = (C0029u) obj;
        } else {
            c0029u = null;
        }
        if (c0029u == null) {
            return null;
        }
        return c0029u.f172a;
    }

    public final void i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            AbstractC0708h.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        kotlin.jvm.internal.i.b(th);
        E.k(f().getContext(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        F0 f02;
        InterfaceC0011e0 interfaceC0011e0;
        Object obj = j2.i.f5311a;
        C1.D d = this.f730b;
        try {
            InterfaceC0625d f3 = f();
            kotlin.jvm.internal.i.c(f3, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            G2.h hVar = (G2.h) f3;
            n2.c cVar = hVar.f648e;
            Object obj2 = hVar.f650i;
            InterfaceC0630i context = cVar.getContext();
            Object m3 = G2.a.m(context, obj2);
            if (m3 != G2.a.f639f) {
                f02 = E.v(cVar, context, m3);
            } else {
                f02 = null;
            }
            InterfaceC0630i context2 = cVar.getContext();
            Object j3 = j();
            Throwable g3 = g(j3);
            if (g3 == null && E.m(this.f97c)) {
                interfaceC0011e0 = (InterfaceC0011e0) context2.get(B.f77b);
            } else {
                interfaceC0011e0 = null;
            }
            if (interfaceC0011e0 != null && !interfaceC0011e0.isActive()) {
                CancellationException cancellationException = interfaceC0011e0.getCancellationException();
                d(j3, cancellationException);
                cVar.resumeWith(AbstractC0832d.n(cancellationException));
            } else if (g3 != null) {
                cVar.resumeWith(AbstractC0832d.n(g3));
            } else {
                cVar.resumeWith(h(j3));
            }
            if (f02 == null || f02.Q()) {
                G2.a.g(context, m3);
            }
            try {
                d.getClass();
            } catch (Throwable th) {
                obj = AbstractC0832d.n(th);
            }
            i(null, j2.f.a(obj));
        } catch (Throwable th2) {
            try {
                d.getClass();
            } catch (Throwable th3) {
                obj = AbstractC0832d.n(th3);
            }
            i(th2, j2.f.a(obj));
        }
    }

    public Object h(Object obj) {
        return obj;
    }
}
