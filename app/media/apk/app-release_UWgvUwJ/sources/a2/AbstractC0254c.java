package a2;

import Y1.AbstractC0200e;
import Y1.C0199d;
import Y1.C0212q;
import Y1.C0213s;
import b2.C0353i;
import b2.C0354j;
import b2.C0364t;
import e1.C0550d;
import i2.AbstractC0582b;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* renamed from: a2.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0254c extends b2 implements InterfaceC0310v {

    /* renamed from: i  reason: collision with root package name */
    public static final Logger f3091i = Logger.getLogger(AbstractC0254c.class.getName());

    /* renamed from: c  reason: collision with root package name */
    public final j2 f3092c;
    public final InterfaceC0261e0 d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3093e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3094f;

    /* renamed from: g  reason: collision with root package name */
    public Y1.b0 f3095g;

    /* renamed from: h  reason: collision with root package name */
    public volatile boolean f3096h;

    /* JADX WARN: Type inference failed for: r2v1, types: [E1.b, a2.e0, java.lang.Object] */
    public AbstractC0254c(C0550d c0550d, f2 f2Var, j2 j2Var, Y1.b0 b0Var, C0199d c0199d, boolean z3) {
        AbstractC0832d.h(b0Var, "headers");
        AbstractC0832d.h(j2Var, "transportTracer");
        this.f3092c = j2Var;
        this.f3093e = !Boolean.TRUE.equals(c0199d.a(AbstractC0270h0.f3155n));
        this.f3094f = z3;
        if (!z3) {
            this.d = new C0271h1(this, c0550d, f2Var);
            this.f3095g = b0Var;
            return;
        }
        ?? obj = new Object();
        obj.f506g = this;
        AbstractC0832d.h(b0Var, "headers");
        obj.f504b = b0Var;
        obj.f505c = f2Var;
        this.d = obj;
    }

    @Override // a2.InterfaceC0310v
    public final void a(int i3) {
        this.d.a(i3);
    }

    @Override // a2.g2
    public final boolean c() {
        if (((C0354j) this).f3525n.e() && !this.f3096h) {
            return true;
        }
        return false;
    }

    @Override // a2.InterfaceC0310v
    public final void d(C0212q c0212q) {
        Y1.b0 b0Var = this.f3095g;
        Y1.W w3 = AbstractC0270h0.f3145c;
        b0Var.a(w3);
        this.f3095g.f(w3, Long.valueOf(Math.max(0L, c0212q.b(TimeUnit.NANOSECONDS))));
    }

    @Override // a2.InterfaceC0310v
    public final void e(j1.c cVar) {
        cVar.j(((C0354j) this).f3527p.f2442a.get(AbstractC0200e.f2471a), "remote_addr");
    }

    @Override // a2.InterfaceC0310v
    public final void g(Y1.m0 m0Var) {
        AbstractC0832d.d("Should not cancel with OK status", !m0Var.e());
        this.f3096h = true;
        D1.i iVar = ((C0354j) this).f3526o;
        iVar.getClass();
        AbstractC0582b.c();
        try {
            synchronized (((C0354j) iVar.f393b).f3525n.f3516w) {
                ((C0354j) iVar.f393b).f3525n.m(m0Var, true, null);
            }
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

    @Override // a2.InterfaceC0310v
    public final void h(int i3) {
        ((C0354j) this).f3525n.f3071a.f3108b = i3;
    }

    @Override // a2.InterfaceC0310v
    public final void j() {
        C0354j c0354j = (C0354j) this;
        if (!c0354j.f3525n.f3083n) {
            c0354j.f3525n.f3083n = true;
            this.d.close();
        }
    }

    @Override // a2.InterfaceC0310v
    public final void l(C0213s c0213s) {
        boolean z3;
        C0353i c0353i = ((C0354j) this).f3525n;
        if (c0353i.f3079j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("Already called start", z3);
        AbstractC0832d.h(c0213s, "decompressorRegistry");
        c0353i.f3080k = c0213s;
    }

    @Override // a2.InterfaceC0310v
    public final void m(InterfaceC0316x interfaceC0316x) {
        boolean z3;
        C0354j c0354j = (C0354j) this;
        C0353i c0353i = c0354j.f3525n;
        if (c0353i.f3079j == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0832d.l("Already called setListener", z3);
        AbstractC0832d.h(interfaceC0316x, "listener");
        c0353i.f3079j = interfaceC0316x;
        if (!this.f3094f) {
            c0354j.f3526o.s(this.f3095g, null);
            this.f3095g = null;
        }
    }

    public final void v(C0364t c0364t, boolean z3, boolean z4, int i3) {
        boolean z5;
        L2.d dVar;
        if (c0364t == null && !z3) {
            z5 = false;
        } else {
            z5 = true;
        }
        AbstractC0832d.d("null frame before EOS", z5);
        D1.i iVar = ((C0354j) this).f3526o;
        iVar.getClass();
        AbstractC0582b.c();
        try {
            if (c0364t == null) {
                dVar = C0354j.f3520r;
            } else {
                dVar = c0364t.f3591a;
                int i4 = (int) dVar.f910b;
                if (i4 > 0) {
                    C0354j.w((C0354j) iVar.f393b, i4);
                }
            }
            synchronized (((C0354j) iVar.f393b).f3525n.f3516w) {
                C0353i.l(((C0354j) iVar.f393b).f3525n, dVar, z3, z4);
                j2 j2Var = ((C0354j) iVar.f393b).f3092c;
                if (i3 == 0) {
                    j2Var.getClass();
                } else {
                    j2Var.getClass();
                    ((h2) j2Var.f3193b).c();
                }
            }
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
}
