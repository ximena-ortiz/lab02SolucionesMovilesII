package W0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p0.AbstractC0708h;
import y.V;
/* loaded from: classes.dex */
public final class C {

    /* renamed from: l  reason: collision with root package name */
    public static final A f1770l;

    /* renamed from: m  reason: collision with root package name */
    public static final A f1771m;

    /* renamed from: a  reason: collision with root package name */
    public final List f1772a;

    /* renamed from: b  reason: collision with root package name */
    public List f1773b;

    /* renamed from: c  reason: collision with root package name */
    public I f1774c;
    public I d;

    /* renamed from: e  reason: collision with root package name */
    public final List f1775e;

    /* renamed from: f  reason: collision with root package name */
    public final Z0.m f1776f;

    /* renamed from: g  reason: collision with root package name */
    public final String f1777g;

    /* renamed from: h  reason: collision with root package name */
    public final long f1778h;

    /* renamed from: i  reason: collision with root package name */
    public final int f1779i;

    /* renamed from: j  reason: collision with root package name */
    public final C0130c f1780j;

    /* renamed from: k  reason: collision with root package name */
    public final C0130c f1781k;

    static {
        Z0.j jVar = Z0.j.f2651b;
        f1770l = new A(1, jVar);
        f1771m = new A(2, jVar);
    }

    public C(Z0.m mVar, String str, List list, List list2, long j3, int i3, C0130c c0130c, C0130c c0130c2) {
        this.f1776f = mVar;
        this.f1777g = str;
        this.f1772a = list2;
        this.f1775e = list;
        this.f1778h = j3;
        this.f1779i = i3;
        this.f1780j = c0130c;
        this.f1781k = c0130c2;
    }

    public final B a() {
        return new B(d());
    }

    public final C b(AbstractC0139l abstractC0139l) {
        AbstractC0708h.B("No filter is allowed for document query", !e(), new Object[0]);
        ArrayList arrayList = new ArrayList(this.f1775e);
        arrayList.add(abstractC0139l);
        return new C(this.f1776f, this.f1777g, arrayList, this.f1772a, this.f1778h, this.f1779i, this.f1780j, this.f1781k);
    }

    public final TreeSet c() {
        TreeSet treeSet = new TreeSet();
        for (AbstractC0139l abstractC0139l : this.f1775e) {
            for (C0138k c0138k : abstractC0139l.c()) {
                if (c0138k.f()) {
                    treeSet.add(c0138k.f1874c);
                }
            }
        }
        return treeSet;
    }

    public final synchronized List d() {
        int i3;
        A a3;
        try {
            if (this.f1773b == null) {
                ArrayList arrayList = new ArrayList();
                HashSet hashSet = new HashSet();
                for (A a4 : this.f1772a) {
                    arrayList.add(a4);
                    hashSet.add(a4.f1767b.c());
                }
                if (this.f1772a.size() > 0) {
                    List list = this.f1772a;
                    i3 = ((A) list.get(list.size() - 1)).f1766a;
                } else {
                    i3 = 1;
                }
                Iterator it = c().iterator();
                while (it.hasNext()) {
                    Z0.j jVar = (Z0.j) it.next();
                    if (!hashSet.contains(jVar.c()) && !jVar.equals(Z0.j.f2651b)) {
                        arrayList.add(new A(i3, jVar));
                    }
                }
                if (!hashSet.contains(Z0.j.f2651b.c())) {
                    if (V.c(i3, 1)) {
                        a3 = f1770l;
                    } else {
                        a3 = f1771m;
                    }
                    arrayList.add(a3);
                }
                this.f1773b = Collections.unmodifiableList(arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1773b;
    }

    public final boolean e() {
        if (Z0.h.e(this.f1776f) && this.f1777g == null && this.f1775e.isEmpty()) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C.class != obj.getClass()) {
            return false;
        }
        C c3 = (C) obj;
        if (this.f1779i != c3.f1779i) {
            return false;
        }
        return i().equals(c3.i());
    }

    public final C f(long j3) {
        return new C(this.f1776f, this.f1777g, this.f1775e, this.f1772a, j3, 1, this.f1780j, this.f1781k);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
        if (r3.i(r0) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0056, code lost:
        if (r3.f2642a.size() == (r0.f2642a.size() - 1)) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(Z0.k r9) {
        /*
            r8 = this;
            boolean r0 = r9.d()
            r1 = 0
            if (r0 == 0) goto Ld6
            Z0.h r0 = r9.f2653a
            Z0.m r0 = r0.f2648a
            r2 = 1
            Z0.m r3 = r8.f1776f
            java.lang.String r4 = r8.f1777g
            if (r4 == 0) goto L38
            java.util.List r5 = r0.f2642a
            int r5 = r5.size()
            r6 = 2
            if (r5 < r6) goto L36
            java.util.List r5 = r0.f2642a
            int r7 = r5.size()
            int r7 = r7 - r6
            java.lang.Object r5 = r5.get(r7)
            java.lang.String r5 = (java.lang.String) r5
            boolean r4 = r5.equals(r4)
            if (r4 == 0) goto L36
            boolean r0 = r3.i(r0)
            if (r0 == 0) goto L36
        L34:
            r0 = r2
            goto L59
        L36:
            r0 = r1
            goto L59
        L38:
            boolean r4 = Z0.h.e(r3)
            if (r4 == 0) goto L43
            boolean r0 = r3.equals(r0)
            goto L59
        L43:
            boolean r4 = r3.i(r0)
            if (r4 == 0) goto L36
            java.util.List r3 = r3.f2642a
            int r3 = r3.size()
            java.util.List r0 = r0.f2642a
            int r0 = r0.size()
            int r0 = r0 - r2
            if (r3 != r0) goto L36
            goto L34
        L59:
            if (r0 == 0) goto Ld6
            java.util.List r0 = r8.d()
            java.util.Iterator r0 = r0.iterator()
        L63:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L85
            java.lang.Object r3 = r0.next()
            W0.A r3 = (W0.A) r3
            Z0.j r4 = r3.f1767b
            Z0.j r5 = Z0.j.f2651b
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L63
            Z0.l r4 = r9.f2656e
            Z0.j r3 = r3.f1767b
            n1.H0 r3 = r4.f(r3)
            if (r3 != 0) goto L63
            r0 = r1
            goto L86
        L85:
            r0 = r2
        L86:
            if (r0 == 0) goto Ld6
            java.util.List r0 = r8.f1775e
            java.util.Iterator r0 = r0.iterator()
        L8e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto La2
            java.lang.Object r3 = r0.next()
            W0.l r3 = (W0.AbstractC0139l) r3
            boolean r3 = r3.d(r9)
            if (r3 != 0) goto L8e
            r0 = r1
            goto La3
        La2:
            r0 = r2
        La3:
            if (r0 == 0) goto Ld6
            W0.c r0 = r8.f1780j
            if (r0 == 0) goto Lbd
            java.util.List r3 = r8.d()
            int r3 = r0.a(r3, r9)
            boolean r0 = r0.f1842a
            if (r0 == 0) goto Lb8
            if (r3 > 0) goto Lbb
            goto Lbd
        Lb8:
            if (r3 >= 0) goto Lbb
            goto Lbd
        Lbb:
            r9 = r1
            goto Ld3
        Lbd:
            W0.c r0 = r8.f1781k
            if (r0 == 0) goto Ld2
            java.util.List r3 = r8.d()
            int r9 = r0.a(r3, r9)
            boolean r0 = r0.f1842a
            if (r0 == 0) goto Ld0
            if (r9 < 0) goto Lbb
            goto Ld2
        Ld0:
            if (r9 <= 0) goto Lbb
        Ld2:
            r9 = r2
        Ld3:
            if (r9 == 0) goto Ld6
            r1 = r2
        Ld6:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: W0.C.g(Z0.k):boolean");
    }

    public final boolean h() {
        if (!this.f1775e.isEmpty() || this.f1778h != -1 || this.f1780j != null || this.f1781k != null) {
            return false;
        }
        List list = this.f1772a;
        if (!list.isEmpty() && (list.size() != 1 || !((A) list.get(0)).f1767b.equals(Z0.j.f2651b))) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return V.g(this.f1779i) + (i().hashCode() * 31);
    }

    public final synchronized I i() {
        try {
            if (this.f1774c == null) {
                this.f1774c = j(d());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f1774c;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.lang.Object] */
    public final synchronized I j(List list) {
        C0130c c0130c;
        if (this.f1779i == 1) {
            return new I(this.f1776f, this.f1777g, this.f1775e, list, this.f1778h, this.f1780j, this.f1781k);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A a3 = (A) it.next();
            int i3 = 2;
            if (a3.f1766a == 2) {
                i3 = 1;
            }
            arrayList.add(new A(i3, a3.f1767b));
        }
        C0130c c0130c2 = this.f1781k;
        C0130c c0130c3 = null;
        if (c0130c2 != null) {
            c0130c = new C0130c(c0130c2.f1843b, c0130c2.f1842a);
        } else {
            c0130c = null;
        }
        C0130c c0130c4 = this.f1780j;
        if (c0130c4 != null) {
            c0130c3 = new C0130c(c0130c4.f1843b, c0130c4.f1842a);
        }
        return new I(this.f1776f, this.f1777g, this.f1775e, arrayList, this.f1778h, c0130c, c0130c3);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Query(target=");
        sb.append(i().toString());
        sb.append(";limitType=");
        int i3 = this.f1779i;
        if (i3 != 1) {
            if (i3 == 2) {
                str = "LIMIT_TO_LAST";
            } else {
                throw null;
            }
        } else {
            str = "LIMIT_TO_FIRST";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }

    public C(Z0.m mVar, String str) {
        this(mVar, str, Collections.emptyList(), Collections.emptyList(), -1L, 1, null, null);
    }
}
