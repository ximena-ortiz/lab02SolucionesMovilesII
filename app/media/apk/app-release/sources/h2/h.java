package h2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0197b;
import Y1.EnumC0207l;
import Y1.I;
import Y1.L;
import Y1.M;
import Y1.N;
/* loaded from: classes.dex */
public final class h extends a {
    public final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f4841e;

    public /* synthetic */ h(Object obj, int i3) {
        this.d = i3;
        this.f4841e = obj;
    }

    @Override // h2.a, Y1.AbstractC0200e
    public AbstractC0218x g(I i3) {
        switch (this.d) {
            case 0:
                M m3 = (M) i3.c();
                AbstractC0218x g3 = super.g(i3);
                if (m3 != null) {
                    C0197b c3 = g3.c();
                    if (c3.f2442a.get(N.d) == null) {
                        return new g(g3, m3);
                    }
                    return g3;
                }
                return g3;
            default:
                return super.g(i3);
        }
    }

    @Override // h2.a, Y1.AbstractC0200e
    public void r(EnumC0207l enumC0207l, L l3) {
        switch (this.d) {
            case 1:
                i iVar = (i) this.f4841e;
                if (iVar.f4847g.f4892f.containsKey(iVar.f4842a)) {
                    iVar.d = enumC0207l;
                    iVar.f4845e = l3;
                    if (!iVar.f4846f) {
                        x xVar = iVar.f4847g;
                        if (!xVar.f4894h) {
                            if (enumC0207l == EnumC0207l.d) {
                                iVar.f4843b.e();
                            }
                            xVar.j();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                super.r(enumC0207l, l3);
                return;
        }
    }

    @Override // h2.a
    public final AbstractC0200e s() {
        switch (this.d) {
            case 0:
                return (AbstractC0200e) this.f4841e;
            default:
                return ((i) this.f4841e).f4847g.f4893g;
        }
    }
}
