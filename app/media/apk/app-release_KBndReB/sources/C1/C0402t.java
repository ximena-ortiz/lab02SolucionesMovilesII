package c1;

import W0.I;
import W1.C0173z;
import Y0.C0186m;
import Y0.G;
import Y0.W;
import Y1.m0;
import a1.C0231i;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.F0;
import com.google.protobuf.H;
import d1.C0514f;
import d1.EnumC0513e;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import n1.A0;
import n1.F;
import n1.v0;
import n1.w0;
import n1.x0;
import n1.z0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: c1.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0402t {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.f f3764a;

    /* renamed from: b  reason: collision with root package name */
    public final j1.c f3765b;

    /* renamed from: c  reason: collision with root package name */
    public final C0186m f3766c;
    public final C0390h d;

    /* renamed from: e  reason: collision with root package name */
    public final L1.m f3767e;

    /* renamed from: g  reason: collision with root package name */
    public final C0399q f3769g;

    /* renamed from: i  reason: collision with root package name */
    public final C0381D f3771i;

    /* renamed from: j  reason: collision with root package name */
    public final C0382E f3772j;

    /* renamed from: k  reason: collision with root package name */
    public N0.w f3773k;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3770h = false;

    /* renamed from: f  reason: collision with root package name */
    public final HashMap f3768f = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    public final ArrayDeque f3774l = new ArrayDeque();

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, c1.q] */
    public C0402t(Z0.f fVar, j1.c cVar, C0186m c0186m, C0390h c0390h, C0514f c0514f, L1.m mVar) {
        this.f3764a = fVar;
        this.f3765b = cVar;
        this.f3766c = c0186m;
        this.d = c0390h;
        this.f3767e = mVar;
        R1.d dVar = new R1.d(cVar, 14);
        ?? obj = new Object();
        obj.f3760e = c0514f;
        obj.f3761f = dVar;
        obj.f3757a = 1;
        obj.f3759c = true;
        this.f3769g = obj;
        C0400r c0400r = new C0400r(this);
        c0390h.getClass();
        this.f3771i = new C0381D(c0390h.f3725c, c0390h.f3724b, c0390h.f3723a, c0400r);
        C0401s c0401s = new C0401s(this);
        this.f3772j = new C0382E(c0390h.f3725c, c0390h.f3724b, c0390h.f3723a, c0401s);
        G g3 = new G(2, this, c0514f);
        synchronized (((ArrayList) mVar.f883g)) {
            ((ArrayList) mVar.f883g).add(g3);
        }
    }

    public final void a() {
        C0381D c0381d = this.f3771i;
        boolean d = c0381d.d();
        EnumC0403u enumC0403u = EnumC0403u.f3775a;
        if (d) {
            c0381d.a(enumC0403u, m0.f2523e);
        }
        C0382E c0382e = this.f3772j;
        if (c0382e.d()) {
            c0382e.a(enumC0403u, m0.f2523e);
        }
        ArrayDeque arrayDeque = this.f3774l;
        if (!arrayDeque.isEmpty()) {
            AbstractC0832d.s(1, "RemoteStore", "Stopping write stream with %d pending writes", Integer.valueOf(arrayDeque.size()));
            arrayDeque.clear();
        }
        this.f3773k = null;
    }

    public final void b() {
        this.f3770h = true;
        AbstractC0482m a3 = this.f3766c.f2355c.a();
        C0382E c0382e = this.f3772j;
        c0382e.getClass();
        a3.getClass();
        c0382e.f3695t = a3;
        if (g()) {
            i();
        } else {
            this.f3769g.e(1);
        }
        c();
    }

    public final void c() {
        int i3;
        C0382E c0382e;
        boolean z3;
        ArrayDeque arrayDeque = this.f3774l;
        if (arrayDeque.isEmpty()) {
            i3 = -1;
        } else {
            i3 = ((C0231i) arrayDeque.getLast()).f2699a;
        }
        while (true) {
            boolean z4 = this.f3770h;
            c0382e = this.f3772j;
            if (!z4 || arrayDeque.size() >= 10) {
                break;
            }
            C0231i d = this.f3766c.f2355c.d(i3);
            if (d == null) {
                if (arrayDeque.size() == 0 && c0382e.c() && c0382e.f3704b == null) {
                    c0382e.f3704b = c0382e.f3707f.b(c0382e.f3708g, AbstractC0384b.f3700o, c0382e.f3706e);
                }
            } else {
                if (this.f3770h && arrayDeque.size() < 10) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                AbstractC0708h.B("addToWritePipeline called when pipeline is full", z3, new Object[0]);
                arrayDeque.add(d);
                if (c0382e.c() && c0382e.f3694s) {
                    c0382e.j(d.d);
                }
                i3 = d.f2699a;
            }
        }
        if (h()) {
            AbstractC0708h.B("startWriteStream() called when shouldStartWriteStream() is false.", h(), new Object[0]);
            c0382e.g();
        }
    }

    public final void d(W w3) {
        Integer valueOf = Integer.valueOf(w3.f2320b);
        HashMap hashMap = this.f3768f;
        if (hashMap.containsKey(valueOf)) {
            return;
        }
        hashMap.put(valueOf, w3);
        if (g()) {
            i();
        } else if (this.f3771i.c()) {
            f(w3);
        }
    }

    public final void e(int i3) {
        this.f3773k.h(i3).f3785a++;
        C0381D c0381d = this.f3771i;
        AbstractC0708h.B("Unwatching targets requires an open stream", c0381d.c(), new Object[0]);
        n1.D A3 = F.A();
        A3.d();
        F.w((F) A3.f4420b, (String) c0381d.f3692r.f2208c);
        A3.d();
        F.y((F) A3.f4420b, i3);
        c0381d.i((F) A3.b());
    }

    public final void f(W w3) {
        String str;
        this.f3773k.h(w3.f2320b).f3785a++;
        if (!w3.f2324g.isEmpty() || w3.f2322e.compareTo(Z0.n.f2661b) > 0) {
            w3 = new W(w3.f2319a, w3.f2320b, w3.f2321c, w3.d, w3.f2322e, w3.f2323f, w3.f2324g, Integer.valueOf(this.f3765b.n(w3.f2320b).f1313a.size()));
        }
        C0381D c0381d = this.f3771i;
        AbstractC0708h.B("Watching queries requires an open stream", c0381d.c(), new Object[0]);
        n1.D A3 = F.A();
        C0173z c0173z = c0381d.f3692r;
        A3.d();
        F.w((F) A3.f4420b, (String) c0173z.f2208c);
        v0 B3 = A0.B();
        I i3 = w3.f2319a;
        if (i3.f()) {
            w0 z3 = x0.z();
            String O2 = C0173z.O((Z0.f) c0173z.f2207b, i3.d);
            z3.d();
            x0.v((x0) z3.f4420b, O2);
            B3.d();
            A0.w((A0) B3.f4420b, (x0) z3.b());
        } else {
            z0 N2 = c0173z.N(i3);
            B3.d();
            A0.v((A0) B3.f4420b, N2);
        }
        B3.d();
        A0.z((A0) B3.f4420b, w3.f2320b);
        AbstractC0482m abstractC0482m = w3.f2324g;
        boolean isEmpty = abstractC0482m.isEmpty();
        Z0.n nVar = w3.f2322e;
        if (isEmpty && nVar.compareTo(Z0.n.f2661b) > 0) {
            F0 P2 = C0173z.P(nVar.f2662a);
            B3.d();
            A0.y((A0) B3.f4420b, P2);
        } else {
            B3.d();
            A0.x((A0) B3.f4420b, abstractC0482m);
        }
        Integer num = w3.f2325h;
        if (num != null && (!abstractC0482m.isEmpty() || nVar.compareTo(Z0.n.f2661b) > 0)) {
            H y3 = com.google.protobuf.I.y();
            int intValue = num.intValue();
            y3.d();
            com.google.protobuf.I.v((com.google.protobuf.I) y3.f4420b, intValue);
            B3.d();
            A0.A((A0) B3.f4420b, (com.google.protobuf.I) y3.b());
        }
        A3.d();
        F.x((F) A3.f4420b, (A0) B3.b());
        Y0.A a3 = w3.d;
        int ordinal = a3.ordinal();
        HashMap hashMap = null;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        str = "limbo-document";
                    } else {
                        AbstractC0708h.r("Unrecognized query purpose: %s", a3);
                        throw null;
                    }
                } else {
                    str = "existence-filter-mismatch-bloom";
                }
            } else {
                str = "existence-filter-mismatch";
            }
        } else {
            str = null;
        }
        if (str != null) {
            hashMap = new HashMap(1);
            hashMap.put("goog-listen-tags", str);
        }
        if (hashMap != null) {
            A3.d();
            F.v((F) A3.f4420b).putAll(hashMap);
        }
        c0381d.i((F) A3.b());
    }

    public final boolean g() {
        if (this.f3770h && !this.f3771i.d() && !this.f3768f.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if (this.f3770h && !this.f3772j.d() && !this.f3774l.isEmpty()) {
            return true;
        }
        return false;
    }

    public final void i() {
        AbstractC0708h.B("startWatchStream() called when shouldStartWatchStream() is false.", g(), new Object[0]);
        this.f3773k = new N0.w(this.f3764a, this);
        this.f3771i.g();
        C0399q c0399q = this.f3769g;
        if (c0399q.f3758b == 0) {
            boolean z3 = true;
            c0399q.d(1);
            if (((A1.b) c0399q.d) != null) {
                z3 = false;
            }
            AbstractC0708h.B("onlineStateTimer shouldn't be started yet", z3, new Object[0]);
            c0399q.d = ((C0514f) c0399q.f3760e).b(EnumC0513e.f4641f, 10000L, new G1.b(c0399q, 15));
        }
    }

    public final void j(int i3) {
        boolean z3;
        HashMap hashMap = this.f3768f;
        if (((W) hashMap.remove(Integer.valueOf(i3))) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("stopListening called on target no currently watched: %d", z3, Integer.valueOf(i3));
        C0381D c0381d = this.f3771i;
        if (c0381d.c()) {
            e(i3);
        }
        if (hashMap.isEmpty()) {
            if (c0381d.c()) {
                if (c0381d.c() && c0381d.f3704b == null) {
                    c0381d.f3704b = c0381d.f3707f.b(c0381d.f3708g, AbstractC0384b.f3700o, c0381d.f3706e);
                }
            } else if (this.f3770h) {
                this.f3769g.e(1);
            }
        }
    }
}
