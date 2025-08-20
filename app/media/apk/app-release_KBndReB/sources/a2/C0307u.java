package a2;

import Y1.AbstractC0201f;
import Y1.AbstractC0218x;
import Y1.C0199d;
import Y1.C0206k;
import Y1.C0211p;
import Y1.C0213s;
import i2.AbstractC0582b;
import i2.C0581a;
import i2.C0583c;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: a2.u  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0307u extends AbstractC0201f {

    /* renamed from: q  reason: collision with root package name */
    public static final Logger f3279q = Logger.getLogger(C0307u.class.getName());

    /* renamed from: r  reason: collision with root package name */
    public static final double f3280r;

    /* renamed from: a  reason: collision with root package name */
    public final Y1.d0 f3281a;

    /* renamed from: b  reason: collision with root package name */
    public final C0583c f3282b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f3283c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final L1.m f3284e;

    /* renamed from: f  reason: collision with root package name */
    public final C0211p f3285f;

    /* renamed from: g  reason: collision with root package name */
    public volatile ScheduledFuture f3286g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f3287h;

    /* renamed from: i  reason: collision with root package name */
    public C0199d f3288i;

    /* renamed from: j  reason: collision with root package name */
    public InterfaceC0310v f3289j;

    /* renamed from: k  reason: collision with root package name */
    public volatile boolean f3290k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f3291l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f3292m;

    /* renamed from: n  reason: collision with root package name */
    public final C0243E f3293n;

    /* renamed from: o  reason: collision with root package name */
    public final ScheduledExecutorService f3294o;

    /* renamed from: p  reason: collision with root package name */
    public C0213s f3295p = C0213s.d;

    static {
        "gzip".getBytes(Charset.forName("US-ASCII"));
        f3280r = TimeUnit.SECONDS.toNanos(1L) * 1.0d;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public C0307u(Y1.d0 d0Var, Executor executor, C0199d c0199d, C0243E c0243e, ScheduledExecutorService scheduledExecutorService, L1.m mVar) {
        C0206k c0206k = C0206k.f2496b;
        this.f3281a = d0Var;
        Object obj = d0Var.d;
        System.identityHashCode(this);
        AbstractC0582b.f4952a.getClass();
        this.f3282b = C0581a.f4950a;
        boolean z3 = false;
        if (executor == I0.a.f703a) {
            this.f3283c = new Object();
            this.d = true;
        } else {
            this.f3283c = new Y1(executor);
            this.d = false;
        }
        this.f3284e = mVar;
        this.f3285f = C0211p.b();
        Y1.c0 c0Var = Y1.c0.f2454a;
        Y1.c0 c0Var2 = (Y1.c0) d0Var.f2467c;
        this.f3287h = (c0Var2 == c0Var || c0Var2 == Y1.c0.f2455b) ? true : z3;
        this.f3288i = c0199d;
        this.f3293n = c0243e;
        this.f3294o = scheduledExecutorService;
    }

    @Override // Y1.AbstractC0201f
    public final void a(String str, Throwable th) {
        AbstractC0582b.c();
        try {
            AbstractC0582b.a();
            f(str, th);
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th2) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // Y1.AbstractC0201f
    public final void b() {
        boolean z3;
        AbstractC0582b.c();
        try {
            AbstractC0582b.a();
            if (this.f3289j != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0832d.l("Not started", z3);
            AbstractC0832d.l("call was cancelled", !this.f3291l);
            AbstractC0832d.l("call already half-closed", !this.f3292m);
            this.f3292m = true;
            this.f3289j.j();
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Y1.AbstractC0201f
    public final void c(int i3) {
        boolean z3;
        AbstractC0582b.c();
        try {
            AbstractC0582b.a();
            boolean z4 = false;
            if (this.f3289j != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            AbstractC0832d.l("Not started", z3);
            if (i3 >= 0) {
                z4 = true;
            }
            AbstractC0832d.d("Number requested must be non-negative", z4);
            this.f3289j.f(i3);
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Y1.AbstractC0201f
    public final void d(com.google.protobuf.G g3) {
        AbstractC0582b.c();
        try {
            AbstractC0582b.a();
            h(g3);
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // Y1.AbstractC0201f
    public final void e(AbstractC0218x abstractC0218x, Y1.b0 b0Var) {
        AbstractC0582b.c();
        try {
            AbstractC0582b.a();
            i(abstractC0218x, b0Var);
            AbstractC0582b.f4952a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void f(String str, Throwable th) {
        Y1.m0 g3;
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            f3279q.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.f3291l) {
            return;
        }
        this.f3291l = true;
        try {
            if (this.f3289j != null) {
                Y1.m0 m0Var = Y1.m0.f2524f;
                if (str != null) {
                    g3 = m0Var.g(str);
                } else {
                    g3 = m0Var.g("Call cancelled without message");
                }
                if (th != null) {
                    g3 = g3.f(th);
                }
                this.f3289j.g(g3);
            }
            g();
        } catch (Throwable th2) {
            g();
            throw th2;
        }
    }

    public final void g() {
        this.f3285f.getClass();
        ScheduledFuture scheduledFuture = this.f3286g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void h(com.google.protobuf.G g3) {
        boolean z3;
        if (this.f3289j != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("Not started", z3);
        AbstractC0832d.l("call was cancelled", !this.f3291l);
        AbstractC0832d.l("call was half-closed", !this.f3292m);
        try {
            InterfaceC0310v interfaceC0310v = this.f3289j;
            if (interfaceC0310v instanceof J0) {
                ((J0) interfaceC0310v).w(g3);
            } else {
                interfaceC0310v.k(this.f3281a.e(g3));
            }
            if (!this.f3287h) {
                this.f3289j.flush();
            }
        } catch (Error e3) {
            this.f3289j.g(Y1.m0.f2524f.g("Client sendMessage() failed with Error"));
            throw e3;
        } catch (RuntimeException e4) {
            this.f3289j.g(Y1.m0.f2524f.f(e4).g("Failed to stream message"));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
        if ((r11.f2552b - r8.f2552b) < 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(Y1.AbstractC0218x r17, Y1.b0 r18) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.C0307u.i(Y1.x, Y1.b0):void");
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3281a, "method");
        return X2.toString();
    }
}
