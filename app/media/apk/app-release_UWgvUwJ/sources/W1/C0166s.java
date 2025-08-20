package W1;

import com.google.android.gms.maps.model.LatLng;
import y0.C0869b;
import y0.C0882o;
/* renamed from: W1.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0166s implements InterfaceC0168u {

    /* renamed from: a  reason: collision with root package name */
    public final C0882o f2167a = new C0882o();

    /* renamed from: b  reason: collision with root package name */
    public final String f2168b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2169c;
    public boolean d;

    public C0166s(String str, String str2) {
        this.f2169c = str;
        this.f2168b = str2;
    }

    @Override // W1.InterfaceC0168u
    public final void a(float f3) {
        this.f2167a.f6250p = f3;
    }

    @Override // W1.InterfaceC0168u
    public final void b(boolean z3) {
        this.f2167a.f6244j = z3;
    }

    @Override // W1.InterfaceC0168u
    public final void c(boolean z3) {
        this.d = z3;
    }

    @Override // W1.InterfaceC0168u
    public final void d(float f3, float f4) {
        C0882o c0882o = this.f2167a;
        c0882o.f6241e = f3;
        c0882o.f6242f = f4;
    }

    @Override // W1.InterfaceC0168u
    public final void e(C0869b c0869b) {
        this.f2167a.d = c0869b;
    }

    @Override // W1.InterfaceC0168u
    public final void f(float f3) {
        this.f2167a.f6249o = f3;
    }

    @Override // W1.InterfaceC0168u
    public final void g(boolean z3) {
        this.f2167a.f6243i = z3;
    }

    @Override // W1.InterfaceC0168u
    public final void h(boolean z3) {
        this.f2167a.f6245k = z3;
    }

    @Override // W1.InterfaceC0168u
    public final void i(float f3, float f4) {
        C0882o c0882o = this.f2167a;
        c0882o.f6247m = f3;
        c0882o.f6248n = f4;
    }

    @Override // W1.InterfaceC0168u
    public final void j(float f3) {
        this.f2167a.f6246l = f3;
    }

    @Override // W1.InterfaceC0168u
    public final void k(LatLng latLng) {
        this.f2167a.f6238a = latLng;
    }

    @Override // W1.InterfaceC0168u
    public final void l(String str, String str2) {
        C0882o c0882o = this.f2167a;
        c0882o.f6239b = str;
        c0882o.f6240c = str2;
    }
}
