package B2;

import l2.InterfaceC0625d;
/* loaded from: classes.dex */
public final class j0 extends C0021l {

    /* renamed from: k  reason: collision with root package name */
    public final r0 f140k;

    public j0(r0 r0Var, InterfaceC0625d interfaceC0625d) {
        super(1, interfaceC0625d);
        this.f140k = r0Var;
    }

    @Override // B2.C0021l
    public final Throwable q(r0 r0Var) {
        Throwable b3;
        Object w3 = this.f140k.w();
        if ((w3 instanceof l0) && (b3 = ((l0) w3).b()) != null) {
            return b3;
        }
        if (w3 instanceof C0029u) {
            return ((C0029u) w3).f172a;
        }
        return r0Var.getCancellationException();
    }

    @Override // B2.C0021l
    public final String y() {
        return "AwaitContinuation";
    }
}
