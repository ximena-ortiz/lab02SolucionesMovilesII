package Y1;
/* loaded from: classes.dex */
public final class n0 extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f2539a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2540b;

    public n0(m0 m0Var) {
        super(m0.b(m0Var), m0Var.f2537c);
        this.f2539a = m0Var;
        this.f2540b = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        Throwable th;
        if (this.f2540b) {
            th = super.fillInStackTrace();
        } else {
            th = this;
        }
        return th;
    }
}
