package a2;

import Y1.AbstractC0218x;
import Y1.C0197b;
import x0.AbstractC0832d;
/* renamed from: a2.s1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0303s1 extends Y1.L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3268a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3269b;

    public C0303s1(Y1.J j3) {
        AbstractC0832d.h(j3, "result");
        this.f3269b = j3;
    }

    @Override // Y1.L
    public final Y1.J a(C0312v1 c0312v1) {
        switch (this.f3268a) {
            case 0:
                return (Y1.J) this.f3269b;
            default:
                Y1.J a3 = ((Y1.L) this.f3269b).a(c0312v1);
                AbstractC0218x abstractC0218x = a3.f2418a;
                if (abstractC0218x != null) {
                    C0197b c3 = abstractC0218x.c();
                    return Y1.J.b(abstractC0218x, new h2.r((h2.k) c3.f2442a.get(h2.t.f4879n), a3.f2419b));
                }
                return a3;
        }
    }

    public String toString() {
        switch (this.f3268a) {
            case 0:
                E0.f fVar = new E0.f(C0303s1.class.getSimpleName());
                fVar.a((Y1.J) this.f3269b, "result");
                return fVar.toString();
            default:
                return super.toString();
        }
    }

    public C0303s1(Y1.L l3) {
        this.f3269b = l3;
    }
}
