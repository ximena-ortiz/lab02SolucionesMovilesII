package F;

import L1.m;
import W0.C;
import W0.I;
import Y0.InterfaceC0179f;
import Z0.k;
import Z0.n;
import android.os.Bundle;
import c2.C0410b;
import c2.EnumC0409a;
import c2.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public boolean f553a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f554b;

    /* renamed from: c  reason: collision with root package name */
    public Object f555c;
    public Object d;

    public e(boolean z3) {
        this.f553a = z3;
    }

    public static Q0.e b(C c3, Q0.c cVar) {
        Q0.e eVar = new Q0.e(Collections.emptyList(), c3.a());
        Iterator it = cVar.iterator();
        while (it.hasNext()) {
            k kVar = (k) ((Map.Entry) it.next()).getValue();
            if (c3.g(kVar)) {
                eVar = eVar.f(kVar);
            }
        }
        return eVar;
    }

    public static boolean e(C c3, int i3, Q0.e eVar, n nVar) {
        boolean z3;
        k kVar;
        if (c3.f1778h != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        Q0.c cVar = eVar.f1313a;
        if (i3 != cVar.size()) {
            return true;
        }
        if (c3.f1779i == 1) {
            kVar = (k) cVar.i();
        } else {
            kVar = (k) cVar.j();
        }
        if (kVar == null) {
            return false;
        }
        if (!kVar.c() && !V.c(kVar.f2657f, 2) && kVar.f2655c.compareTo(nVar) <= 0) {
            return false;
        }
        return true;
    }

    public Q0.c a(Q0.e eVar, C c3, Z0.b bVar) {
        Q0.c l3 = ((m) this.f555c).l(c3, bVar, null);
        Iterator it = eVar.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                k kVar = (k) dVar.next();
                l3 = l3.l(kVar.f2653a, kVar);
            } else {
                return l3;
            }
        }
    }

    public void c(EnumC0409a... enumC0409aArr) {
        if (this.f553a) {
            String[] strArr = new String[enumC0409aArr.length];
            for (int i3 = 0; i3 < enumC0409aArr.length; i3++) {
                strArr[i3] = enumC0409aArr[i3].f3810a;
            }
            this.f555c = strArr;
            return;
        }
        throw new IllegalStateException("no cipher suites for cleartext connections");
    }

    public Bundle d(String str) {
        if (this.f554b) {
            Bundle bundle = (Bundle) this.d;
            if (bundle == null) {
                return null;
            }
            Bundle bundle2 = bundle.getBundle(str);
            Bundle bundle3 = (Bundle) this.d;
            if (bundle3 != null) {
                bundle3.remove(str);
            }
            Bundle bundle4 = (Bundle) this.d;
            if (bundle4 == null || bundle4.isEmpty()) {
                this.d = null;
            }
            return bundle2;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
    }

    public Q0.c f(C c3) {
        boolean z3;
        if (c3.h()) {
            return null;
        }
        I i3 = c3.i();
        int l3 = ((InterfaceC0179f) this.d).l(i3);
        boolean z4 = true;
        if (V.c(l3, 1)) {
            return null;
        }
        if (c3.f1778h != -1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && V.c(l3, 2)) {
            return f(c3.f(-1L));
        }
        List o3 = ((InterfaceC0179f) this.d).o(i3);
        if (o3 == null) {
            z4 = false;
        }
        AbstractC0708h.B("index manager must return results for partial and full indexes.", z4, new Object[0]);
        Q0.c j3 = ((m) this.f555c).j(o3);
        Z0.b f3 = ((InterfaceC0179f) this.d).f(i3);
        Q0.e b3 = b(c3, j3);
        if (e(c3, ((ArrayList) o3).size(), b3, f3.f2635a)) {
            return f(c3.f(-1L));
        }
        return a(b3, c3, f3);
    }

    public void g(String str, d dVar) {
        Object obj;
        h.f fVar = (h.f) this.f555c;
        h.c f3 = fVar.f(str);
        if (f3 != null) {
            obj = f3.f4812b;
        } else {
            h.c cVar = new h.c(str, dVar);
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
        if (((d) obj) == null) {
            return;
        }
        throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
    }

    public void h(l... lVarArr) {
        if (this.f553a) {
            if (lVarArr.length != 0) {
                String[] strArr = new String[lVarArr.length];
                for (int i3 = 0; i3 < lVarArr.length; i3++) {
                    strArr[i3] = lVarArr[i3].f3852a;
                }
                this.d = strArr;
                return;
            }
            throw new IllegalArgumentException("At least one TlsVersion is required");
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    public e(C0410b c0410b) {
        this.f553a = c0410b.f3812a;
        this.f555c = c0410b.f3813b;
        this.d = c0410b.f3814c;
        this.f554b = c0410b.d;
    }
}
