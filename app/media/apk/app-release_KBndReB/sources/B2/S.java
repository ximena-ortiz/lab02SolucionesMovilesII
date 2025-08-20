package B2;
/* loaded from: classes.dex */
public final class S extends U {

    /* renamed from: c  reason: collision with root package name */
    public final C0021l f104c;
    public final /* synthetic */ W d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(W w3, long j3, C0021l c0021l) {
        super(j3);
        this.d = w3;
        this.f104c = c0021l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f104c.B(this.d);
    }

    @Override // B2.U
    public final String toString() {
        return super.toString() + this.f104c;
    }
}
