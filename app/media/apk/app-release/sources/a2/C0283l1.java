package a2;

import Y1.C0208m;
import Y1.EnumC0207l;
import java.util.logging.Level;
/* renamed from: a2.l1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0283l1 implements Y1.M {

    /* renamed from: a  reason: collision with root package name */
    public C0208m f3213a = C0208m.a(EnumC0207l.d);

    /* renamed from: b  reason: collision with root package name */
    public C0292o1 f3214b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0295p1 f3215c;

    public C0283l1(C0295p1 c0295p1) {
        this.f3215c = c0295p1;
    }

    @Override // Y1.M
    public final void a(C0208m c0208m) {
        C0295p1.f3243o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{c0208m, this.f3214b.f3234a});
        this.f3213a = c0208m;
        C0295p1 c0295p1 = this.f3215c;
        if (c0295p1.f3246h.c() && ((C0292o1) c0295p1.f3245g.get(c0295p1.f3246h.a())).f3236c == this) {
            c0295p1.j(this.f3214b);
        }
    }
}
