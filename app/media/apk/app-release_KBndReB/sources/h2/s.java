package h2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.AbstractC0218x;
import Y1.C0196a;
import Y1.C0197b;
import Y1.C0208m;
import Y1.C0214t;
import Y1.EnumC0207l;
import Y1.I;
import Y1.M;
import Y1.m0;
import java.lang.reflect.Array;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class s extends b {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0218x f4873a;

    /* renamed from: b  reason: collision with root package name */
    public k f4874b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f4875c;
    public C0208m d;

    /* renamed from: e  reason: collision with root package name */
    public M f4876e;

    /* renamed from: f  reason: collision with root package name */
    public final AbstractC0200e f4877f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ t f4878g;

    public s(t tVar, I i3, h hVar) {
        this.f4878g = tVar;
        M m3 = (M) i3.c();
        if (m3 != null) {
            this.f4876e = m3;
            f fVar = new f(this, m3, 1);
            i3.getClass();
            I d = I.d();
            d.e(i3.f2415b);
            C0197b c0197b = i3.f2416c;
            AbstractC0832d.h(c0197b, "attrs");
            d.f2416c = c0197b;
            Object[][] objArr = i3.d;
            Object[][] objArr2 = (Object[][]) Array.newInstance(Object.class, objArr.length, 2);
            d.d = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
            d.a(fVar);
            this.f4873a = hVar.g(d.b());
        } else {
            this.f4873a = hVar.g(i3);
        }
        this.f4877f = this.f4873a.d();
    }

    @Override // Y1.AbstractC0218x
    public final C0197b c() {
        k kVar = this.f4874b;
        AbstractC0218x abstractC0218x = this.f4873a;
        if (kVar != null) {
            C0197b c3 = abstractC0218x.c();
            c3.getClass();
            C0196a c0196a = t.f4879n;
            k kVar2 = this.f4874b;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(c0196a, kVar2);
            for (Map.Entry entry : c3.f2442a.entrySet()) {
                if (!identityHashMap.containsKey(entry.getKey())) {
                    identityHashMap.put((C0196a) entry.getKey(), entry.getValue());
                }
            }
            return new C0197b(identityHashMap);
        }
        return abstractC0218x.c();
    }

    @Override // h2.b, Y1.AbstractC0218x
    public final void m() {
        k kVar = this.f4874b;
        if (kVar != null) {
            this.f4874b = null;
            kVar.f4854f.remove(this);
        }
        super.m();
    }

    @Override // Y1.AbstractC0218x
    public final void o(M m3) {
        if (this.f4876e != null) {
            q().o(m3);
            return;
        }
        this.f4876e = m3;
        q().o(new f(this, m3, 1));
    }

    @Override // h2.b, Y1.AbstractC0218x
    public final void p(List list) {
        boolean g3 = t.g(b());
        t tVar = this.f4878g;
        if (g3 && t.g(list)) {
            l lVar = tVar.f4880f;
            if (lVar.f4855a.containsValue(this.f4874b)) {
                k kVar = this.f4874b;
                kVar.getClass();
                this.f4874b = null;
                kVar.f4854f.remove(this);
            }
            SocketAddress socketAddress = (SocketAddress) ((C0214t) list.get(0)).f2568a.get(0);
            if (tVar.f4880f.f4855a.containsKey(socketAddress)) {
                ((k) tVar.f4880f.f4855a.get(socketAddress)).a(this);
            }
        } else if (t.g(b()) && !t.g(list)) {
            l lVar2 = tVar.f4880f;
            if (lVar2.f4855a.containsKey(a().f2568a.get(0))) {
                l lVar3 = tVar.f4880f;
                k kVar2 = (k) lVar3.f4855a.get(a().f2568a.get(0));
                kVar2.getClass();
                this.f4874b = null;
                kVar2.f4854f.remove(this);
                C0173z c0173z = kVar2.f4851b;
                ((AtomicLong) c0173z.f2207b).set(0L);
                ((AtomicLong) c0173z.f2208c).set(0L);
                C0173z c0173z2 = kVar2.f4852c;
                ((AtomicLong) c0173z2.f2207b).set(0L);
                ((AtomicLong) c0173z2.f2208c).set(0L);
            }
        } else if (!t.g(b()) && t.g(list)) {
            SocketAddress socketAddress2 = (SocketAddress) ((C0214t) list.get(0)).f2568a.get(0);
            if (tVar.f4880f.f4855a.containsKey(socketAddress2)) {
                ((k) tVar.f4880f.f4855a.get(socketAddress2)).a(this);
            }
        }
        this.f4873a.p(list);
    }

    @Override // h2.b
    public final AbstractC0218x q() {
        return this.f4873a;
    }

    public final void r() {
        this.f4875c = true;
        M m3 = this.f4876e;
        m0 m0Var = m0.f2532n;
        AbstractC0832d.d("The error status must not be OK", !m0Var.e());
        m3.a(new C0208m(EnumC0207l.f2500c, m0Var));
        this.f4877f.m(2, "Subchannel ejected: {0}", this);
    }

    @Override // h2.b
    public final String toString() {
        return "OutlierDetectionSubchannel{addresses=" + this.f4873a.b() + '}';
    }
}
