package c1;

import T0.G;
import W0.H;
import Y0.C0186m;
import Y1.l0;
import Y1.m0;
import a1.C0231i;
import com.google.protobuf.C0480l;
import java.util.ArrayDeque;
import java.util.HashSet;
import n1.L0;
import n1.N0;
import p0.AbstractC0708h;
import x0.AbstractC0832d;
/* renamed from: c1.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0401s implements InterfaceC0404v {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0402t f3763a;

    public C0401s(C0402t c0402t) {
        this.f3763a = c0402t;
    }

    @Override // c1.InterfaceC0404v
    public final void a() {
        C0382E c0382e = this.f3763a.f3772j;
        AbstractC0708h.B("Writing handshake requires an opened stream", c0382e.c(), new Object[0]);
        AbstractC0708h.B("Handshake already completed", !c0382e.f3694s, new Object[0]);
        L0 z3 = N0.z();
        z3.d();
        N0.v((N0) z3.f4420b, (String) c0382e.f3693r.f2208c);
        c0382e.i((N0) z3.b());
    }

    @Override // c1.InterfaceC0404v
    public final void b(m0 m0Var) {
        C0402t c0402t = this.f3763a;
        c0402t.getClass();
        if (m0Var.e()) {
            AbstractC0708h.B("Write stream was stopped gracefully while still needed.", !c0402t.h(), new Object[0]);
        }
        boolean e3 = m0Var.e();
        C0382E c0382e = c0402t.f3772j;
        if (!e3) {
            ArrayDeque arrayDeque = c0402t.f3774l;
            if (!arrayDeque.isEmpty()) {
                boolean z3 = c0382e.f3694s;
                l0 l0Var = m0Var.f2535a;
                if (z3) {
                    AbstractC0708h.B("Handling write error with status OK.", !m0Var.e(), new Object[0]);
                    HashSet hashSet = C0390h.d;
                    if (C0390h.a((G) G.f1597o.get(l0Var.f2519a, G.UNKNOWN)) && !l0Var.equals(l0.ABORTED)) {
                        c0382e.b();
                        int i3 = ((C0231i) arrayDeque.poll()).f2699a;
                        H e4 = ((W0.y) c0402t.f3765b.f5300b).e();
                        e4.a("handleRejectedWrite");
                        C0186m c0186m = e4.f1792a;
                        Q0.c cVar = (Q0.c) c0186m.f2353a.R("Reject batch", new U0.c(c0186m, i3));
                        if (!cVar.isEmpty()) {
                            H.e(m0Var, "Write failed at %s", ((Z0.h) cVar.j()).f2648a);
                        }
                        e4.f(i3, m0Var);
                        e4.j(i3);
                        e4.b(cVar, null);
                        c0402t.c();
                    }
                } else {
                    AbstractC0708h.B("Handling write error with status OK.", !m0Var.e(), new Object[0]);
                    HashSet hashSet2 = C0390h.d;
                    if (C0390h.a((G) G.f1597o.get(l0Var.f2519a, G.UNKNOWN))) {
                        AbstractC0832d.s(1, "RemoteStore", "RemoteStore error before completed handshake; resetting stream token %s: %s", d1.r.j(c0382e.f3695t), m0Var);
                        C0480l c0480l = C0382E.u;
                        c0480l.getClass();
                        c0382e.f3695t = c0480l;
                        C0186m c0186m2 = c0402t.f3766c;
                        c0186m2.f2353a.S("Set stream token", new E.g(23, c0186m2, c0480l));
                    }
                }
            }
        }
        if (c0402t.h()) {
            AbstractC0708h.B("startWriteStream() called when shouldStartWriteStream() is false.", c0402t.h(), new Object[0]);
            c0382e.g();
        }
    }
}
