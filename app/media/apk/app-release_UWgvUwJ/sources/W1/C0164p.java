package W1;

import java.util.ArrayList;
import y0.C0861A;
/* renamed from: W1.p  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0164p implements InterfaceC0165q {

    /* renamed from: a  reason: collision with root package name */
    public final u1.c f2141a;

    /* renamed from: b  reason: collision with root package name */
    public final C0861A f2142b;

    public C0164p(u1.c cVar, C0861A c0861a) {
        this.f2141a = cVar;
        this.f2142b = c0861a;
    }

    @Override // W1.InterfaceC0165q
    public final void g(ArrayList arrayList) {
        this.f2141a.d(arrayList);
    }

    @Override // W1.InterfaceC0165q
    public final void m(W0.K k3) {
        this.f2141a.c(k3);
    }

    @Override // W1.InterfaceC0165q
    public final void n(int i3) {
        u1.c cVar = this.f2141a;
        cVar.d = i3;
        cVar.f5842i = u1.c.a(i3, i3 / 3.0d);
        cVar.f5844k = cVar.b(cVar.d);
    }

    @Override // W1.InterfaceC0165q
    public final void q(double d) {
        u1.c cVar = this.f2141a;
        cVar.f5845l = d;
        cVar.d(cVar.f5838b);
    }

    @Override // W1.InterfaceC0165q
    public final void s(double d) {
        u1.c cVar = this.f2141a;
        cVar.f5843j = d;
        cVar.c(cVar.f5840g);
    }
}
