package androidx.lifecycle;

import android.os.Looper;
import g.C0563a;
import java.util.Map;
/* loaded from: classes.dex */
public class y {

    /* renamed from: k  reason: collision with root package name */
    public static final Object f3421k = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f3422a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final h.f f3423b = new h.f();

    /* renamed from: c  reason: collision with root package name */
    public int f3424c = 0;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public volatile Object f3425e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Object f3426f;

    /* renamed from: g  reason: collision with root package name */
    public int f3427g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3428h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3429i;

    /* renamed from: j  reason: collision with root package name */
    public final a2.K f3430j;

    public y() {
        Object obj = f3421k;
        this.f3426f = obj;
        this.f3430j = new a2.K(this, 11);
        this.f3425e = obj;
        this.f3427g = -1;
    }

    public static void a(String str) {
        C0563a.M().f4794a.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        throw new IllegalStateException(W0.z.l("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(x xVar) {
        if (!xVar.f3419b) {
            return;
        }
        if (!xVar.d()) {
            xVar.a(false);
            return;
        }
        int i3 = xVar.f3420c;
        int i4 = this.f3427g;
        if (i3 >= i4) {
            return;
        }
        xVar.f3420c = i4;
        xVar.f3418a.m(this.f3425e);
    }

    public final void c(x xVar) {
        if (this.f3428h) {
            this.f3429i = true;
            return;
        }
        this.f3428h = true;
        do {
            this.f3429i = false;
            if (xVar != null) {
                b(xVar);
                xVar = null;
            } else {
                h.f fVar = this.f3423b;
                fVar.getClass();
                h.d dVar = new h.d(fVar);
                fVar.f4819c.put(dVar, Boolean.FALSE);
                while (dVar.hasNext()) {
                    b((x) ((Map.Entry) dVar.next()).getValue());
                    if (this.f3429i) {
                        break;
                    }
                }
            }
        } while (this.f3429i);
        this.f3428h = false;
    }

    public final void d(r rVar, z zVar) {
        Object obj;
        a("observe");
        if (rVar.i().f3408c == EnumC0336l.f3398a) {
            return;
        }
        w wVar = new w(this, rVar, zVar);
        h.f fVar = this.f3423b;
        h.c f3 = fVar.f(zVar);
        if (f3 != null) {
            obj = f3.f4812b;
        } else {
            h.c cVar = new h.c(zVar, wVar);
            fVar.d++;
            h.c cVar2 = fVar.f4818b;
            if (cVar2 == null) {
                fVar.f4817a = cVar;
                fVar.f4818b = cVar;
            } else {
                cVar2.f4813c = cVar;
                cVar.d = cVar2;
                fVar.f4818b = cVar;
            }
            obj = null;
        }
        x xVar = (x) obj;
        if (xVar != null && !xVar.c(rVar)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (xVar != null) {
            return;
        }
        rVar.i().a(wVar);
    }

    public void g(z zVar) {
        a("removeObserver");
        x xVar = (x) this.f3423b.g(zVar);
        if (xVar == null) {
            return;
        }
        xVar.b();
        xVar.a(false);
    }

    public void h(Object obj) {
        a("setValue");
        this.f3427g++;
        this.f3425e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
