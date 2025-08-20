package a2;

import Y1.AbstractC0218x;
import e0.C0545i;
import i2.AbstractC0582b;
import i2.C0581a;
import i2.C0583c;
import java.io.InputStream;
import java.util.logging.Logger;
/* renamed from: a2.q  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0296q extends AbstractRunnableC0244F {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3253c = 0;
    public final /* synthetic */ A1.b d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f3254e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0296q(A1.b bVar, Y1.b0 b0Var) {
        super(((C0307u) bVar.f7c).f3285f, 0);
        this.d = bVar;
        this.f3254e = b0Var;
    }

    @Override // a2.AbstractRunnableC0244F
    public final void b() {
        switch (this.f3253c) {
            case 0:
                A1.b bVar = this.d;
                AbstractC0582b.c();
                try {
                    C0583c c0583c = ((C0307u) bVar.f7c).f3282b;
                    AbstractC0582b.a();
                    AbstractC0582b.f4952a.getClass();
                    if (((Y1.m0) bVar.f6b) == null) {
                        ((AbstractC0218x) bVar.f5a).h((Y1.b0) this.f3254e);
                    }
                    AbstractC0582b.f4952a.getClass();
                    return;
                } finally {
                    try {
                        AbstractC0582b.f4952a.getClass();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            default:
                AbstractC0582b.c();
                try {
                    C0583c c0583c2 = ((C0307u) this.d.f7c).f3282b;
                    AbstractC0582b.a();
                    C0581a c0581a = AbstractC0582b.f4952a;
                    c0581a.getClass();
                    c();
                    c0581a.getClass();
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
        }
    }

    public void c() {
        A1.b bVar = this.d;
        Y1.m0 m0Var = (Y1.m0) bVar.f6b;
        C0307u c0307u = (C0307u) bVar.f7c;
        C0545i c0545i = (C0545i) this.f3254e;
        if (m0Var != null) {
            Logger logger = AbstractC0270h0.f3143a;
            while (true) {
                InputStream x3 = c0545i.x();
                if (x3 != null) {
                    AbstractC0270h0.b(x3);
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                try {
                    InputStream x4 = c0545i.x();
                    if (x4 != null) {
                        ((AbstractC0218x) bVar.f5a).i(c0307u.f3281a.d(x4));
                        x4.close();
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    Logger logger2 = AbstractC0270h0.f3143a;
                    while (true) {
                        InputStream x5 = c0545i.x();
                        if (x5 != null) {
                            AbstractC0270h0.b(x5);
                        } else {
                            Y1.m0 g3 = Y1.m0.f2524f.f(th).g("Failed to read message.");
                            bVar.f6b = g3;
                            c0307u.f3289j.g(g3);
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0296q(A1.b bVar, C0545i c0545i) {
        super(((C0307u) bVar.f7c).f3285f, 0);
        this.d = bVar;
        this.f3254e = c0545i;
    }
}
