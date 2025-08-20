package B2;
/* loaded from: classes.dex */
public final class k0 extends i0 {

    /* renamed from: e  reason: collision with root package name */
    public final r0 f141e;

    /* renamed from: f  reason: collision with root package name */
    public final l0 f142f;

    /* renamed from: i  reason: collision with root package name */
    public final C0025p f143i;

    /* renamed from: j  reason: collision with root package name */
    public final Object f144j;

    public k0(r0 r0Var, l0 l0Var, C0025p c0025p, Object obj) {
        this.f141e = r0Var;
        this.f142f = l0Var;
        this.f143i = c0025p;
        this.f144j = obj;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return j2.i.f5311a;
    }

    @Override // B2.i0
    public final void j(Throwable th) {
        C0025p c0025p = this.f143i;
        r0 r0Var = this.f141e;
        r0Var.getClass();
        C0025p E3 = r0.E(c0025p);
        l0 l0Var = this.f142f;
        Object obj = this.f144j;
        if (E3 != null) {
            while (E.l(E3.f162e, false, new k0(r0Var, l0Var, E3, obj), 1) == u0.f173a) {
                E3 = r0.E(E3);
                if (E3 == null) {
                    r0Var.g(r0Var.q(l0Var, obj));
                }
            }
            return;
        }
        r0Var.g(r0Var.q(l0Var, obj));
    }
}
