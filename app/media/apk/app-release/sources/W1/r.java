package W1;

import android.os.Handler;
import android.os.Looper;
import e0.C0545i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n0.AbstractC0644a;
import s1.C0739a;
import w0.InterfaceC0817b;
import w0.InterfaceC0818c;
import w0.InterfaceC0819d;
import w0.InterfaceC0820e;
import y0.BinderC0865E;
import y0.C0862B;
import y0.C0881n;
/* loaded from: classes.dex */
public final class r implements InterfaceC0817b, InterfaceC0819d, InterfaceC0820e, InterfaceC0818c {

    /* renamed from: a  reason: collision with root package name */
    public C0173z f2154a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2155b;

    public r() {
        this.f2155b = new HashMap();
    }

    @Override // w0.InterfaceC0819d
    public boolean B(C0881n c0881n) {
        InterfaceC0819d interfaceC0819d;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (interfaceC0819d = c0739a.f5659e) != null) {
            return interfaceC0819d.B(c0881n);
        }
        return false;
    }

    @Override // w0.InterfaceC0820e
    public void E(C0881n c0881n) {
        C0157i c0157i;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (c0157i = c0739a.f5660f) != null) {
            c0157i.E(c0881n);
        }
    }

    @Override // w0.InterfaceC0818c
    public void a(C0881n c0881n) {
        InterfaceC0818c interfaceC0818c;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (interfaceC0818c = c0739a.d) != null) {
            interfaceC0818c.a(c0881n);
        }
    }

    @Override // w0.InterfaceC0817b
    public void b(C0881n c0881n) {
        InterfaceC0817b interfaceC0817b;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (interfaceC0817b = c0739a.f5658c) != null) {
            interfaceC0817b.b(c0881n);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [u1.c, java.lang.Object, y0.C] */
    public void c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = ((C0150d0) it.next()).f2008a;
            if (map != null) {
                C0545i c0545i = new C0545i(12);
                String u = AbstractC0644a.u(map, c0545i);
                u1.b bVar = (u1.b) c0545i.f4759b;
                if (bVar.f5832a != null) {
                    ?? obj = new Object();
                    obj.f5838b = bVar.f5832a;
                    int i3 = bVar.f5833b;
                    obj.d = i3;
                    obj.f5840g = bVar.f5834c;
                    obj.f5843j = bVar.d;
                    obj.f5845l = bVar.f5835e;
                    obj.f5842i = u1.c.a(i3, i3 / 3.0d);
                    obj.c(obj.f5840g);
                    obj.d(obj.f5838b);
                    C0173z c0173z = this.f2154a;
                    C0862B c0862b = new C0862B();
                    c0862b.f6194a = new BinderC0865E(obj);
                    this.f2155b.put(u, new C0164p(obj, c0173z.h(c0862b)));
                } else {
                    throw new IllegalStateException("No input data: you must use either .data or .weightedData before building");
                }
            }
        }
    }

    @Override // w0.InterfaceC0820e
    public void v(C0881n c0881n) {
        C0157i c0157i;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (c0157i = c0739a.f5660f) != null) {
            c0157i.v(c0881n);
        }
    }

    @Override // w0.InterfaceC0820e
    public void w(C0881n c0881n) {
        C0157i c0157i;
        C0739a c0739a = (C0739a) this.f2155b.get(c0881n);
        if (c0739a != null && (c0157i = c0739a.f5660f) != null) {
            c0157i.w(c0881n);
        }
    }

    public r(C0173z c0173z) {
        new HashMap();
        this.f2155b = new HashMap();
        this.f2154a = c0173z;
        new Handler(Looper.getMainLooper()).post(new a2.K(this, 20));
    }
}
