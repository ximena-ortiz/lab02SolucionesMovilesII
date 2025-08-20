package a2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.EnumC0207l;
import java.util.concurrent.ScheduledExecutorService;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class M0 extends AbstractC0200e {
    public L1.m d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ U0 f2821e;

    public M0(U0 u02) {
        this.f2821e = u02;
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0218x g(Y1.I i3) {
        U0 u02 = this.f2821e;
        u02.f2959p.d();
        AbstractC0832d.l("Channel is being terminated", !u02.f2929L);
        return new T0(u02, i3);
    }

    @Override // Y1.AbstractC0200e
    public final AbstractC0200e h() {
        return this.f2821e.f2934R;
    }

    @Override // Y1.AbstractC0200e
    public final ScheduledExecutorService i() {
        return this.f2821e.f2953j;
    }

    @Override // Y1.AbstractC0200e
    public final Y1.s0 j() {
        return this.f2821e.f2959p;
    }

    @Override // Y1.AbstractC0200e
    public final void q() {
        U0 u02 = this.f2821e;
        u02.f2959p.d();
        u02.f2959p.execute(new K(this, 4));
    }

    @Override // Y1.AbstractC0200e
    public final void r(EnumC0207l enumC0207l, Y1.L l3) {
        U0 u02 = this.f2821e;
        u02.f2959p.d();
        AbstractC0832d.h(enumC0207l, "newState");
        AbstractC0832d.h(l3, "newPicker");
        u02.f2959p.execute(new Y1.p0(this, l3, enumC0207l, 4));
    }
}
