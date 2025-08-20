package Y0;

import W1.C0173z;
import java.util.HashMap;
import java.util.Iterator;
/* renamed from: Y0.w  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0195w implements V {

    /* renamed from: c  reason: collision with root package name */
    public int f2394c;

    /* renamed from: f  reason: collision with root package name */
    public final C0194v f2396f;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f2392a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final C0173z f2393b = new C0173z(4);
    public Z0.n d = Z0.n.f2661b;

    /* renamed from: e  reason: collision with root package name */
    public long f2395e = 0;

    public C0195w(C0194v c0194v) {
        this.f2396f = c0194v;
    }

    @Override // Y0.V
    public final Q0.e a(int i3) {
        return this.f2393b.f0(i3);
    }

    @Override // Y0.V
    public final void b(Q0.e eVar, int i3) {
        C0173z c0173z = this.f2393b;
        c0173z.getClass();
        Iterator it = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (!((Iterator) dVar.f1312b).hasNext()) {
                break;
            }
            C0177d c0177d = new C0177d((Z0.h) dVar.next(), i3);
            c0173z.f2207b = ((Q0.e) c0173z.f2207b).f(c0177d);
            c0173z.f2208c = ((Q0.e) c0173z.f2208c).f(c0177d);
        }
        B b3 = this.f2396f.f2390j;
        Iterator it2 = eVar.iterator();
        while (true) {
            Q0.d dVar2 = (Q0.d) it2;
            if (((Iterator) dVar2.f1312b).hasNext()) {
                b3.k((Z0.h) dVar2.next());
            } else {
                return;
            }
        }
    }

    @Override // Y0.V
    public final Z0.n c() {
        return this.d;
    }

    @Override // Y0.V
    public final void d(W w3) {
        this.f2392a.put(w3.f2319a, w3);
        int i3 = this.f2394c;
        int i4 = w3.f2320b;
        if (i4 > i3) {
            this.f2394c = i4;
        }
        long j3 = this.f2395e;
        long j4 = w3.f2321c;
        if (j4 > j3) {
            this.f2395e = j4;
        }
    }

    @Override // Y0.V
    public final void e(Q0.e eVar, int i3) {
        C0173z c0173z = this.f2393b;
        c0173z.getClass();
        Iterator it = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (!((Iterator) dVar.f1312b).hasNext()) {
                break;
            }
            C0177d c0177d = new C0177d((Z0.h) dVar.next(), i3);
            c0173z.f2207b = ((Q0.e) c0173z.f2207b).h(c0177d);
            c0173z.f2208c = ((Q0.e) c0173z.f2208c).h(c0177d);
        }
        B b3 = this.f2396f.f2390j;
        Iterator it2 = eVar.iterator();
        while (true) {
            Q0.d dVar2 = (Q0.d) it2;
            if (((Iterator) dVar2.f1312b).hasNext()) {
                b3.A((Z0.h) dVar2.next());
            } else {
                return;
            }
        }
    }

    @Override // Y0.V
    public final void f(W w3) {
        d(w3);
    }

    @Override // Y0.V
    public final void g(Z0.n nVar) {
        this.d = nVar;
    }

    @Override // Y0.V
    public final void h(int i3) {
        this.f2393b.g0(i3);
    }

    @Override // Y0.V
    public final int i() {
        return this.f2394c;
    }

    @Override // Y0.V
    public final W j(W0.I i3) {
        return (W) this.f2392a.get(i3);
    }
}
