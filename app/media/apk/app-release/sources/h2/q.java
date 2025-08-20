package h2;

import Y1.AbstractC0203h;
import Y1.m0;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public final class q extends AbstractC0203h {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ r f4870b;

    public q(r rVar) {
        this.f4870b = rVar;
    }

    @Override // Y1.AbstractC0203h
    public final void m(m0 m0Var) {
        k kVar = this.f4870b.f4871a;
        boolean e3 = m0Var.e();
        o oVar = kVar.f4850a;
        if (oVar.f4865e != null || oVar.f4866f != null) {
            if (e3) {
                ((AtomicLong) kVar.f4851b.f2207b).getAndIncrement();
            } else {
                ((AtomicLong) kVar.f4851b.f2208c).getAndIncrement();
            }
        }
    }
}
