package a2;
/* loaded from: classes.dex */
public final class Q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2859a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ T f2860b;

    public /* synthetic */ Q(T t2, int i3) {
        this.f2859a = i3;
        this.f2860b = t2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2859a) {
            case 0:
                this.f2860b.f2893c.i();
                return;
            case 1:
                this.f2860b.o();
                return;
            case 2:
                this.f2860b.f2893c.flush();
                return;
            default:
                this.f2860b.f2893c.j();
                return;
        }
    }
}
