package B2;
/* loaded from: classes.dex */
public final class D0 extends G2.t implements Runnable {

    /* renamed from: e  reason: collision with root package name */
    public final long f80e;

    public D0(long j3, n2.c cVar) {
        super(cVar.getContext(), cVar);
        this.f80e = j3;
    }

    @Override // B2.r0
    public final String D() {
        return super.D() + "(timeMillis=" + this.f80e + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        E.h(this.f115c);
        j(new C0("Timed out waiting for " + this.f80e + " ms", this));
    }
}
