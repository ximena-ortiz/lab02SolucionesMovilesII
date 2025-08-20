package b2;

import W1.C0173z;
import Y1.m0;
import a2.C0;
import d2.C0528h;
import d2.EnumC0521a;
import java.io.IOException;
import java.util.Map;
import java.util.logging.Level;
/* renamed from: b2.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0356l implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final C0528h f3530b;
    public final /* synthetic */ C0357m d;

    /* renamed from: a  reason: collision with root package name */
    public final C0173z f3529a = new C0173z(Level.FINE);

    /* renamed from: c  reason: collision with root package name */
    public boolean f3531c = true;

    public RunnableC0356l(C0357m c0357m, C0528h c0528h) {
        this.d = c0357m;
        this.f3530b = c0528h;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0357m c0357m;
        m0 m0Var;
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName("OkHttpClientTransport");
        while (this.f3530b.a(this)) {
            try {
                C0 c02 = this.d.f3539F;
                if (c02 != null) {
                    c02.a();
                }
            } catch (Throwable th) {
                try {
                    C0357m c0357m2 = this.d;
                    EnumC0521a enumC0521a = EnumC0521a.PROTOCOL_ERROR;
                    m0 f3 = m0.f2531m.g("error in frame handler").f(th);
                    Map map = C0357m.f3532P;
                    c0357m2.u(0, enumC0521a, f3);
                    try {
                        this.f3530b.close();
                    } catch (IOException e3) {
                        C0357m.f3533Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e3);
                    } catch (RuntimeException e4) {
                        if (!"bio == null".equals(e4.getMessage())) {
                            throw e4;
                        }
                    }
                    c0357m = this.d;
                } catch (Throwable th2) {
                    try {
                        this.f3530b.close();
                    } catch (IOException e5) {
                        C0357m.f3533Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e5);
                    } catch (RuntimeException e6) {
                        if (!"bio == null".equals(e6.getMessage())) {
                            throw e6;
                        }
                    }
                    this.d.f3554h.o();
                    Thread.currentThread().setName(name);
                    throw th2;
                }
            }
        }
        synchronized (this.d.f3557k) {
            m0Var = this.d.f3567v;
        }
        if (m0Var == null) {
            m0Var = m0.f2532n.g("End of stream or IOException");
        }
        this.d.u(0, EnumC0521a.INTERNAL_ERROR, m0Var);
        try {
            this.f3530b.close();
        } catch (IOException e7) {
            C0357m.f3533Q.log(Level.INFO, "Exception closing frame reader", (Throwable) e7);
        } catch (RuntimeException e8) {
            if (!"bio == null".equals(e8.getMessage())) {
                throw e8;
            }
        }
        c0357m = this.d;
        c0357m.f3554h.o();
        Thread.currentThread().setName(name);
    }
}
