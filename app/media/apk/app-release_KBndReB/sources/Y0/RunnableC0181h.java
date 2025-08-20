package Y0;
/* renamed from: Y0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0181h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2338a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0186m f2339b;

    public /* synthetic */ RunnableC0181h(C0186m c0186m, int i3) {
        this.f2338a = i3;
        this.f2339b = c0186m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2338a) {
            case 0:
                this.f2339b.f2354b.start();
                return;
            case 1:
                this.f2339b.f2355c.start();
                return;
            default:
                this.f2339b.f2354b.k();
                return;
        }
    }
}
