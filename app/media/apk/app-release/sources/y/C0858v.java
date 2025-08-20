package y;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import e.InterfaceC0535d;
/* renamed from: y.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0858v extends n1.C implements m.i, m.j, l.C, l.D, androidx.lifecycle.N, c.y, InterfaceC0535d, F.g, M, t.b {

    /* renamed from: g  reason: collision with root package name */
    public final AbstractActivityC0859w f6177g;

    /* renamed from: h  reason: collision with root package name */
    public final AbstractActivityC0859w f6178h;

    /* renamed from: i  reason: collision with root package name */
    public final Handler f6179i;

    /* renamed from: j  reason: collision with root package name */
    public final J f6180j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC0859w f6181k;

    public C0858v(AbstractActivityC0859w abstractActivityC0859w) {
        this.f6181k = abstractActivityC0859w;
        Handler handler = new Handler();
        this.f6177g = abstractActivityC0859w;
        this.f6178h = abstractActivityC0859w;
        this.f6179i = handler;
        this.f6180j = new J();
    }

    @Override // c.y
    public final c.x b() {
        return this.f6181k.b();
    }

    @Override // F.g
    public final F.e c() {
        return (F.e) this.f6181k.f3632e.f558c;
    }

    @Override // m.i
    public final void d(s.a aVar) {
        this.f6181k.d(aVar);
    }

    @Override // m.i
    public final void e(s.a aVar) {
        this.f6181k.e(aVar);
    }

    @Override // androidx.lifecycle.N
    public final androidx.lifecycle.M g() {
        return this.f6181k.g();
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.t i() {
        return this.f6181k.f6183s;
    }

    @Override // n1.C
    public final View v(int i3) {
        return this.f6181k.findViewById(i3);
    }

    @Override // n1.C
    public final boolean w() {
        Window window = this.f6181k.getWindow();
        if (window != null && window.peekDecorView() != null) {
            return true;
        }
        return false;
    }

    @Override // y.M
    public final void a() {
    }
}
