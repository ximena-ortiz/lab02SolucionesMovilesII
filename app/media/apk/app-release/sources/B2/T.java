package B2;
/* loaded from: classes.dex */
public final class T extends U {

    /* renamed from: c  reason: collision with root package name */
    public final D0 f105c;

    public T(long j3, D0 d02) {
        super(j3);
        this.f105c = d02;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f105c.run();
    }

    @Override // B2.U
    public final String toString() {
        return super.toString() + this.f105c;
    }
}
