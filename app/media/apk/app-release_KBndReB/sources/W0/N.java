package W0;

import c1.C0405w;
import e0.C0545i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public final C f1825a;

    /* renamed from: b  reason: collision with root package name */
    public int f1826b = 1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1827c;
    public Z0.i d;

    /* renamed from: e  reason: collision with root package name */
    public Q0.e f1828e;

    /* renamed from: f  reason: collision with root package name */
    public Q0.e f1829f;

    /* renamed from: g  reason: collision with root package name */
    public Q0.e f1830g;

    public N(C c3, Q0.e eVar) {
        this.f1825a = c3;
        this.d = new Z0.i(Z0.g.f2645a, new Q0.e(Collections.emptyList(), new M(c3.a(), 1)));
        this.f1828e = eVar;
        Q0.e eVar2 = Z0.h.f2647c;
        this.f1829f = eVar2;
        this.f1830g = eVar2;
    }

    public static int b(C0133f c0133f) {
        int ordinal = c0133f.f1851a.ordinal();
        if (ordinal != 0) {
            int i3 = 1;
            if (ordinal != 1) {
                i3 = 2;
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        return 2;
                    }
                    throw new IllegalArgumentException("Unknown change type: " + c0133f.f1851a);
                }
            }
            return i3;
        }
        return 0;
    }

    public final B.d a(E0.f fVar, C0405w c0405w, boolean z3) {
        List list;
        Z0.k kVar;
        int i3;
        boolean z4;
        boolean z5;
        boolean z6;
        O o3;
        AbstractC0708h.B("Cannot apply changes that need a refill", !fVar.f492c, new Object[0]);
        Z0.i iVar = this.d;
        this.d = (Z0.i) fVar.f491b;
        this.f1830g = (Q0.e) fVar.f493e;
        C0545i c0545i = (C0545i) fVar.d;
        c0545i.getClass();
        ArrayList arrayList = new ArrayList(((TreeMap) c0545i.f4759b).values());
        Collections.sort(arrayList, new M(this, 0));
        if (c0405w != null) {
            Iterator it = c0405w.f3783c.iterator();
            while (true) {
                Q0.d dVar = (Q0.d) it;
                if (!((Iterator) dVar.f1312b).hasNext()) {
                    break;
                }
                this.f1828e = this.f1828e.f((Z0.h) dVar.next());
            }
            Iterator it2 = c0405w.d.iterator();
            while (true) {
                Q0.d dVar2 = (Q0.d) it2;
                if (!((Iterator) dVar2.f1312b).hasNext()) {
                    break;
                }
                Z0.h hVar = (Z0.h) dVar2.next();
                AbstractC0708h.B("Modified document %s not found in view.", this.f1828e.f1313a.f(hVar), hVar);
            }
            Iterator it3 = c0405w.f3784e.iterator();
            while (true) {
                Q0.d dVar3 = (Q0.d) it3;
                if (!((Iterator) dVar3.f1312b).hasNext()) {
                    break;
                }
                this.f1828e = this.f1828e.h((Z0.h) dVar3.next());
            }
            this.f1827c = c0405w.f3782b;
        }
        if (z3) {
            list = Collections.emptyList();
        } else if (!this.f1827c) {
            list = Collections.emptyList();
        } else {
            Q0.e eVar = this.f1829f;
            this.f1829f = Z0.h.f2647c;
            Iterator it4 = this.d.f2650b.iterator();
            while (true) {
                Q0.d dVar4 = (Q0.d) it4;
                if (!((Iterator) dVar4.f1312b).hasNext()) {
                    break;
                }
                Z0.k kVar2 = (Z0.k) dVar4.next();
                Z0.h hVar2 = kVar2.f2653a;
                if (!this.f1828e.f1313a.f(hVar2) && (kVar = (Z0.k) this.d.f2649a.g(hVar2)) != null && !kVar.c()) {
                    this.f1829f = this.f1829f.f(kVar2.f2653a);
                }
            }
            ArrayList arrayList2 = new ArrayList(this.f1829f.f1313a.size() + eVar.f1313a.size());
            Iterator it5 = eVar.iterator();
            while (true) {
                Q0.d dVar5 = (Q0.d) it5;
                if (!((Iterator) dVar5.f1312b).hasNext()) {
                    break;
                }
                Z0.h hVar3 = (Z0.h) dVar5.next();
                if (!this.f1829f.f1313a.f(hVar3)) {
                    arrayList2.add(new w(v.f1902b, hVar3));
                }
            }
            Iterator it6 = this.f1829f.iterator();
            while (true) {
                Q0.d dVar6 = (Q0.d) it6;
                if (!((Iterator) dVar6.f1312b).hasNext()) {
                    break;
                }
                Z0.h hVar4 = (Z0.h) dVar6.next();
                if (!eVar.f1313a.f(hVar4)) {
                    arrayList2.add(new w(v.f1901a, hVar4));
                }
            }
            list = arrayList2;
        }
        if (this.f1829f.f1313a.size() == 0 && this.f1827c && !z3) {
            i3 = 3;
        } else {
            i3 = 2;
        }
        if (i3 != this.f1826b) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.f1826b = i3;
        if (arrayList.size() == 0 && !z4) {
            o3 = null;
        } else {
            if (i3 == 2) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (c0405w == null || c0405w.f3781a.isEmpty()) {
                z6 = false;
            } else {
                z6 = true;
            }
            o3 = new O(this.f1825a, (Z0.i) fVar.f491b, iVar, arrayList, z5, (Q0.e) fVar.f493e, z4, false, z6);
        }
        return new B.d(29, o3, list);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f7, code lost:
        if (r3.c() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x010f, code lost:
        if (r5.a().compare(r3, r8) > 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011b, code lost:
        if (r5.a().compare(r3, r13) < 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014b, code lost:
        if (r13 == null) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final E0.f c(Q0.c r21, E0.f r22) {
        /*
            Method dump skipped, instructions count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.N.c(Q0.c, E0.f):E0.f");
    }
}
