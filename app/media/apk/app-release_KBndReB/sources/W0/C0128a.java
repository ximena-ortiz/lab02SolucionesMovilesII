package W0;

import n1.H0;
/* renamed from: W0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0128a extends C0138k {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0128a(Z0.j jVar, EnumC0137j enumC0137j, H0 h02, int i3) {
        super(jVar, enumC0137j, h02);
        this.d = i3;
    }

    @Override // W0.C0138k, W0.AbstractC0139l
    public final boolean d(Z0.k kVar) {
        H0 f3;
        switch (this.d) {
            case 0:
                H0 f4 = kVar.f2656e.f(this.f1874c);
                if (!Z0.o.f(f4)) {
                    return false;
                }
                for (H0 h02 : f4.G().a()) {
                    if (Z0.o.d(this.f1873b.G(), h02)) {
                        return true;
                    }
                }
                return false;
            case 1:
                H0 f5 = kVar.f2656e.f(this.f1874c);
                if (Z0.o.f(f5) && Z0.o.d(f5.G(), this.f1873b)) {
                    return true;
                }
                return false;
            default:
                H0 h03 = this.f1873b;
                if (Z0.o.d(h03.G(), Z0.o.f2664b) || (f3 = kVar.f2656e.f(this.f1874c)) == null || Z0.o.d(h03.G(), f3)) {
                    return false;
                }
                return true;
        }
    }
}
