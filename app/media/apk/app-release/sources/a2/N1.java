package a2;
/* loaded from: classes.dex */
public final class N1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2835a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ P1 f2836b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j2 f2837c;

    public /* synthetic */ N1(j2 j2Var, P1 p12, int i3) {
        this.f2835a = i3;
        this.f2837c = j2Var;
        this.f2836b = p12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j2 j2Var = this.f2837c;
        switch (this.f2835a) {
            case 0:
                ((J0) j2Var.f3194c).f2780b.execute(new K(this, 9));
                return;
            default:
                Y1.W w3 = J0.f2771E;
                ((J0) j2Var.f3194c).r(this.f2836b);
                return;
        }
    }
}
