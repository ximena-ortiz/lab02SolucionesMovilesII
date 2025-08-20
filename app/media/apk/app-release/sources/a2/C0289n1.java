package a2;

import Y1.AbstractC0218x;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import x0.AbstractC0832d;
/* renamed from: a2.n1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0289n1 extends Y1.L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3229a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicBoolean f3230b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    public final Object f3231c;
    public final /* synthetic */ Y1.N d;

    public C0289n1(C0295p1 c0295p1, C0295p1 c0295p12) {
        this.d = c0295p1;
        AbstractC0832d.h(c0295p12, "pickFirstLeafLoadBalancer");
        this.f3231c = c0295p12;
    }

    @Override // Y1.L
    public final Y1.J a(C0312v1 c0312v1) {
        switch (this.f3229a) {
            case 0:
                if (this.f3230b.compareAndSet(false, true)) {
                    Y1.s0 j3 = ((C0295p1) this.d).f3244f.j();
                    C0295p1 c0295p1 = (C0295p1) this.f3231c;
                    Objects.requireNonNull(c0295p1);
                    j3.execute(new G1.b(c0295p1, 8));
                }
                return Y1.J.f2417e;
            default:
                if (this.f3230b.compareAndSet(false, true)) {
                    ((C0306t1) this.d).f3276f.j().execute(new K(this, 7));
                }
                return Y1.J.f2417e;
        }
    }

    public C0289n1(C0306t1 c0306t1, AbstractC0218x abstractC0218x) {
        this.d = c0306t1;
        AbstractC0832d.h(abstractC0218x, "subchannel");
        this.f3231c = abstractC0218x;
    }
}
