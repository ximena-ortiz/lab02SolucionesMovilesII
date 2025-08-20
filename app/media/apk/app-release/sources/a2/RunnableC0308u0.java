package a2;

import Y1.EnumC0207l;
import x0.AbstractC0832d;
/* renamed from: a2.u0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0308u0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3296a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ F.f f3297b;

    public /* synthetic */ RunnableC0308u0(F.f fVar, int i3) {
        this.f3296a = i3;
        this.f3297b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.f3296a) {
            case 0:
                F.f fVar = this.f3297b;
                C0314w0 c0314w0 = (C0314w0) fVar.f558c;
                c0314w0.f3318n = null;
                if (c0314w0.f3327x != null) {
                    if (c0314w0.f3325v == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    AbstractC0832d.l("Unexpected non-null activeTransport", z3);
                    F.f fVar2 = this.f3297b;
                    ((C0302s0) fVar2.f557b).e(((C0314w0) fVar2.f558c).f3327x);
                    return;
                }
                C0302s0 c0302s0 = c0314w0.u;
                C0302s0 c0302s02 = (C0302s0) fVar.f557b;
                if (c0302s0 == c0302s02) {
                    c0314w0.f3325v = c0302s02;
                    C0314w0 c0314w02 = (C0314w0) this.f3297b.f558c;
                    c0314w02.u = null;
                    C0314w0.g(c0314w02, EnumC0207l.f2499b);
                    return;
                }
                return;
            default:
                F.f fVar3 = this.f3297b;
                ((C0314w0) fVar3.f558c).f3323s.remove((C0302s0) fVar3.f557b);
                if (((C0314w0) this.f3297b.f558c).f3326w.f2521a == EnumC0207l.f2501e && ((C0314w0) this.f3297b.f558c).f3323s.isEmpty()) {
                    C0314w0 c0314w03 = (C0314w0) this.f3297b.f558c;
                    c0314w03.getClass();
                    c0314w03.f3315k.execute(new RunnableC0291o0(c0314w03, 2));
                    return;
                }
                return;
        }
    }
}
