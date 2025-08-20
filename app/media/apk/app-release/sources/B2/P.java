package B2;

import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class P extends i0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f101e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f102f;

    public /* synthetic */ P(Object obj, int i3) {
        this.f101e = i3;
        this.f102f = obj;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f101e) {
            case 0:
                j((Throwable) obj);
                return j2.i.f5311a;
            case 1:
                j((Throwable) obj);
                return j2.i.f5311a;
            case 2:
                j((Throwable) obj);
                return j2.i.f5311a;
            default:
                j((Throwable) obj);
                return j2.i.f5311a;
        }
    }

    @Override // B2.i0
    public final void j(Throwable th) {
        switch (this.f101e) {
            case 0:
                ((O) this.f102f).a();
                return;
            case 1:
                ((u2.l) this.f102f).invoke(th);
                return;
            case 2:
                Object w3 = i().w();
                boolean z3 = w3 instanceof C0029u;
                j0 j0Var = (j0) this.f102f;
                if (z3) {
                    j0Var.resumeWith(AbstractC0832d.n(((C0029u) w3).f172a));
                    return;
                } else {
                    j0Var.resumeWith(E.u(w3));
                    return;
                }
            default:
                ((C0021l) this.f102f).resumeWith(j2.i.f5311a);
                return;
        }
    }
}
