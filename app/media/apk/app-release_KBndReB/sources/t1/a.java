package T1;

import M1.g;
import M1.h;
import T0.C0113k;
import T0.C0115m;
import T0.C0116n;
import T0.EnumC0117o;
import T0.N;
import T0.Y;
import W0.C0134g;
import W0.z;
import d1.m;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class a implements h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1689a;

    /* renamed from: b  reason: collision with root package name */
    public int f1690b;

    /* renamed from: c  reason: collision with root package name */
    public EnumC0117o f1691c;
    public int d;

    /* renamed from: e  reason: collision with root package name */
    public N f1692e;

    /* renamed from: f  reason: collision with root package name */
    public Object f1693f;

    @Override // M1.h
    public final void a(g gVar) {
        boolean z3;
        boolean z4;
        switch (this.f1689a) {
            case 0:
                Executor executor = m.f4665a;
                int i3 = this.f1690b;
                z.j(i3, "metadataChanges must not be null.");
                int i4 = this.d;
                z.j(i4, "listen source must not be null.");
                C0113k c0113k = new C0113k(2, this, gVar);
                C0116n c0116n = (C0116n) this.f1693f;
                C0134g c0134g = new C0134g();
                boolean z5 = true;
                if (i3 == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c0134g.f1853a = z3;
                if (i3 != 2) {
                    z5 = false;
                }
                c0134g.f1854b = z5;
                c0134g.f1855c = false;
                c0134g.d = i4;
                this.f1692e = c0116n.a(executor, c0134g, c0113k);
                return;
            default:
                Executor executor2 = m.f4665a;
                int i5 = this.f1690b;
                z.j(i5, "metadataChanges must not be null.");
                int i6 = this.d;
                z.j(i6, "listen source must not be null.");
                C0113k c0113k2 = new C0113k(3, this, gVar);
                Y y3 = (Y) this.f1693f;
                C0134g c0134g2 = new C0134g();
                boolean z6 = true;
                if (i5 == 2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c0134g2.f1853a = z4;
                if (i5 != 2) {
                    z6 = false;
                }
                c0134g2.f1854b = z6;
                c0134g2.f1855c = false;
                c0134g2.d = i6;
                this.f1692e = y3.a(executor2, c0134g2, c0113k2);
                return;
        }
    }

    @Override // M1.h
    public final void b() {
        switch (this.f1689a) {
            case 0:
                C0115m c0115m = (C0115m) this.f1692e;
                if (c0115m != null) {
                    c0115m.remove();
                    this.f1692e = null;
                    return;
                }
                return;
            default:
                C0115m c0115m2 = (C0115m) this.f1692e;
                if (c0115m2 != null) {
                    c0115m2.remove();
                    this.f1692e = null;
                    return;
                }
                return;
        }
    }
}
