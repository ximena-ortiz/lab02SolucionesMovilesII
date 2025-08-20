package W1;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r1.C0736h;
import s1.C0739a;
import w0.InterfaceC0816a;
/* renamed from: W1.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0153f implements InterfaceC0816a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2013a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2014b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final C0173z f2015c;
    public r d;

    /* renamed from: g  reason: collision with root package name */
    public C0173z f2016g;

    /* renamed from: h  reason: collision with root package name */
    public C0157i f2017h;

    /* renamed from: i  reason: collision with root package name */
    public C0157i f2018i;

    public C0153f(C0173z c0173z, Context context) {
        this.f2013a = context;
        this.f2015c = c0173z;
    }

    @Override // w0.InterfaceC0816a
    public final void F() {
        for (Map.Entry entry : this.f2014b.entrySet()) {
            ((p1.c) entry.getValue()).F();
        }
    }

    public final void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = ((Z) it.next()).f1981a;
            C0173z c0173z = this.f2016g;
            r rVar = this.d;
            Context context = this.f2013a;
            p1.c cVar = new p1.c(context, c0173z, rVar);
            C0151e c0151e = new C0151e(context, this.f2016g, cVar, this);
            C0736h c0736h = cVar.f5576g;
            c0736h.f5651p = null;
            c0736h.f5652q = null;
            cVar.f5575c.b();
            cVar.f5574b.b();
            p1.c cVar2 = cVar.f5576g.f5639c;
            C0739a c0739a = cVar2.f5574b;
            c0739a.f5659e = null;
            c0739a.f5658c = null;
            c0739a.d = null;
            C0739a c0739a2 = cVar2.f5575c;
            c0739a2.f5659e = null;
            c0739a2.f5658c = null;
            c0739a2.d = null;
            cVar.f5576g = c0151e;
            c0151e.c();
            C0736h c0736h2 = cVar.f5576g;
            c0736h2.f5651p = cVar.f5582m;
            c0736h2.getClass();
            cVar.f5576g.getClass();
            C0736h c0736h3 = cVar.f5576g;
            c0736h3.f5652q = cVar.f5581l;
            c0736h3.getClass();
            cVar.f5576g.getClass();
            cVar.a();
            C0157i c0157i = this.f2017h;
            cVar.f5582m = this;
            C0736h c0736h4 = cVar.f5576g;
            c0736h4.f5651p = this;
            cVar.f5581l = c0157i;
            c0736h4.f5652q = c0157i;
            this.f2014b.put(str, cVar);
        }
    }
}
