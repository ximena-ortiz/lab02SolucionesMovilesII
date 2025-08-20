package h2;

import W1.C0173z;
import Y1.AbstractC0200e;
import Y1.C0196a;
import Y1.C0197b;
import Y1.C0214t;
import Y1.EnumC0207l;
import Y1.J;
import Y1.K;
import Y1.L;
import Y1.N;
import Y1.m0;
import a2.C0309u1;
import a2.H0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
import y.V;
/* loaded from: classes.dex */
public final class x extends N {

    /* renamed from: m  reason: collision with root package name */
    public static final Logger f4891m = Logger.getLogger(x.class.getName());

    /* renamed from: g  reason: collision with root package name */
    public final AbstractC0200e f4893g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f4894h;

    /* renamed from: j  reason: collision with root package name */
    public EnumC0207l f4896j;

    /* renamed from: k  reason: collision with root package name */
    public final AtomicInteger f4897k;

    /* renamed from: l  reason: collision with root package name */
    public L f4898l;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f4892f = new LinkedHashMap();

    /* renamed from: i  reason: collision with root package name */
    public final C0309u1 f4895i = new C0309u1();

    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Y1.L] */
    public x(AbstractC0200e abstractC0200e) {
        this.f4893g = abstractC0200e;
        f4891m.log(Level.FINE, "Created");
        this.f4897k = new AtomicInteger(new Random().nextInt());
        this.f4898l = new Object();
    }

    @Override // Y1.N
    public final m0 a(K k3) {
        try {
            this.f4894h = true;
            C0173z g3 = g(k3);
            m0 m0Var = (m0) g3.f2207b;
            if (!m0Var.e()) {
                return m0Var;
            }
            j();
            Iterator it = ((ArrayList) g3.f2208c).iterator();
            while (it.hasNext()) {
                i iVar = (i) it.next();
                iVar.f4843b.f();
                iVar.d = EnumC0207l.f2501e;
                f4891m.log(Level.FINE, "Child balancer {0} deleted", iVar.f4842a);
            }
            return m0Var;
        } finally {
            this.f4894h = false;
        }
    }

    @Override // Y1.N
    public final void c(m0 m0Var) {
        if (this.f4896j != EnumC0207l.f2499b) {
            this.f4893g.r(EnumC0207l.f2500c, new H0(J.a(m0Var)));
        }
    }

    @Override // Y1.N
    public final void f() {
        Level level = Level.FINE;
        Logger logger = f4891m;
        logger.log(level, "Shutdown");
        LinkedHashMap linkedHashMap = this.f4892f;
        for (i iVar : linkedHashMap.values()) {
            iVar.f4843b.f();
            iVar.d = EnumC0207l.f2501e;
            logger.log(Level.FINE, "Child balancer {0} deleted", iVar.f4842a);
        }
        linkedHashMap.clear();
    }

    public final C0173z g(K k3) {
        LinkedHashMap linkedHashMap;
        F0.e l3;
        j jVar;
        C0214t c0214t;
        Level level = Level.FINE;
        Logger logger = f4891m;
        logger.log(level, "Received resolution result: {0}", k3);
        HashMap hashMap = new HashMap();
        List list = k3.f2421a;
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.f4892f;
            if (!hasNext) {
                break;
            }
            j jVar2 = new j((C0214t) it.next());
            i iVar = (i) linkedHashMap.get(jVar2);
            if (iVar != null) {
                hashMap.put(jVar2, iVar);
            } else {
                hashMap.put(jVar2, new i(this, jVar2, this.f4895i, new H0(J.f2417e)));
            }
        }
        if (hashMap.isEmpty()) {
            m0 g3 = m0.f2532n.g("NameResolver returned no usable address. " + k3);
            c(g3);
            return new C0173z(18, g3, (Object) null);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Object key = entry.getKey();
            C0309u1 c0309u1 = ((i) entry.getValue()).f4844c;
            ((i) entry.getValue()).getClass();
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, (i) entry.getValue());
            } else {
                i iVar2 = (i) linkedHashMap.get(key);
                if (iVar2.f4846f) {
                    iVar2.f4846f = false;
                }
            }
            i iVar3 = (i) linkedHashMap.get(key);
            if (key instanceof C0214t) {
                jVar = new j((C0214t) key);
            } else {
                AbstractC0832d.d("key is wrong type", key instanceof j);
                jVar = (j) key;
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    c0214t = (C0214t) it2.next();
                    if (jVar.equals(new j(c0214t))) {
                        break;
                    }
                } else {
                    c0214t = null;
                    break;
                }
            }
            AbstractC0832d.h(c0214t, key + " no longer present in load balancer children");
            C0197b c0197b = C0197b.f2441b;
            List singletonList = Collections.singletonList(c0214t);
            C0197b c0197b2 = C0197b.f2441b;
            C0196a c0196a = N.f2426e;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(c0196a, bool);
            for (Map.Entry entry2 : c0197b2.f2442a.entrySet()) {
                if (!identityHashMap.containsKey(entry2.getKey())) {
                    identityHashMap.put((C0196a) entry2.getKey(), entry2.getValue());
                }
            }
            K k4 = new K(singletonList, new C0197b(identityHashMap), null);
            ((i) linkedHashMap.get(key)).getClass();
            if (!iVar3.f4846f) {
                iVar3.f4843b.d(k4);
            }
        }
        ArrayList arrayList = new ArrayList();
        Set keySet = linkedHashMap.keySet();
        F0.c cVar = F0.e.f568b;
        if (keySet instanceof F0.a) {
            l3 = ((F0.a) keySet).f();
            if (l3.k()) {
                Object[] array = l3.toArray(F0.a.f559a);
                l3 = F0.e.l(array.length, array);
            }
        } else {
            Object[] array2 = keySet.toArray();
            int length = array2.length;
            for (int i3 = 0; i3 < length; i3++) {
                if (array2[i3] == null) {
                    throw new NullPointerException(V.d(i3, "at index "));
                }
            }
            l3 = F0.e.l(array2.length, array2);
        }
        F0.c listIterator = l3.listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (!hashMap.containsKey(next)) {
                i iVar4 = (i) linkedHashMap.get(next);
                if (!iVar4.f4846f) {
                    LinkedHashMap linkedHashMap2 = iVar4.f4847g.f4892f;
                    j jVar3 = iVar4.f4842a;
                    linkedHashMap2.remove(jVar3);
                    iVar4.f4846f = true;
                    logger.log(Level.FINE, "Child balancer {0} deactivated", jVar3);
                }
                arrayList.add(iVar4);
            }
        }
        return new C0173z(18, m0.f2523e, arrayList);
    }

    public final w h(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((i) it.next()).f4845e);
        }
        return new w(arrayList, this.f4897k);
    }

    public final void i(EnumC0207l enumC0207l, L l3) {
        if (enumC0207l != this.f4896j || !l3.equals(this.f4898l)) {
            this.f4893g.r(enumC0207l, l3);
            this.f4896j = enumC0207l;
            this.f4898l = l3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, Y1.L] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.LinkedHashMap r1 = r6.f4892f
            java.util.Collection r2 = r1.values()
            java.util.Iterator r2 = r2.iterator()
        Lf:
            boolean r3 = r2.hasNext()
            Y1.l r4 = Y1.EnumC0207l.f2499b
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()
            h2.i r3 = (h2.i) r3
            boolean r5 = r3.f4846f
            if (r5 != 0) goto Lf
            Y1.l r5 = r3.d
            if (r5 != r4) goto Lf
            r0.add(r3)
            goto Lf
        L29:
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L64
            java.util.Collection r0 = r1.values()
            java.util.Iterator r0 = r0.iterator()
        L37:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L56
            java.lang.Object r2 = r0.next()
            h2.i r2 = (h2.i) r2
            Y1.l r2 = r2.d
            Y1.l r3 = Y1.EnumC0207l.f2498a
            if (r2 == r3) goto L4d
            Y1.l r4 = Y1.EnumC0207l.d
            if (r2 != r4) goto L37
        L4d:
            h2.v r0 = new h2.v
            r0.<init>()
            r6.i(r3, r0)
            goto L6b
        L56:
            Y1.l r0 = Y1.EnumC0207l.f2500c
            java.util.Collection r1 = r1.values()
            h2.w r1 = r6.h(r1)
            r6.i(r0, r1)
            goto L6b
        L64:
            h2.w r0 = r6.h(r0)
            r6.i(r4, r0)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.x.j():void");
    }
}
