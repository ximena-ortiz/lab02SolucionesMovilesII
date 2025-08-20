package a2;

import Y1.AbstractC0218x;
/* loaded from: classes.dex */
public final class J extends AbstractRunnableC0244F {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2769c = 1;
    public final AbstractC0218x d;

    /* renamed from: e  reason: collision with root package name */
    public final Y1.m0 f2770e;

    public J(Q0 q02, AbstractC0218x abstractC0218x, Y1.m0 m0Var) {
        super(q02.f2864c, 0);
        this.d = abstractC0218x;
        this.f2770e = m0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [Y1.b0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2, types: [Y1.b0, java.lang.Object] */
    @Override // a2.AbstractRunnableC0244F
    public final void b() {
        switch (this.f2769c) {
            case 0:
                this.d.g(this.f2770e, new Object());
                return;
            default:
                this.d.g(this.f2770e, new Object());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K0 k02, AbstractC0218x abstractC0218x, Y1.m0 m0Var) {
        super(k02.f2808e, 0);
        this.d = abstractC0218x;
        this.f2770e = m0Var;
    }
}
