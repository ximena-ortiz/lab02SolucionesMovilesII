package B2;

import l2.InterfaceC0625d;
import l2.InterfaceC0630i;
/* loaded from: classes.dex */
public final class F0 extends G2.t {

    /* renamed from: e  reason: collision with root package name */
    public final ThreadLocal f93e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public F0(l2.InterfaceC0630i r3, l2.InterfaceC0625d r4) {
        /*
            r2 = this;
            B2.G0 r0 = B2.G0.f95a
            l2.g r1 = r3.get(r0)
            if (r1 != 0) goto Ld
            l2.i r0 = r3.plus(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f93e = r0
            l2.i r4 = r4.getContext()
            l2.e r0 = l2.C0626e.f5425a
            l2.g r4 = r4.get(r0)
            boolean r4 = r4 instanceof B2.A
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = G2.a.m(r3, r4)
            G2.a.g(r3, r4)
            r2.R(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B2.F0.<init>(l2.i, l2.d):void");
    }

    public final boolean Q() {
        boolean z3;
        if (this.threadLocalIsSet && this.f93e.get() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f93e.remove();
        return !z3;
    }

    public final void R(InterfaceC0630i interfaceC0630i, Object obj) {
        this.threadLocalIsSet = true;
        this.f93e.set(new j2.d(interfaceC0630i, obj));
    }

    @Override // G2.t, B2.r0
    public final void h(Object obj) {
        if (this.threadLocalIsSet) {
            j2.d dVar = (j2.d) this.f93e.get();
            if (dVar != null) {
                G2.a.g((InterfaceC0630i) dVar.f5303a, dVar.f5304b);
            }
            this.f93e.remove();
        }
        Object r3 = E.r(obj);
        InterfaceC0625d interfaceC0625d = this.d;
        InterfaceC0630i context = interfaceC0625d.getContext();
        F0 f02 = null;
        Object m3 = G2.a.m(context, null);
        if (m3 != G2.a.f639f) {
            f02 = E.v(interfaceC0625d, context, m3);
        }
        try {
            this.d.resumeWith(r3);
        } finally {
            if (f02 == null || f02.Q()) {
                G2.a.g(context, m3);
            }
        }
    }
}
