package a2;

import W1.C0173z;
import Y1.EnumC0207l;
import java.util.ArrayList;
import java.util.Iterator;
/* renamed from: a2.p0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0294p0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3240a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Y1.m0 f3241b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0314w0 f3242c;

    public /* synthetic */ RunnableC0294p0(C0314w0 c0314w0, Y1.m0 m0Var, int i3) {
        this.f3240a = i3;
        this.f3242c = c0314w0;
        this.f3241b = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3240a) {
            case 0:
                EnumC0207l enumC0207l = this.f3242c.f3326w.f2521a;
                EnumC0207l enumC0207l2 = EnumC0207l.f2501e;
                if (enumC0207l != enumC0207l2) {
                    C0314w0 c0314w0 = this.f3242c;
                    c0314w0.f3327x = this.f3241b;
                    C0302s0 c0302s0 = c0314w0.f3325v;
                    C0314w0 c0314w02 = this.f3242c;
                    C0302s0 c0302s02 = c0314w02.u;
                    c0314w02.f3325v = null;
                    C0314w0 c0314w03 = this.f3242c;
                    c0314w03.u = null;
                    C0314w0.g(c0314w03, enumC0207l2);
                    this.f3242c.f3316l.d();
                    if (this.f3242c.f3323s.isEmpty()) {
                        C0314w0 c0314w04 = this.f3242c;
                        c0314w04.getClass();
                        c0314w04.f3315k.execute(new RunnableC0291o0(c0314w04, 2));
                    }
                    C0314w0 c0314w05 = this.f3242c;
                    c0314w05.f3315k.d();
                    C0173z c0173z = c0314w05.f3320p;
                    if (c0173z != null) {
                        c0173z.k();
                        c0314w05.f3320p = null;
                        c0314w05.f3318n = null;
                    }
                    C0173z c0173z2 = this.f3242c.f3321q;
                    if (c0173z2 != null) {
                        c0173z2.k();
                        this.f3242c.f3322r.e(this.f3241b);
                        C0314w0 c0314w06 = this.f3242c;
                        c0314w06.f3321q = null;
                        c0314w06.f3322r = null;
                    }
                    if (c0302s0 != null) {
                        c0302s0.e(this.f3241b);
                    }
                    if (c0302s02 != null) {
                        c0302s02.e(this.f3241b);
                        return;
                    }
                    return;
                }
                return;
            default:
                Iterator it = new ArrayList(this.f3242c.f3323s).iterator();
                while (it.hasNext()) {
                    ((InterfaceC0256c1) it.next()).c(this.f3241b);
                }
                return;
        }
    }
}
