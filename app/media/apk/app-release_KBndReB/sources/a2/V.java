package a2;
/* loaded from: classes.dex */
public final class V implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f2972a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RunnableC0245G f2973b;

    public V(RunnableC0245G runnableC0245G, boolean z3) {
        this.f2973b = runnableC0245G;
        this.f2972a = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3 = this.f2972a;
        RunnableC0245G runnableC0245G = this.f2973b;
        if (z3) {
            X x3 = (X) runnableC0245G.f2754b;
            x3.f3028l = true;
            if (x3.f3025i > 0) {
                E0.i iVar = x3.f3027k;
                iVar.f497b = false;
                iVar.b();
            }
        }
        ((X) runnableC0245G.f2754b).f3033q = false;
    }
}
