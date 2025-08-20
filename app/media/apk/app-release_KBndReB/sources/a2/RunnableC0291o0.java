package a2;

import Y1.EnumC0207l;
/* renamed from: a2.o0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0291o0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3232a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0314w0 f3233b;

    public /* synthetic */ RunnableC0291o0(C0314w0 c0314w0, int i3) {
        this.f3232a = i3;
        this.f3233b = c0314w0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3232a) {
            case 0:
                C0314w0 c0314w0 = this.f3233b;
                c0314w0.f3320p = null;
                c0314w0.f3313i.l(2, "CONNECTING after backoff");
                C0314w0.g(c0314w0, EnumC0207l.f2498a);
                C0314w0.h(c0314w0);
                return;
            case 1:
                if (this.f3233b.f3326w.f2521a == EnumC0207l.d) {
                    this.f3233b.f3313i.l(2, "CONNECTING as requested");
                    C0314w0.g(this.f3233b, EnumC0207l.f2498a);
                    C0314w0.h(this.f3233b);
                    return;
                }
                return;
            default:
                C0314w0 c0314w02 = this.f3233b;
                c0314w02.f3313i.l(2, "Terminated");
                T0 t02 = (T0) c0314w02.d.f3194c;
                t02.f2907j.f2921D.remove(c0314w02);
                U0 u02 = t02.f2907j;
                Y1.D d = (Y1.D) u02.S.f2404b.remove(Long.valueOf(c0314w02.a().f2409c));
                U0.A(u02);
                return;
        }
    }
}
