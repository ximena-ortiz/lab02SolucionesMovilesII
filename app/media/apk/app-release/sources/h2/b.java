package h2;

import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import java.util.List;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public abstract class b extends AbstractC0218x {
    @Override // Y1.AbstractC0218x
    public final List b() {
        return q().b();
    }

    @Override // Y1.AbstractC0218x
    public final AbstractC0200e d() {
        return q().d();
    }

    @Override // Y1.AbstractC0218x
    public final Object e() {
        return q().e();
    }

    @Override // Y1.AbstractC0218x
    public final void l() {
        q().l();
    }

    @Override // Y1.AbstractC0218x
    public void m() {
        q().m();
    }

    @Override // Y1.AbstractC0218x
    public void p(List list) {
        q().p(list);
    }

    public abstract AbstractC0218x q();

    public String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(q(), "delegate");
        return X2.toString();
    }
}
