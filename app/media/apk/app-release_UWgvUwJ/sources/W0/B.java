package W0;

import Y1.k0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import n1.H0;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class B implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1768a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1769b;

    public B(k0 k0Var) {
        this.f1769b = k0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i3;
        boolean z3;
        int a3;
        int b3;
        switch (this.f1768a) {
            case 0:
                Z0.k kVar = (Z0.k) obj;
                Z0.k kVar2 = (Z0.k) obj2;
                Iterator it = ((List) this.f1769b).iterator();
                do {
                    i3 = 0;
                    if (it.hasNext()) {
                        A a4 = (A) it.next();
                        a4.getClass();
                        Z0.j jVar = Z0.j.f2651b;
                        Z0.j jVar2 = a4.f1767b;
                        boolean equals = jVar2.equals(jVar);
                        int i4 = a4.f1766a;
                        if (equals) {
                            a3 = z.a(i4);
                            b3 = kVar.f2653a.compareTo(kVar2.f2653a);
                        } else {
                            H0 f3 = kVar.f2656e.f(jVar2);
                            H0 f4 = kVar2.f2656e.f(jVar2);
                            if (f3 != null && f4 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            AbstractC0708h.B("Trying to compare documents on fields that don't exist.", z3, new Object[0]);
                            a3 = z.a(i4);
                            b3 = Z0.o.b(f3, f4);
                        }
                        i3 = b3 * a3;
                    }
                    return i3;
                } while (i3 == 0);
                return i3;
            default:
                k0 k0Var = (k0) this.f1769b;
                int d = k0Var.d(obj) - k0Var.d(obj2);
                if (d == 0) {
                    return obj.getClass().getName().compareTo(obj2.getClass().getName());
                }
                return d;
        }
    }

    public B(List list) {
        boolean z3;
        Iterator it = list.iterator();
        loop0: while (true) {
            z3 = false;
            while (it.hasNext()) {
                z3 = (z3 || ((A) it.next()).f1767b.equals(Z0.j.f2651b)) ? true : z3;
            }
        }
        if (z3) {
            this.f1769b = list;
            return;
        }
        throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
    }
}
