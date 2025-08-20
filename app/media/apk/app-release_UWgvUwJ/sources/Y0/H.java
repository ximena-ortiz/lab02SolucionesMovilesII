package Y0;

import W0.AbstractC0139l;
import W0.C0130c;
import W0.C0131d;
import W0.C0138k;
import W0.EnumC0137j;
import a.AbstractC0221a;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Pair;
import d1.InterfaceC0517i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.TreeSet;
import l1.C0615a;
import l1.C0617c;
import l1.C0619e;
import l1.C0621g;
import l1.EnumC0618d;
import n1.H0;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class H implements InterfaceC0179f {

    /* renamed from: m  reason: collision with root package name */
    public static final byte[] f2273m = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    public final O f2274a;

    /* renamed from: b  reason: collision with root package name */
    public final D1.i f2275b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2276c;
    public final HashMap d = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    public final d0.j f2277g = new d0.j(11);

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f2278h = new HashMap();

    /* renamed from: i  reason: collision with root package name */
    public final PriorityQueue f2279i = new PriorityQueue(10, new C0176c(3));

    /* renamed from: j  reason: collision with root package name */
    public boolean f2280j = false;

    /* renamed from: k  reason: collision with root package name */
    public int f2281k = -1;

    /* renamed from: l  reason: collision with root package name */
    public long f2282l = -1;

    public H(O o3, D1.i iVar, U0.e eVar) {
        this.f2274a = o3;
        this.f2275b = iVar;
        String str = eVar.f1731a;
        this.f2276c = str == null ? "" : str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
        if (Z0.o.f(r5) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
        r7 = new java.util.ArrayList(r0);
        r0 = new java.util.ArrayList();
        r8 = r5.G().a().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
        if (r8.hasNext() == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
        r10 = (n1.H0) r8.next();
        r11 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b0, code lost:
        if (r11.hasNext() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
        r14 = new X0.c();
        r13 = ((X0.c) r11.next()).f2240a;
        r13 = java.util.Arrays.copyOf(r13.f2245a, r13.f2246b);
        r15 = r14.f2240a;
        r15.a(r13.length);
        r4 = r13.length;
        r22 = r1;
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d1, code lost:
        if (r1 >= r4) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d3, code lost:
        r16 = r13[r1];
        r17 = r2;
        r2 = r15.f2245a;
        r18 = r3;
        r3 = r15.f2246b;
        r15.f2246b = r3 + 1;
        r2[r3] = r16;
        r1 = r1 + 1;
        r2 = r17;
        r3 = r18;
        r4 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ee, code lost:
        r1 = r14.a(r12);
        w0.AbstractC0822g.x(r10, r1);
        r1.d0();
        r0.add(r14);
        r1 = r22;
        r2 = r2;
        r3 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0106, code lost:
        r22 = r1;
        r17 = r2;
        r18 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] e(Z0.a r20, W0.I r21, java.util.Collection r22) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.H.e(Z0.a, W0.I, java.util.Collection):java.lang.Object[]");
    }

    public static Z0.b m(Collection collection) {
        AbstractC0708h.B("Found empty index group when looking for least recent index offset.", !collection.isEmpty(), new Object[0]);
        Iterator it = collection.iterator();
        Z0.b bVar = ((Z0.a) it.next()).d.f2639b;
        int i3 = bVar.f2637c;
        while (it.hasNext()) {
            Z0.b bVar2 = ((Z0.a) it.next()).d.f2639b;
            if (bVar2.compareTo(bVar) < 0) {
                bVar = bVar2;
            }
            i3 = Math.max(bVar2.f2637c, i3);
        }
        return new Z0.b(bVar.f2635a, bVar.f2636b, i3);
    }

    @Override // Y0.InterfaceC0179f
    public final void a(String str, Z0.b bVar) {
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        this.f2282l++;
        for (Z0.a aVar : i(str)) {
            Z0.a aVar2 = new Z0.a(aVar.f2631a, aVar.f2632b, aVar.f2633c, new Z0.c(this.f2282l, bVar));
            Integer valueOf = Integer.valueOf(aVar.f2631a);
            Long valueOf2 = Long.valueOf(this.f2282l);
            Z0.n nVar = bVar.f2635a;
            this.f2274a.o0("REPLACE INTO index_state (index_id, uid,  sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id) VALUES(?, ?, ?, ?, ?, ?, ?)", valueOf, this.f2276c, valueOf2, Long.valueOf(nVar.f2662a.f780a), Integer.valueOf(nVar.f2662a.f781b), n1.C.p(bVar.f2636b.f2648a), Integer.valueOf(bVar.f2637c));
            q(aVar2);
        }
    }

    @Override // Y0.InterfaceC0179f
    public final List b(String str) {
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        ArrayList arrayList = new ArrayList();
        A1.b p02 = this.f2274a.p0("SELECT parent FROM collection_parents WHERE collection_id = ?");
        p02.F(str);
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                arrayList.add(n1.C.m(k02.getString(0)));
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        return arrayList;
    }

    @Override // Y0.InterfaceC0179f
    public final void c(W0.I i3) {
        Z0.a aVar;
        int i4;
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        for (W0.I i5 : n(i3)) {
            int l3 = l(i5);
            if (l3 == 1 || l3 == 2) {
                String str = i5.f1807e;
                if (str == null) {
                    str = i5.d.f();
                }
                TreeSet treeSet = new TreeSet(new C0176c(8));
                ArrayList arrayList = new ArrayList();
                for (AbstractC0139l abstractC0139l : i5.f1806c) {
                    C0138k c0138k = (C0138k) abstractC0139l;
                    if (c0138k.f()) {
                        treeSet.add(c0138k);
                    } else {
                        arrayList.add(c0138k);
                    }
                }
                if (treeSet.size() > 1) {
                    aVar = null;
                } else {
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0138k c0138k2 = (C0138k) it.next();
                        if (!c0138k2.f1874c.equals(Z0.j.f2651b)) {
                            EnumC0137j enumC0137j = EnumC0137j.ARRAY_CONTAINS;
                            EnumC0137j enumC0137j2 = c0138k2.f1872a;
                            boolean equals = enumC0137j2.equals(enumC0137j);
                            Z0.j jVar = c0138k2.f1874c;
                            if (!equals && !enumC0137j2.equals(EnumC0137j.ARRAY_CONTAINS_ANY)) {
                                if (!hashSet.contains(jVar)) {
                                    hashSet.add(jVar);
                                    arrayList2.add(new Z0.d(1, jVar));
                                }
                            } else {
                                arrayList2.add(new Z0.d(3, jVar));
                            }
                        }
                    }
                    for (W0.A a3 : i5.f1805b) {
                        if (!a3.f1767b.equals(Z0.j.f2651b)) {
                            Z0.j jVar2 = a3.f1767b;
                            if (!hashSet.contains(jVar2)) {
                                hashSet.add(jVar2);
                                if (a3.f1766a == 1) {
                                    i4 = 1;
                                } else {
                                    i4 = 2;
                                }
                                arrayList2.add(new Z0.d(i4, jVar2));
                            }
                        }
                    }
                    aVar = new Z0.a(-1, str, arrayList2, Z0.a.f2629e);
                }
                if (aVar != null) {
                    j(aVar);
                }
            }
        }
    }

    @Override // Y0.InterfaceC0179f
    public final Z0.b d(String str) {
        Collection i3 = i(str);
        AbstractC0708h.B("minOffset was called for collection without indexes", !i3.isEmpty(), new Object[0]);
        return m(i3);
    }

    @Override // Y0.InterfaceC0179f
    public final Z0.b f(W0.I i3) {
        ArrayList arrayList = new ArrayList();
        for (W0.I i4 : n(i3)) {
            Z0.a g3 = g(i4);
            if (g3 != null) {
                arrayList.add(g3);
            }
        }
        return m(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d0, code lost:
        r9.add(((Z0.d) r8.get(r10)).f2640a.c());
        r10 = r10 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Z0.a g(W0.I r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y0.H.g(W0.I):Z0.a");
    }

    @Override // Y0.InterfaceC0179f
    public final void h(Q0.c cVar) {
        int i3;
        byte[] copyOf;
        Comparator c0176c;
        int i4 = 2;
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        Iterator it = cVar.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Z0.m mVar = ((Z0.h) entry.getKey()).f2648a;
            for (Z0.a aVar : i(mVar.g(mVar.f2642a.size() - i4))) {
                Z0.h hVar = (Z0.h) entry.getKey();
                TreeSet treeSet = new TreeSet();
                A1.b p02 = this.f2274a.p0("SELECT array_value, directional_value FROM index_entries WHERE index_id = ? AND document_key = ? AND uid = ?");
                Integer valueOf = Integer.valueOf(aVar.f2631a);
                String c3 = hVar.f2648a.c();
                String str = this.f2276c;
                Object[] objArr = new Object[3];
                objArr[0] = valueOf;
                objArr[1] = c3;
                objArr[i4] = str;
                p02.F(objArr);
                Cursor k02 = p02.k0();
                while (true) {
                    try {
                        boolean moveToNext = k02.moveToNext();
                        i3 = aVar.f2631a;
                        if (!moveToNext) {
                            break;
                        }
                        treeSet.add(new X0.a(i3, hVar, k02.getBlob(0), k02.getBlob(1)));
                    } catch (Throwable th) {
                        if (k02 != null) {
                            try {
                                k02.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                k02.close();
                Z0.k kVar = (Z0.k) entry.getValue();
                TreeSet treeSet2 = new TreeSet();
                X0.c cVar2 = new X0.c();
                Iterator it2 = aVar.b().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Z0.d dVar = (Z0.d) it2.next();
                        H0 f3 = kVar.f2656e.f(dVar.f2640a);
                        if (f3 == null) {
                            copyOf = null;
                            break;
                        }
                        AbstractC0708h a3 = cVar2.a(dVar.f2641b);
                        AbstractC0822g.x(f3, a3);
                        a3.d0();
                    } else {
                        X0.e eVar = cVar2.f2240a;
                        copyOf = Arrays.copyOf(eVar.f2245a, eVar.f2246b);
                        break;
                    }
                }
                if (copyOf != null) {
                    Z0.d a4 = aVar.a();
                    if (a4 != null) {
                        H0 f4 = kVar.f2656e.f(a4.f2640a);
                        if (Z0.o.f(f4)) {
                            for (H0 h02 : f4.G().a()) {
                                X0.c cVar3 = new X0.c();
                                AbstractC0708h a5 = cVar3.a(1);
                                AbstractC0822g.x(h02, a5);
                                a5.d0();
                                X0.e eVar2 = cVar3.f2240a;
                                treeSet2.add(new X0.a(i3, kVar.f2653a, Arrays.copyOf(eVar2.f2245a, eVar2.f2246b), copyOf));
                            }
                        }
                    } else {
                        treeSet2.add(new X0.a(i3, kVar.f2653a, new byte[0], copyOf));
                    }
                }
                if (!treeSet.equals(treeSet2)) {
                    final Z0.k kVar2 = (Z0.k) entry.getValue();
                    AbstractC0832d.s(1, "H", "Updating index entries for document '%s'", kVar2.f2653a);
                    InterfaceC0517i interfaceC0517i = new InterfaceC0517i(this) { // from class: Y0.E

                        /* renamed from: b  reason: collision with root package name */
                        public final /* synthetic */ H f2266b;

                        {
                            this.f2266b = this;
                        }

                        @Override // d1.InterfaceC0517i
                        public final void accept(Object obj) {
                            Z0.k kVar3 = kVar2;
                            H h3 = this.f2266b;
                            int i5 = r3;
                            X0.a aVar2 = (X0.a) obj;
                            h3.getClass();
                            switch (i5) {
                                case 0:
                                    Integer valueOf2 = Integer.valueOf(aVar2.f2236a);
                                    String c4 = kVar3.f2653a.f2648a.c();
                                    h3.f2274a.o0("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", valueOf2, h3.f2276c, aVar2.f2238c, aVar2.d, c4);
                                    return;
                                default:
                                    Integer valueOf3 = Integer.valueOf(aVar2.f2236a);
                                    String c5 = kVar3.f2653a.f2648a.c();
                                    h3.f2274a.o0("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", valueOf3, h3.f2276c, aVar2.f2238c, aVar2.d, c5);
                                    return;
                            }
                        }
                    };
                    InterfaceC0517i interfaceC0517i2 = new InterfaceC0517i(this) { // from class: Y0.E

                        /* renamed from: b  reason: collision with root package name */
                        public final /* synthetic */ H f2266b;

                        {
                            this.f2266b = this;
                        }

                        @Override // d1.InterfaceC0517i
                        public final void accept(Object obj) {
                            Z0.k kVar3 = kVar2;
                            H h3 = this.f2266b;
                            int i5 = r3;
                            X0.a aVar2 = (X0.a) obj;
                            h3.getClass();
                            switch (i5) {
                                case 0:
                                    Integer valueOf2 = Integer.valueOf(aVar2.f2236a);
                                    String c4 = kVar3.f2653a.f2648a.c();
                                    h3.f2274a.o0("INSERT INTO index_entries (index_id, uid, array_value, directional_value, document_key) VALUES(?, ?, ?, ?, ?)", valueOf2, h3.f2276c, aVar2.f2238c, aVar2.d, c4);
                                    return;
                                default:
                                    Integer valueOf3 = Integer.valueOf(aVar2.f2236a);
                                    String c5 = kVar3.f2653a.f2648a.c();
                                    h3.f2274a.o0("DELETE FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value = ? AND document_key = ?", valueOf3, h3.f2276c, aVar2.f2238c, aVar2.d, c5);
                                    return;
                            }
                        }
                    };
                    X1.b bVar = d1.r.f4677a;
                    Iterator it3 = treeSet.iterator();
                    Iterator it4 = treeSet2.iterator();
                    if (treeSet.comparator() != null) {
                        c0176c = treeSet.comparator();
                    } else {
                        c0176c = new C0176c(10);
                    }
                    d1.r.g(it3, it4, c0176c, interfaceC0517i, interfaceC0517i2);
                }
                i4 = 2;
            }
        }
    }

    public final Collection i(String str) {
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        Map map = (Map) this.f2278h.get(str);
        if (map == null) {
            return Collections.emptyList();
        }
        return map.values();
    }

    @Override // Y0.InterfaceC0179f
    public final void j(Z0.a aVar) {
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        int i3 = this.f2281k + 1;
        String str = aVar.f2632b;
        ArrayList arrayList = aVar.f2633c;
        Z0.a aVar2 = new Z0.a(i3, str, arrayList, aVar.d);
        Integer valueOf = Integer.valueOf(i3);
        this.f2275b.getClass();
        C0615a y3 = C0621g.y();
        y3.d();
        C0621g.v((C0621g) y3.f4420b);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Z0.d dVar = (Z0.d) it.next();
            C0617c B3 = C0619e.B();
            String c3 = dVar.f2640a.c();
            B3.d();
            C0619e.v((C0619e) B3.f4420b, c3);
            int i4 = dVar.f2641b;
            if (i4 == 3) {
                B3.d();
                C0619e.x((C0619e) B3.f4420b);
            } else if (i4 == 1) {
                EnumC0618d enumC0618d = EnumC0618d.ASCENDING;
                B3.d();
                C0619e.w((C0619e) B3.f4420b, enumC0618d);
            } else {
                EnumC0618d enumC0618d2 = EnumC0618d.DESCENDING;
                B3.d();
                C0619e.w((C0619e) B3.f4420b, enumC0618d2);
            }
            y3.d();
            C0621g.w((C0621g) y3.f4420b, (C0619e) B3.b());
        }
        this.f2274a.o0("INSERT INTO index_configuration (index_id, collection_group, index_proto) VALUES(?, ?, ?)", valueOf, str, ((C0621g) y3.b()).d());
        q(aVar2);
    }

    @Override // Y0.InterfaceC0179f
    public final void k() {
        O o3 = this.f2274a;
        o3.o0("DELETE FROM index_configuration", new Object[0]);
        o3.o0("DELETE FROM index_entries", new Object[0]);
        o3.o0("DELETE FROM index_state", new Object[0]);
        this.f2279i.clear();
        this.f2278h.clear();
    }

    @Override // Y0.InterfaceC0179f
    public final int l(W0.I i3) {
        List n3 = n(i3);
        Iterator it = n3.iterator();
        int i4 = 3;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            W0.I i5 = (W0.I) it.next();
            Z0.a g3 = g(i5);
            if (g3 == null) {
                i4 = 1;
                break;
            }
            int size = g3.f2633c.size();
            HashSet hashSet = new HashSet();
            int i6 = 0;
            for (AbstractC0139l abstractC0139l : i5.f1806c) {
                for (C0138k c0138k : abstractC0139l.c()) {
                    if (!c0138k.f1874c.equals(Z0.j.f2651b)) {
                        EnumC0137j enumC0137j = EnumC0137j.ARRAY_CONTAINS;
                        EnumC0137j enumC0137j2 = c0138k.f1872a;
                        if (!enumC0137j2.equals(enumC0137j) && !enumC0137j2.equals(EnumC0137j.ARRAY_CONTAINS_ANY)) {
                            hashSet.add(c0138k.f1874c);
                        } else {
                            i6 = 1;
                        }
                    }
                }
            }
            for (W0.A a3 : i5.f1805b) {
                if (!a3.f1767b.equals(Z0.j.f2651b)) {
                    hashSet.add(a3.f1767b);
                }
            }
            if (size < hashSet.size() + i6) {
                i4 = 2;
            }
        }
        if (i3.e() && n3.size() > 1 && i4 == 3) {
            return 2;
        }
        return i4;
    }

    public final List n(W0.I i3) {
        List<AbstractC0139l> singletonList;
        HashMap hashMap = this.d;
        if (hashMap.containsKey(i3)) {
            return (List) hashMap.get(i3);
        }
        ArrayList arrayList = new ArrayList();
        if (i3.f1806c.isEmpty()) {
            arrayList.add(i3);
        } else {
            C0131d c0131d = new C0131d(1, i3.f1806c);
            if (Collections.unmodifiableList(c0131d.f1844a).isEmpty()) {
                singletonList = Collections.emptyList();
            } else {
                AbstractC0139l f3 = AbstractC0221a.f(AbstractC0221a.g(c0131d));
                AbstractC0708h.B("computeDistributedNormalForm did not result in disjunctive normal form", AbstractC0221a.m(f3), new Object[0]);
                if (!(f3 instanceof C0138k) && !AbstractC0221a.n(f3)) {
                    singletonList = f3.b();
                } else {
                    singletonList = Collections.singletonList(f3);
                }
            }
            for (AbstractC0139l abstractC0139l : singletonList) {
                arrayList.add(new W0.I(i3.d, i3.f1807e, abstractC0139l.b(), i3.f1805b, i3.f1808f, i3.f1809g, i3.f1810h));
            }
        }
        hashMap.put(i3, arrayList);
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.Collection, java.lang.Object] */
    @Override // Y0.InterfaceC0179f
    public final List o(W0.I i3) {
        String str;
        boolean z3;
        List singletonList;
        Collection collection;
        String str2;
        String str3;
        int i4;
        int i5;
        int i6;
        List list;
        Z0.a aVar;
        byte[] bArr;
        Pair a3;
        Pair c3;
        H h3 = this;
        AbstractC0708h.B("IndexManager not started", h3.f2280j, new Object[0]);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (W0.I i7 : n(i3)) {
            Z0.a g3 = h3.g(i7);
            if (g3 == null) {
                return null;
            }
            arrayList3.add(Pair.create(i7, g3));
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            W0.I i8 = (W0.I) pair.first;
            Z0.a aVar2 = (Z0.a) pair.second;
            i8.getClass();
            Z0.d a4 = aVar2.a();
            if (a4 != null) {
                Iterator it2 = i8.d(a4.f2640a).iterator();
                while (it2.hasNext()) {
                    C0138k c0138k = (C0138k) it2.next();
                    int ordinal = c0138k.f1872a.ordinal();
                    H0 h02 = c0138k.f1873b;
                    if (ordinal != 6) {
                        if (ordinal == 7) {
                            singletonList = h02.G().a();
                            break;
                        }
                    } else {
                        singletonList = Collections.singletonList(h02);
                        break;
                    }
                }
            }
            singletonList = null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it3 = aVar2.b().iterator();
            while (it3.hasNext()) {
                Z0.d dVar = (Z0.d) it3.next();
                Iterator it4 = i8.d(dVar.f2640a).iterator();
                while (it4.hasNext()) {
                    C0138k c0138k2 = (C0138k) it4.next();
                    Iterator it5 = it4;
                    int ordinal2 = c0138k2.f1872a.ordinal();
                    Iterator it6 = it3;
                    Z0.j jVar = dVar.f2640a;
                    H0 h03 = c0138k2.f1873b;
                    Z0.d dVar2 = dVar;
                    if (ordinal2 != 2) {
                        if (ordinal2 != 3) {
                            if (ordinal2 != 8) {
                                if (ordinal2 != 9) {
                                    it4 = it5;
                                    it3 = it6;
                                    dVar = dVar2;
                                }
                            }
                        }
                        linkedHashMap.put(jVar, h03);
                        collection = linkedHashMap.values();
                        break;
                    }
                    linkedHashMap.put(jVar, h03);
                    it4 = it5;
                    it3 = it6;
                    dVar = dVar2;
                }
            }
            collection = null;
            ArrayList arrayList4 = new ArrayList();
            Iterator it7 = aVar2.b().iterator();
            boolean z4 = true;
            while (it7.hasNext()) {
                Z0.d dVar3 = (Z0.d) it7.next();
                Iterator it8 = it7;
                Iterator it9 = it;
                boolean c4 = y.V.c(dVar3.f2641b, 1);
                C0130c c0130c = i8.f1809g;
                if (c4) {
                    c3 = i8.a(dVar3, c0130c);
                } else {
                    c3 = i8.c(dVar3, c0130c);
                }
                arrayList4.add((H0) c3.first);
                z4 &= ((Boolean) c3.second).booleanValue();
                it7 = it8;
                it = it9;
            }
            Iterator it10 = it;
            C0130c c0130c2 = new C0130c(arrayList4, z4);
            ArrayList arrayList5 = new ArrayList();
            Iterator it11 = aVar2.b().iterator();
            boolean z5 = true;
            while (it11.hasNext()) {
                Z0.d dVar4 = (Z0.d) it11.next();
                Iterator it12 = it11;
                boolean c5 = y.V.c(dVar4.f2641b, 1);
                C0130c c0130c3 = i8.f1810h;
                if (c5) {
                    a3 = i8.c(dVar4, c0130c3);
                } else {
                    a3 = i8.a(dVar4, c0130c3);
                }
                arrayList5.add((H0) a3.first);
                z5 &= ((Boolean) a3.second).booleanValue();
                it11 = it12;
            }
            C0130c c0130c4 = new C0130c(arrayList5, z5);
            if (AbstractC0832d.u()) {
                AbstractC0832d.s(1, "H", "Using index '%s' to execute '%s' (Arrays: %s, Lower bound: %s, Upper bound: %s)", aVar2, i8, singletonList, c0130c2, c0130c4);
            }
            Object[] e3 = e(aVar2, i8, c0130c2.f1843b);
            if (c0130c2.f1842a) {
                str2 = ">=";
            } else {
                str2 = ">";
            }
            Object[] e4 = e(aVar2, i8, arrayList5);
            if (z5) {
                str3 = "<=";
            } else {
                str3 = "<";
            }
            Object[] e5 = e(aVar2, i8, collection);
            if (singletonList != null) {
                i4 = singletonList.size();
            } else {
                i4 = 1;
            }
            int max = Math.max(e3.length, e4.length) * i4;
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT document_key, directional_value FROM index_entries WHERE index_id = ? AND uid = ? AND array_value = ? AND directional_value ");
            sb.append(str2);
            sb.append(" ? AND directional_value ");
            sb.append(str3);
            sb.append(" ? ");
            StringBuilder i9 = d1.r.i(sb, max, " UNION ");
            if (e5 != null) {
                StringBuilder sb2 = new StringBuilder("SELECT document_key, directional_value FROM (");
                sb2.append((CharSequence) i9);
                sb2.append(") WHERE directional_value NOT IN (");
                sb2.append((CharSequence) d1.r.i("?", e5.length, ", "));
                sb2.append(")");
                i9 = sb2;
            }
            if (singletonList != null) {
                i5 = singletonList.size();
            } else {
                i5 = 1;
            }
            int i10 = max / i5;
            int i11 = max * 5;
            if (e5 != null) {
                i6 = e5.length;
            } else {
                i6 = 0;
            }
            Object[] objArr = new Object[i11 + i6];
            int i12 = 0;
            int i13 = 0;
            while (i12 < max) {
                objArr[i13] = Integer.valueOf(aVar2.f2631a);
                int i14 = i13 + 2;
                int i15 = max;
                objArr[i13 + 1] = h3.f2276c;
                int i16 = i13 + 3;
                if (singletonList != null) {
                    list = singletonList;
                    X0.c cVar = new X0.c();
                    aVar = aVar2;
                    AbstractC0708h a5 = cVar.a(1);
                    AbstractC0822g.x((H0) singletonList.get(i12 / i10), a5);
                    a5.d0();
                    X0.e eVar = cVar.f2240a;
                    bArr = Arrays.copyOf(eVar.f2245a, eVar.f2246b);
                } else {
                    list = singletonList;
                    aVar = aVar2;
                    bArr = f2273m;
                }
                objArr[i14] = bArr;
                int i17 = i13 + 4;
                int i18 = i12 % i10;
                objArr[i16] = e3[i18];
                i13 += 5;
                objArr[i17] = e4[i18];
                i12++;
                h3 = this;
                max = i15;
                singletonList = list;
                aVar2 = aVar;
            }
            if (e5 != null) {
                int length = e5.length;
                int i19 = 0;
                while (i19 < length) {
                    objArr[i13] = e5[i19];
                    i19++;
                    i13++;
                }
            }
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(i9.toString());
            arrayList6.addAll(Arrays.asList(objArr));
            Object[] array = arrayList6.toArray();
            arrayList.add(String.valueOf(array[0]));
            arrayList2.addAll(Arrays.asList(array).subList(1, array.length));
            h3 = this;
            it = it10;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(TextUtils.join(" UNION ", arrayList));
        sb3.append("ORDER BY directional_value, document_key ");
        List list2 = i3.f1805b;
        if (y.V.c(((W0.A) list2.get(list2.size() - 1)).f1766a, 1)) {
            str = "asc ";
        } else {
            str = "desc ";
        }
        sb3.append(str);
        String l3 = W0.z.l("SELECT DISTINCT document_key FROM (", sb3.toString(), ")");
        if (i3.e()) {
            l3 = l3 + " LIMIT " + i3.f1808f;
        }
        if (arrayList2.size() < 1000) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Cannot perform query with more than 999 bind elements", z3, new Object[0]);
        A1.b p02 = this.f2274a.p0(l3);
        p02.F(arrayList2.toArray());
        ArrayList arrayList7 = new ArrayList();
        Cursor k02 = p02.k0();
        while (k02.moveToNext()) {
            try {
                arrayList7.add(new Z0.h(Z0.m.l(k02.getString(0))));
            } catch (Throwable th) {
                if (k02 != null) {
                    try {
                        k02.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        k02.close();
        AbstractC0832d.s(1, "H", "Index scan returned %s documents", Integer.valueOf(arrayList7.size()));
        return arrayList7;
    }

    @Override // Y0.InterfaceC0179f
    public final void p(Z0.a aVar) {
        Object[] objArr = {Integer.valueOf(aVar.f2631a)};
        O o3 = this.f2274a;
        o3.o0("DELETE FROM index_configuration WHERE index_id = ?", objArr);
        int i3 = aVar.f2631a;
        o3.o0("DELETE FROM index_entries WHERE index_id = ?", Integer.valueOf(i3));
        o3.o0("DELETE FROM index_state WHERE index_id = ?", Integer.valueOf(i3));
        this.f2279i.remove(aVar);
        Map map = (Map) this.f2278h.get(aVar.f2632b);
        if (map != null) {
            map.remove(Integer.valueOf(i3));
        }
    }

    public final void q(Z0.a aVar) {
        HashMap hashMap = this.f2278h;
        String str = aVar.f2632b;
        Map map = (Map) hashMap.get(str);
        if (map == null) {
            map = new HashMap();
            hashMap.put(str, map);
        }
        int i3 = aVar.f2631a;
        Z0.a aVar2 = (Z0.a) map.get(Integer.valueOf(i3));
        PriorityQueue priorityQueue = this.f2279i;
        if (aVar2 != null) {
            priorityQueue.remove(aVar2);
        }
        map.put(Integer.valueOf(i3), aVar);
        priorityQueue.add(aVar);
        this.f2281k = Math.max(this.f2281k, i3);
        this.f2282l = Math.max(this.f2282l, aVar.d.f2638a);
    }

    @Override // Y0.InterfaceC0179f
    public final Collection r() {
        ArrayList arrayList = new ArrayList();
        for (Map map : this.f2278h.values()) {
            arrayList.addAll(map.values());
        }
        return arrayList;
    }

    @Override // Y0.InterfaceC0179f
    public final void start() {
        HashMap hashMap = new HashMap();
        O o3 = this.f2274a;
        A1.b p02 = o3.p0("SELECT index_id, sequence_number, read_time_seconds, read_time_nanos, document_key, largest_batch_id FROM index_state WHERE uid = ?");
        p02.F(this.f2276c);
        p02.O(new F(hashMap, 0));
        o3.p0("SELECT index_id, collection_group, index_proto FROM index_configuration").O(new G(0, this, hashMap));
        this.f2280j = true;
    }

    @Override // Y0.InterfaceC0179f
    public final String t() {
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        Z0.a aVar = (Z0.a) this.f2279i.peek();
        if (aVar != null) {
            return aVar.f2632b;
        }
        return null;
    }

    @Override // Y0.InterfaceC0179f
    public final void u(Z0.m mVar) {
        boolean z3;
        AbstractC0708h.B("IndexManager not started", this.f2280j, new Object[0]);
        if (mVar.f2642a.size() % 2 == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AbstractC0708h.B("Expected a collection path.", z3, new Object[0]);
        if (this.f2277g.o(mVar)) {
            this.f2274a.o0("INSERT OR REPLACE INTO collection_parents (collection_id, parent) VALUES (?, ?)", mVar.f(), n1.C.p((Z0.m) mVar.k()));
        }
    }
}
