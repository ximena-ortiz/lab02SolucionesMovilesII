package W0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public final C f1782a;

    /* renamed from: b  reason: collision with root package name */
    public final C0134g f1783b;

    /* renamed from: c  reason: collision with root package name */
    public final C0129b f1784c;
    public boolean d = false;

    /* renamed from: e  reason: collision with root package name */
    public int f1785e = 1;

    /* renamed from: f  reason: collision with root package name */
    public O f1786f;

    public D(C c3, C0134g c0134g, C0129b c0129b) {
        this.f1782a = c3;
        this.f1784c = c0129b;
        this.f1783b = c0134g;
    }

    public final boolean a() {
        return !V.c(this.f1783b.d, 2);
    }

    public final boolean b(O o3) {
        boolean z3;
        O o4;
        boolean z4;
        boolean z5;
        boolean z6 = true;
        if (o3.d.isEmpty() && !o3.f1836g) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("We got a new snapshot with no changes?", z3, new Object[0]);
        C0134g c0134g = this.f1783b;
        if (!c0134g.f1853a) {
            ArrayList arrayList = new ArrayList();
            Iterator it = o3.d.iterator();
            while (it.hasNext()) {
                C0133f c0133f = (C0133f) it.next();
                if (c0133f.f1851a != EnumC0132e.d) {
                    arrayList.add(c0133f);
                }
            }
            o3 = new O(o3.f1831a, o3.f1832b, o3.f1833c, arrayList, o3.f1834e, o3.f1835f, o3.f1836g, true, o3.f1838i);
        }
        if (!this.d) {
            if (d(o3, this.f1785e)) {
                c(o3);
            }
            z6 = false;
        } else {
            if (!o3.d.isEmpty()) {
                z5 = true;
            } else {
                if (this.f1786f != null && (!o4.f1835f.f1313a.isEmpty()) != (!o3.f1835f.f1313a.isEmpty())) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (!o3.f1836g && !z4) {
                    z5 = false;
                } else {
                    z5 = c0134g.f1854b;
                }
            }
            if (z5) {
                this.f1784c.a(o3, null);
            }
            z6 = false;
        }
        this.f1786f = o3;
        return z6;
    }

    public final void c(O o3) {
        AbstractC0708h.B("Trying to raise initial event for second time", !this.d, new Object[0]);
        C c3 = o3.f1831a;
        ArrayList arrayList = new ArrayList();
        Z0.i iVar = o3.f1832b;
        Iterator it = iVar.f2650b.iterator();
        while (true) {
            Q0.d dVar = (Q0.d) it;
            if (((Iterator) dVar.f1312b).hasNext()) {
                arrayList.add(new C0133f(EnumC0132e.f1848b, (Z0.k) dVar.next()));
            } else {
                O o4 = new O(c3, iVar, new Z0.i(Z0.g.f2645a, new Q0.e(Collections.emptyList(), new M(c3.a(), 1))), arrayList, o3.f1834e, o3.f1835f, true, o3.f1837h, o3.f1838i);
                this.d = true;
                this.f1784c.a(o4, null);
                return;
            }
        }
    }

    public final boolean d(O o3, int i3) {
        AbstractC0708h.B("Determining whether to raise first event but already had first event.", !this.d, new Object[0]);
        if (!o3.f1834e || !a()) {
            return true;
        }
        boolean c3 = V.c(i3, 3);
        if (this.f1783b.f1855c && !c3) {
            AbstractC0708h.B("Waiting for sync, but snapshot is not from cache", o3.f1834e, new Object[0]);
            return false;
        } else if (!o3.f1832b.f2649a.isEmpty() || o3.f1838i || V.c(i3, 3)) {
            return true;
        } else {
            return false;
        }
    }
}
