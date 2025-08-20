package h2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.EnumC0207l;
import Y1.I;
import Y1.L;
import Y1.s0;
import java.util.concurrent.ScheduledExecutorService;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public abstract class a extends AbstractC0200e {
    @Override // Y1.AbstractC0200e
    public AbstractC0218x g(I i3) {
        return s().g(i3);
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0200e h() {
        return s().h();
    }

    @Override // Y1.AbstractC0200e
    public final ScheduledExecutorService i() {
        return s().i();
    }

    @Override // Y1.AbstractC0200e
    public final s0 j() {
        return s().j();
    }

    @Override // Y1.AbstractC0200e
    public final void q() {
        s().q();
    }

    @Override // Y1.AbstractC0200e
    public void r(EnumC0207l enumC0207l, L l3) {
        s().r(enumC0207l, l3);
    }

    public abstract AbstractC0200e s();

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(s(), "delegate");
        return X2.toString();
    }
}
