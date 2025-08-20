package W0;

import java.util.ArrayList;
import n1.H0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class u extends C0138k {
    public final /* synthetic */ int d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f1900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Z0.j jVar, EnumC0137j enumC0137j, H0 h02) {
        super(jVar, enumC0137j, h02);
        this.d = 2;
        AbstractC0708h.B("KeyFieldFilter expects a ReferenceValue", Z0.o.i(h02), new Object[0]);
        this.f1900e = Z0.h.c(h02.O());
    }

    public static ArrayList h(EnumC0137j enumC0137j, H0 h02) {
        boolean z3;
        if (enumC0137j != EnumC0137j.IN && enumC0137j != EnumC0137j.NOT_IN) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("extractDocumentKeysFromArrayValue requires IN or NOT_IN operators", z3, new Object[0]);
        AbstractC0708h.B("KeyFieldInFilter/KeyFieldNotInFilter expects an ArrayValue", Z0.o.f(h02), new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (H0 h03 : h02.G().a()) {
            AbstractC0708h.B(z.h(new StringBuilder("Comparing on key with "), enumC0137j.f1871a, ", but an array value was not a ReferenceValue"), Z0.o.i(h03), new Object[0]);
            arrayList.add(Z0.h.c(h03.O()));
        }
        return arrayList;
    }

    @Override // W0.C0138k, W0.AbstractC0139l
    public final boolean d(Z0.k kVar) {
        switch (this.d) {
            case 0:
                return ((ArrayList) this.f1900e).contains(kVar.f2653a);
            case 1:
                return !((ArrayList) this.f1900e).contains(kVar.f2653a);
            default:
                return g(kVar.f2653a.compareTo((Z0.h) this.f1900e));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public u(Z0.j r1, n1.H0 r2, int r3) {
        /*
            r0 = this;
            r0.d = r3
            switch(r3) {
                case 1: goto L19;
                default: goto L5;
            }
        L5:
            W0.j r3 = W0.EnumC0137j.IN
            r0.<init>(r1, r3, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f1900e = r1
            java.util.ArrayList r2 = h(r3, r2)
            r1.addAll(r2)
            return
        L19:
            W0.j r3 = W0.EnumC0137j.NOT_IN
            r0.<init>(r1, r3, r2)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f1900e = r1
            java.util.ArrayList r2 = h(r3, r2)
            r1.addAll(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.u.<init>(Z0.j, n1.H0, int):void");
    }
}
