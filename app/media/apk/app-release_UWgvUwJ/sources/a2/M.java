package a2;

import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class M implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2819a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d0.j f2820b;

    public /* synthetic */ M(d0.j jVar, int i3) {
        this.f2819a = i3;
        this.f2820b = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2819a) {
            case 0:
                this.f2820b.z(true);
                return;
            case 1:
                this.f2820b.z(false);
                return;
            default:
                U0 u02 = (U0) this.f2820b.f4627b;
                AbstractC0832d.l("Channel must have been shut down", u02.f2927J.get());
                u02.f2929L = true;
                u02.G(false);
                U0.z(u02);
                U0.A(u02);
                return;
        }
    }
}
