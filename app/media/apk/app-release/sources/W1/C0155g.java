package W1;

import android.graphics.Rect;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;
/* renamed from: W1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0155g implements InterfaceC0159k {

    /* renamed from: j  reason: collision with root package name */
    public List f2027j;

    /* renamed from: k  reason: collision with root package name */
    public List f2028k;

    /* renamed from: l  reason: collision with root package name */
    public List f2029l;

    /* renamed from: m  reason: collision with root package name */
    public List f2030m;

    /* renamed from: n  reason: collision with root package name */
    public List f2031n;

    /* renamed from: o  reason: collision with root package name */
    public List f2032o;

    /* renamed from: p  reason: collision with root package name */
    public List f2033p;

    /* renamed from: q  reason: collision with root package name */
    public List f2034q;

    /* renamed from: s  reason: collision with root package name */
    public String f2036s;

    /* renamed from: a  reason: collision with root package name */
    public final GoogleMapOptions f2021a = new GoogleMapOptions();

    /* renamed from: b  reason: collision with root package name */
    public boolean f2022b = false;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2023c = false;
    public boolean d = false;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2024g = true;

    /* renamed from: h  reason: collision with root package name */
    public boolean f2025h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2026i = true;

    /* renamed from: r  reason: collision with root package name */
    public Rect f2035r = new Rect(0, 0, 0, 0);

    @Override // W1.InterfaceC0159k
    public final void A(Float f3, Float f4) {
        GoogleMapOptions googleMapOptions = this.f2021a;
        if (f3 != null) {
            googleMapOptions.f4217p = f3;
        }
        if (f4 != null) {
            googleMapOptions.f4218q = f4;
        }
    }

    @Override // W1.InterfaceC0159k
    public final void C(boolean z3) {
        this.f2025h = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void D(boolean z3) {
        this.f2021a.f4213l = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void a(int i3) {
        this.f2021a.f4207c = i3;
    }

    @Override // W1.InterfaceC0159k
    public final void c(float f3, float f4, float f5, float f6) {
        this.f2035r = new Rect((int) f4, (int) f3, (int) f6, (int) f5);
    }

    @Override // W1.InterfaceC0159k
    public final void d(boolean z3) {
        this.f2026i = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void h(LatLngBounds latLngBounds) {
        this.f2021a.f4219r = latLngBounds;
    }

    @Override // W1.InterfaceC0159k
    public final void i(boolean z3) {
        this.f2024g = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void j(boolean z3) {
        this.d = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void k(boolean z3) {
        this.f2021a.f4212k = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void m(boolean z3) {
        this.f2023c = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void n(boolean z3) {
        this.f2021a.f4209f = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void o(boolean z3) {
        this.f2021a.f4211j = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void p(boolean z3) {
        this.f2021a.f4215n = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void q(String str) {
        this.f2036s = str;
    }

    @Override // W1.InterfaceC0159k
    public final void s(boolean z3) {
        this.f2022b = z3;
    }

    @Override // W1.InterfaceC0159k
    public final void x(boolean z3) {
        this.f2021a.f4210i = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void y(boolean z3) {
        this.f2021a.f4214m = Boolean.valueOf(z3);
    }

    @Override // W1.InterfaceC0159k
    public final void z(boolean z3) {
        this.f2021a.f4208e = Boolean.valueOf(z3);
    }
}
