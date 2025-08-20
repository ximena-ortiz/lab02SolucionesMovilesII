package Y1;
/* loaded from: classes.dex */
public final class o0 extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final m0 f2541a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f2542b;

    public o0(m0 m0Var) {
        super(m0.b(m0Var), m0Var.f2537c);
        this.f2541a = m0Var;
        this.f2542b = true;
        fillInStackTrace();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        Throwable th;
        if (this.f2542b) {
            th = super.fillInStackTrace();
        } else {
            th = this;
        }
        return th;
    }
}
