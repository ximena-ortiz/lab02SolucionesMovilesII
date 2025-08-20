package a2;

import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class H0 extends Y1.L {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2762a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.J f2763b;

    public H0(Y1.J j3) {
        AbstractC0832d.h(j3, "result");
        this.f2763b = j3;
    }

    @Override // Y1.L
    public final Y1.J a(C0312v1 c0312v1) {
        switch (this.f2762a) {
            case 0:
                return this.f2763b;
            default:
                return this.f2763b;
        }
    }

    public final String toString() {
        switch (this.f2762a) {
            case 0:
                E0.f fVar = new E0.f(H0.class.getSimpleName());
                fVar.a(this.f2763b, "panicPickResult");
                return fVar.toString();
            default:
                return "FixedResultPicker(" + this.f2763b + ")";
        }
    }

    public H0(Throwable th) {
        Y1.m0 f3 = Y1.m0.f2531m.g("Panic! This is a bug!").f(th);
        Y1.J j3 = Y1.J.f2417e;
        AbstractC0832d.d("drop status shouldn't be OK", !f3.e());
        this.f2763b = new Y1.J(null, null, f3, true);
    }
}
