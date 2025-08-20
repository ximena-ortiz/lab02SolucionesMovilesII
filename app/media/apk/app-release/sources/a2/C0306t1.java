package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.EnumC0207l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
/* renamed from: a2.t1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0306t1 extends Y1.N {

    /* renamed from: f  reason: collision with root package name */
    public final AbstractC0200e f3276f;

    /* renamed from: g  reason: collision with root package name */
    public AbstractC0218x f3277g;

    /* renamed from: h  reason: collision with root package name */
    public EnumC0207l f3278h = EnumC0207l.d;

    public C0306t1(AbstractC0200e abstractC0200e) {
        this.f3276f = abstractC0200e;
    }

    @Override // Y1.N
    public final Y1.m0 a(Y1.K k3) {
        Boolean bool;
        List list = k3.f2421a;
        if (list.isEmpty()) {
            Y1.m0 m0Var = Y1.m0.f2532n;
            Y1.m0 g3 = m0Var.g("NameResolver returned no usable address. addrs=" + list + ", attrs=" + k3.f2422b);
            c(g3);
            return g3;
        }
        Object obj = k3.f2423c;
        if ((obj instanceof C0300r1) && (bool = ((C0300r1) obj).f3264a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(list);
            Collections.shuffle(arrayList, new Random());
            list = arrayList;
        }
        AbstractC0218x abstractC0218x = this.f3277g;
        if (abstractC0218x == null) {
            Y1.I d = Y1.I.d();
            d.e(list);
            Y1.I b3 = d.b();
            AbstractC0200e abstractC0200e = this.f3276f;
            AbstractC0218x g4 = abstractC0200e.g(b3);
            g4.o(new C0298q1(this, g4));
            this.f3277g = g4;
            EnumC0207l enumC0207l = EnumC0207l.f2498a;
            C0303s1 c0303s1 = new C0303s1(Y1.J.b(g4, null));
            this.f3278h = enumC0207l;
            abstractC0200e.r(enumC0207l, c0303s1);
            g4.l();
        } else {
            abstractC0218x.p(list);
        }
        return Y1.m0.f2523e;
    }

    @Override // Y1.N
    public final void c(Y1.m0 m0Var) {
        AbstractC0218x abstractC0218x = this.f3277g;
        if (abstractC0218x != null) {
            abstractC0218x.m();
            this.f3277g = null;
        }
        EnumC0207l enumC0207l = EnumC0207l.f2500c;
        C0303s1 c0303s1 = new C0303s1(Y1.J.a(m0Var));
        this.f3278h = enumC0207l;
        this.f3276f.r(enumC0207l, c0303s1);
    }

    @Override // Y1.N
    public final void e() {
        AbstractC0218x abstractC0218x = this.f3277g;
        if (abstractC0218x != null) {
            abstractC0218x.l();
        }
    }

    @Override // Y1.N
    public final void f() {
        AbstractC0218x abstractC0218x = this.f3277g;
        if (abstractC0218x != null) {
            abstractC0218x.m();
        }
    }
}
