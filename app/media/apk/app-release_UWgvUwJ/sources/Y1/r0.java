package Y1;
/* loaded from: classes.dex */
public final class r0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f2559a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2560b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2561c;

    public r0(Runnable runnable) {
        this.f2559a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.f2560b) {
            this.f2561c = true;
            this.f2559a.run();
        }
    }
}
