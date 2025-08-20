package a2;

import Y1.AbstractC0218x;
import i2.AbstractC0582b;
import i2.C0581a;
import i2.C0583c;
/* loaded from: classes.dex */
public final class r extends AbstractRunnableC0244F {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Y1.m0 f3260c;
    public final /* synthetic */ Y1.b0 d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ A1.b f3261e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(A1.b bVar, Y1.m0 m0Var, Y1.b0 b0Var) {
        super(((C0307u) bVar.f7c).f3285f, 0);
        this.f3261e = bVar;
        this.f3260c = m0Var;
        this.d = b0Var;
    }

    @Override // a2.AbstractRunnableC0244F
    public final void b() {
        AbstractC0582b.c();
        try {
            C0583c c0583c = ((C0307u) this.f3261e.f7c).f3282b;
            AbstractC0582b.a();
            C0581a c0581a = AbstractC0582b.f4952a;
            c0581a.getClass();
            c();
            c0581a.getClass();
        } catch (Throwable th) {
            try {
                AbstractC0582b.f4952a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        Y1.m0 m0Var = this.f3260c;
        Y1.b0 b0Var = this.d;
        Y1.m0 m0Var2 = (Y1.m0) this.f3261e.f6b;
        Y1.b0 b0Var2 = b0Var;
        if (m0Var2 != null) {
            m0Var = m0Var2;
            b0Var2 = new Object();
        }
        ((C0307u) this.f3261e.f7c).f3290k = true;
        try {
            A1.b bVar = this.f3261e;
            ((C0307u) bVar.f7c).getClass();
            ((AbstractC0218x) bVar.f5a).g(m0Var, b0Var2);
            ((C0307u) this.f3261e.f7c).g();
            L1.m mVar = ((C0307u) this.f3261e.f7c).f3284e;
            if (m0Var.e()) {
                ((E0) mVar.d).e();
            } else {
                ((E0) mVar.f883g).e();
            }
        } catch (Throwable th) {
            ((C0307u) this.f3261e.f7c).g();
            L1.m mVar2 = ((C0307u) this.f3261e.f7c).f3284e;
            if (m0Var.e()) {
                ((E0) mVar2.d).e();
            } else {
                ((E0) mVar2.f883g).e();
            }
            throw th;
        }
    }
}
