package androidx.lifecycle;
/* loaded from: classes.dex */
public final class w extends x implements p {

    /* renamed from: g  reason: collision with root package name */
    public final r f3416g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ y f3417h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, r rVar, z zVar) {
        super(yVar, zVar);
        this.f3417h = yVar;
        this.f3416g = rVar;
    }

    @Override // androidx.lifecycle.x
    public final void b() {
        this.f3416g.i().b(this);
    }

    @Override // androidx.lifecycle.x
    public final boolean c(r rVar) {
        if (this.f3416g == rVar) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.x
    public final boolean d() {
        if (this.f3416g.i().f3408c.compareTo(EnumC0336l.d) >= 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.p
    public final void l(r rVar, EnumC0335k enumC0335k) {
        r rVar2 = this.f3416g;
        EnumC0336l enumC0336l = rVar2.i().f3408c;
        if (enumC0336l == EnumC0336l.f3398a) {
            this.f3417h.g(this.f3418a);
            return;
        }
        EnumC0336l enumC0336l2 = null;
        while (enumC0336l2 != enumC0336l) {
            a(d());
            enumC0336l2 = enumC0336l;
            enumC0336l = rVar2.i().f3408c;
        }
    }
}
