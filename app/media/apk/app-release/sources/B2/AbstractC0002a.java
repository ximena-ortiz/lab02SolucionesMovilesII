package B2;

import a.AbstractC0221a;
import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
import m2.EnumC0635a;
import x0.AbstractC0832d;
/* renamed from: B2.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0002a extends r0 implements InterfaceC0625d, C {

    /* renamed from: c  reason: collision with root package name */
    public final InterfaceC0630i f115c;

    public AbstractC0002a(InterfaceC0630i interfaceC0630i, boolean z3) {
        super(z3);
        z((InterfaceC0011e0) interfaceC0630i.get(B.f77b));
        this.f115c = interfaceC0630i.plus(this);
    }

    @Override // B2.r0
    public final void G(Object obj) {
        boolean z3;
        if (obj instanceof C0029u) {
            C0029u c0029u = (C0029u) obj;
            Throwable th = c0029u.f172a;
            if (C0029u.f171b.get(c0029u) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            N(th, z3);
            return;
        }
        O(obj);
    }

    public final void P(int i3, AbstractC0002a abstractC0002a, u2.p pVar) {
        int g3 = y.V.g(i3);
        if (g3 != 0) {
            if (g3 != 1) {
                if (g3 != 2) {
                    if (g3 == 3) {
                        try {
                            InterfaceC0630i interfaceC0630i = this.f115c;
                            Object m3 = G2.a.m(interfaceC0630i, null);
                            kotlin.jvm.internal.q.a(2, pVar);
                            Object invoke = pVar.invoke(abstractC0002a, this);
                            G2.a.g(interfaceC0630i, m3);
                            if (invoke != EnumC0635a.f5431a) {
                                resumeWith(invoke);
                                return;
                            }
                            return;
                        } catch (Throwable th) {
                            resumeWith(AbstractC0832d.n(th));
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                AbstractC0832d.t(((n2.a) pVar).create(abstractC0002a, this)).resumeWith(j2.i.f5311a);
                return;
            }
            return;
        }
        AbstractC0221a.E(pVar, abstractC0002a, this);
    }

    @Override // B2.C
    public final InterfaceC0630i d() {
        return this.f115c;
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return this.f115c;
    }

    @Override // B2.r0
    public final String m() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        Throwable a3 = j2.f.a(obj);
        if (a3 != null) {
            obj = new C0029u(a3, false);
        }
        Object C3 = C(obj);
        if (C3 == E.f84e) {
            return;
        }
        h(C3);
    }

    @Override // B2.r0
    public final void y(C0031w c0031w) {
        E.k(this.f115c, c0031w);
    }

    public void O(Object obj) {
    }

    public void N(Throwable th, boolean z3) {
    }
}
