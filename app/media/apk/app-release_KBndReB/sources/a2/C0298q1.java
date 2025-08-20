package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0208m;
import Y1.EnumC0207l;
/* renamed from: a2.q1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0298q1 implements Y1.M {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AbstractC0218x f3258a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0306t1 f3259b;

    public C0298q1(C0306t1 c0306t1, AbstractC0218x abstractC0218x) {
        this.f3259b = c0306t1;
        this.f3258a = abstractC0218x;
    }

    @Override // Y1.M
    public final void a(C0208m c0208m) {
        Y1.L c0303s1;
        C0306t1 c0306t1 = this.f3259b;
        c0306t1.getClass();
        EnumC0207l enumC0207l = c0208m.f2521a;
        if (enumC0207l != EnumC0207l.f2501e) {
            EnumC0207l enumC0207l2 = EnumC0207l.f2500c;
            EnumC0207l enumC0207l3 = EnumC0207l.d;
            AbstractC0200e abstractC0200e = c0306t1.f3276f;
            if (enumC0207l == enumC0207l2 || enumC0207l == enumC0207l3) {
                abstractC0200e.q();
            }
            if (c0306t1.f3278h == enumC0207l2) {
                if (enumC0207l != EnumC0207l.f2498a) {
                    if (enumC0207l == enumC0207l3) {
                        c0306t1.e();
                        return;
                    }
                } else {
                    return;
                }
            }
            int ordinal = enumC0207l.ordinal();
            if (ordinal != 0) {
                AbstractC0218x abstractC0218x = this.f3258a;
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            c0303s1 = new C0289n1(c0306t1, abstractC0218x);
                        } else {
                            throw new IllegalArgumentException("Unsupported state:" + enumC0207l);
                        }
                    } else {
                        c0303s1 = new C0303s1(Y1.J.a(c0208m.f2522b));
                    }
                } else {
                    c0303s1 = new C0303s1(Y1.J.b(abstractC0218x, null));
                }
            } else {
                c0303s1 = new C0303s1(Y1.J.f2417e);
            }
            c0306t1.f3278h = enumC0207l;
            abstractC0200e.r(enumC0207l, c0303s1);
        }
    }
}
