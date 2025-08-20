package h2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0214t;
import Y1.EnumC0207l;
import Y1.I;
import Y1.L;
import Y1.N;
import a2.C0303s1;
import java.util.List;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class d extends a {
    public final /* synthetic */ int d = 0;

    /* renamed from: e  reason: collision with root package name */
    public Object f4824e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ N f4825f;

    public d(e eVar) {
        this.f4825f = eVar;
    }

    @Override // h2.a, Y1.AbstractC0200e
    public AbstractC0218x g(I i3) {
        switch (this.d) {
            case 1:
                t tVar = (t) this.f4825f;
                s sVar = new s(tVar, i3, (h) this.f4824e);
                List list = i3.f2415b;
                if (t.g(list)) {
                    l lVar = tVar.f4880f;
                    if (lVar.f4855a.containsKey(((C0214t) list.get(0)).f2568a.get(0))) {
                        k kVar = (k) tVar.f4880f.f4855a.get(((C0214t) list.get(0)).f2568a.get(0));
                        kVar.a(sVar);
                        if (kVar.d != null) {
                            sVar.r();
                        }
                    }
                }
                return sVar;
            default:
                return super.g(i3);
        }
    }

    @Override // h2.a, Y1.AbstractC0200e
    public final void r(EnumC0207l enumC0207l, L l3) {
        boolean z3;
        switch (this.d) {
            case 0:
                N n3 = (N) this.f4824e;
                e eVar = (e) this.f4825f;
                N n4 = eVar.f4832k;
                EnumC0207l enumC0207l2 = EnumC0207l.f2499b;
                if (n3 == n4) {
                    AbstractC0832d.l("there's pending lb while current lb has been out of READY", eVar.f4835n);
                    eVar.f4833l = enumC0207l;
                    eVar.f4834m = l3;
                    if (enumC0207l == enumC0207l2) {
                        eVar.h();
                        return;
                    }
                    return;
                } else if (n3 == eVar.f4830i) {
                    if (enumC0207l == enumC0207l2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    eVar.f4835n = z3;
                    if (!z3 && n4 != eVar.f4827f) {
                        eVar.h();
                        return;
                    } else {
                        eVar.f4828g.r(enumC0207l, l3);
                        return;
                    }
                } else {
                    return;
                }
            default:
                ((h) this.f4824e).r(enumC0207l, new C0303s1(l3));
                return;
        }
    }

    @Override // h2.a
    public final AbstractC0200e s() {
        switch (this.d) {
            case 0:
                return ((e) this.f4825f).f4828g;
            default:
                return (h) this.f4824e;
        }
    }

    public d(t tVar, AbstractC0200e abstractC0200e) {
        this.f4825f = tVar;
        this.f4824e = new h(abstractC0200e, 0);
    }
}
