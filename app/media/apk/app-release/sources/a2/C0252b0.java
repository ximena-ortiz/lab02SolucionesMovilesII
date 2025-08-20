package a2;

import Y1.AbstractC0203h;
import Y1.C0199d;
import x0.AbstractC0832d;
/* renamed from: a2.b0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0252b0 implements InterfaceC0319y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3086a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3087b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3088c;

    public C0252b0(Y1.m0 m0Var, EnumC0313w enumC0313w) {
        AbstractC0832d.d("error must not be OK", !m0Var.e());
        this.f3087b = m0Var;
        this.f3088c = enumC0313w;
    }

    @Override // Y1.D
    public final Y1.E a() {
        switch (this.f3086a) {
            case 0:
                throw new UnsupportedOperationException("Not a real transport");
            default:
                return ((InterfaceC0256c1) this.f3088c).a();
        }
    }

    @Override // a2.InterfaceC0319y
    public final InterfaceC0310v d(Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, AbstractC0203h[] abstractC0203hArr) {
        Object obj = this.f3088c;
        Object obj2 = this.f3087b;
        switch (this.f3086a) {
            case 0:
                return new C0249a0((Y1.m0) obj2, (EnumC0313w) obj, abstractC0203hArr);
            default:
                C0199d c0199d2 = C0199d.f2457i;
                AbstractC0832d.h(c0199d, "callOptions cannot be null");
                boolean z3 = false;
                AbstractC0203h a3 = ((h2.r) obj2).a(new F0.b(c0199d, 0, false), b0Var);
                if (abstractC0203hArr[abstractC0203hArr.length - 1] == AbstractC0270h0.f3156o) {
                    z3 = true;
                }
                AbstractC0832d.l("lb tracer already assigned", z3);
                abstractC0203hArr[abstractC0203hArr.length - 1] = a3;
                return ((InterfaceC0256c1) obj).d(d0Var, b0Var, c0199d, abstractC0203hArr);
        }
    }

    public C0252b0(h2.r rVar, InterfaceC0256c1 interfaceC0256c1) {
        this.f3087b = rVar;
        this.f3088c = interfaceC0256c1;
    }
}
