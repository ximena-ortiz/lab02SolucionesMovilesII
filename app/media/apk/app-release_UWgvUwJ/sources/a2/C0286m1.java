package a2;

import x0.AbstractC0832d;
/* renamed from: a2.m1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0286m1 extends Y1.L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3224a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3225b;

    public C0286m1(Y1.J j3) {
        AbstractC0832d.h(j3, "result");
        this.f3225b = j3;
    }

    @Override // Y1.L
    public final Y1.J a(C0312v1 c0312v1) {
        switch (this.f3224a) {
            case 0:
                return (Y1.J) this.f3225b;
            default:
                return Y1.J.a((Y1.m0) this.f3225b);
        }
    }

    public String toString() {
        switch (this.f3224a) {
            case 0:
                E0.f fVar = new E0.f(C0286m1.class.getSimpleName());
                fVar.a((Y1.J) this.f3225b, "result");
                return fVar.toString();
            default:
                return super.toString();
        }
    }

    public C0286m1(Y1.m0 m0Var) {
        this.f3225b = m0Var;
    }
}
