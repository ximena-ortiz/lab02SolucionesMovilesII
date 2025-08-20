package W1;

import com.google.android.gms.maps.model.LatLng;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y0.C0871d;
import y0.C0873f;
import y0.C0887t;
import y0.C0889v;
/* renamed from: W1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0143a implements InterfaceC0147c, z0, B0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1982a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1983b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1984c;
    public final AbstractC0557a d;

    /* JADX WARN: Type inference failed for: r5v3, types: [f0.a, y0.f, java.lang.Object] */
    public C0143a(float f3, int i3) {
        this.f1982a = i3;
        switch (i3) {
            case 1:
                this.d = new C0887t();
                this.f1983b = f3;
                return;
            case 2:
                this.d = new C0889v();
                this.f1983b = f3;
                return;
            default:
                ?? obj = new Object();
                obj.f6211a = null;
                obj.f6212b = 0.0d;
                obj.f6213c = 10.0f;
                obj.d = -16777216;
                obj.f6214e = 0;
                obj.f6215f = 0.0f;
                obj.f6216i = true;
                obj.f6217j = false;
                obj.f6218k = null;
                this.d = obj;
                this.f1983b = f3;
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void a(float f3) {
        switch (this.f1982a) {
            case 0:
                ((C0873f) this.d).f6215f = f3;
                return;
            case 1:
                ((C0887t) this.d).f6268f = f3;
                return;
            default:
                ((C0889v) this.d).d = f3;
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void b(boolean z3) {
        switch (this.f1982a) {
            case 0:
                ((C0873f) this.d).f6216i = z3;
                return;
            case 1:
                ((C0887t) this.d).f6269i = z3;
                return;
            default:
                ((C0889v) this.d).f6278e = z3;
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0, W1.B0
    public final void c(boolean z3) {
        switch (this.f1982a) {
            case 0:
                this.f1984c = z3;
                ((C0873f) this.d).f6217j = z3;
                return;
            case 1:
                this.f1984c = z3;
                ((C0887t) this.d).f6271k = z3;
                return;
            default:
                this.f1984c = z3;
                ((C0889v) this.d).f6280i = z3;
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public void d(int i3) {
        switch (this.f1982a) {
            case 0:
                ((C0873f) this.d).d = i3;
                return;
            default:
                ((C0887t) this.d).d = i3;
                return;
        }
    }

    @Override // W1.z0, W1.B0
    public void e(boolean z3) {
        switch (this.f1982a) {
            case 1:
                ((C0887t) this.d).f6270j = z3;
                return;
            default:
                ((C0889v) this.d).f6279f = z3;
                return;
        }
    }

    @Override // W1.z0, W1.B0
    public void f(ArrayList arrayList) {
        switch (this.f1982a) {
            case 1:
                C0887t c0887t = (C0887t) this.d;
                c0887t.getClass();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0887t.f6264a.add((LatLng) it.next());
                }
                return;
            default:
                C0889v c0889v = (C0889v) this.d;
                c0889v.getClass();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    c0889v.f6275a.add((LatLng) it2.next());
                }
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public void g(int i3) {
        switch (this.f1982a) {
            case 0:
                ((C0873f) this.d).f6214e = i3;
                return;
            default:
                ((C0887t) this.d).f6267e = i3;
                return;
        }
    }

    @Override // W1.InterfaceC0147c, W1.z0
    public void h(float f3) {
        switch (this.f1982a) {
            case 0:
                ((C0873f) this.d).f6213c = f3 * this.f1983b;
                return;
            default:
                ((C0887t) this.d).f6266c = f3 * this.f1983b;
                return;
        }
    }

    @Override // W1.B0
    public void i(ArrayList arrayList) {
        ((C0889v) this.d).f6284m = arrayList;
    }

    @Override // W1.B0
    public void j(C0871d c0871d) {
        C0889v c0889v = (C0889v) this.d;
        c0889v.getClass();
        c0889v.f6282k = c0871d;
    }

    @Override // W1.z0
    public void k(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            List<LatLng> list = (List) it.next();
            C0887t c0887t = (C0887t) this.d;
            c0887t.getClass();
            com.google.android.gms.common.internal.F.i(list, "points must not be null.");
            ArrayList arrayList2 = new ArrayList();
            for (LatLng latLng : list) {
                arrayList2.add(latLng);
            }
            c0887t.f6265b.add(arrayList2);
        }
    }

    @Override // W1.B0
    public void l(C0871d c0871d) {
        C0889v c0889v = (C0889v) this.d;
        c0889v.getClass();
        c0889v.f6281j = c0871d;
    }

    @Override // W1.InterfaceC0147c
    public void m(double d) {
        ((C0873f) this.d).f6212b = d;
    }

    @Override // W1.InterfaceC0147c
    public void n(LatLng latLng) {
        ((C0873f) this.d).f6211a = latLng;
    }

    @Override // W1.B0
    public void o(int i3) {
        ((C0889v) this.d).f6277c = i3;
    }

    @Override // W1.B0
    public void p(int i3) {
        ((C0889v) this.d).f6283l = i3;
    }

    @Override // W1.B0
    public void q(float f3) {
        ((C0889v) this.d).f6276b = f3 * this.f1983b;
    }
}
