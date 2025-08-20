package a2;
/* renamed from: a2.q0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0297q0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0302s0 f3255a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f3256b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0314w0 f3257c;

    public RunnableC0297q0(C0314w0 c0314w0, C0302s0 c0302s0, boolean z3) {
        this.f3257c = c0314w0;
        this.f3255a = c0302s0;
        this.f3256b = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f3257c.f3324t.d(this.f3255a, this.f3256b);
    }
}
