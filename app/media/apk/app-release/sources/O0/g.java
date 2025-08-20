package O0;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import e1.C0550d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import n1.C;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: h  reason: collision with root package name */
    public static final f f1215h = new f(0);

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1216a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1217b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f1218c;
    public final HashSet d;

    /* renamed from: e  reason: collision with root package name */
    public final l f1219e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReference f1220f;

    /* renamed from: g  reason: collision with root package name */
    public final C0550d f1221g;

    public g(ArrayList arrayList, ArrayList arrayList2, C0550d c0550d) {
        P0.j jVar = P0.j.f1279a;
        this.f1216a = new HashMap();
        this.f1217b = new HashMap();
        this.f1218c = new HashMap();
        this.d = new HashSet();
        this.f1220f = new AtomicReference();
        l lVar = new l();
        this.f1219e = lVar;
        this.f1221g = c0550d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(b.b(lVar, l.class, S0.c.class, S0.b.class));
        arrayList3.add(b.b(this, g.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                arrayList3.add(bVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((f1.b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f1221g.c(componentRegistrar));
                        it3.remove();
                    }
                } catch (m e3) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e3);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((b) it4.next()).f1208b.toArray();
                int length = array.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        Object obj = array[i3];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.d.add(obj.toString());
                        }
                        i3++;
                    }
                }
            }
            if (this.f1216a.isEmpty()) {
                C.n(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f1216a.keySet());
                arrayList6.addAll(arrayList3);
                C.n(arrayList6);
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                b bVar2 = (b) it5.next();
                this.f1216a.put(bVar2, new n(new J0.d(1, this, bVar2)));
            }
            arrayList5.addAll(j(arrayList3));
            arrayList5.addAll(k());
            i();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        Boolean bool = (Boolean) this.f1220f.get();
        if (bool != null) {
            h(this.f1216a, bool.booleanValue());
        }
    }

    @Override // O0.c
    public final Object a(Class cls) {
        return f(r.a(cls));
    }

    @Override // O0.c
    public final Set b(r rVar) {
        f1.b bVar;
        synchronized (this) {
            bVar = (o) this.f1218c.get(rVar);
            if (bVar == null) {
                bVar = f1215h;
            }
        }
        return (Set) bVar.get();
    }

    @Override // O0.c
    public final f1.b c(Class cls) {
        return e(r.a(cls));
    }

    @Override // O0.c
    public final p d(r rVar) {
        f1.b e3 = e(rVar);
        if (e3 == null) {
            return new p(p.f1238c, p.d);
        }
        if (e3 instanceof p) {
            return (p) e3;
        }
        return new p(null, e3);
    }

    @Override // O0.c
    public final synchronized f1.b e(r rVar) {
        AbstractC0708h.d(rVar, "Null interface requested.");
        return (f1.b) this.f1217b.get(rVar);
    }

    @Override // O0.c
    public final Object f(r rVar) {
        f1.b e3 = e(rVar);
        if (e3 == null) {
            return null;
        }
        return e3.get();
    }

    @Override // O0.c
    public final p g(Class cls) {
        return d(r.a(cls));
    }

    public final void h(HashMap hashMap, boolean z3) {
        ArrayDeque<S0.a> arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            f1.b bVar = (f1.b) entry.getValue();
            ((b) entry.getKey()).getClass();
        }
        l lVar = this.f1219e;
        synchronized (lVar) {
            arrayDeque = (ArrayDeque) lVar.f1232c;
            if (arrayDeque != null) {
                lVar.f1232c = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            for (S0.a aVar : arrayDeque) {
                lVar.a(aVar);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [O0.o, java.lang.Object] */
    public final void i() {
        boolean z3;
        for (b bVar : this.f1216a.keySet()) {
            for (j jVar : bVar.f1209c) {
                if (jVar.f1228b == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                r rVar = jVar.f1227a;
                if (z3) {
                    HashMap hashMap = this.f1218c;
                    if (!hashMap.containsKey(rVar)) {
                        Set emptySet = Collections.emptySet();
                        ?? obj = new Object();
                        obj.f1237b = null;
                        obj.f1236a = Collections.newSetFromMap(new ConcurrentHashMap());
                        obj.f1236a.addAll(emptySet);
                        hashMap.put(rVar, obj);
                    }
                }
                HashMap hashMap2 = this.f1217b;
                if (hashMap2.containsKey(rVar)) {
                    continue;
                } else {
                    int i3 = jVar.f1228b;
                    if (i3 != 1) {
                        if (i3 != 2) {
                            hashMap2.put(rVar, new p(p.f1238c, p.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + bVar + ": " + rVar);
                    }
                }
            }
        }
    }

    public final ArrayList j(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.d == 0) {
                f1.b bVar2 = (f1.b) this.f1216a.get(bVar);
                for (r rVar : bVar.f1208b) {
                    HashMap hashMap = this.f1217b;
                    if (!hashMap.containsKey(rVar)) {
                        hashMap.put(rVar, bVar2);
                    } else {
                        arrayList2.add(new E.g(1, (p) ((f1.b) hashMap.get(rVar)), bVar2));
                    }
                }
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [O0.o, java.lang.Object] */
    public final ArrayList k() {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f1216a.entrySet()) {
            b bVar = (b) entry.getKey();
            if (bVar.d != 0) {
                f1.b bVar2 = (f1.b) entry.getValue();
                for (r rVar : bVar.f1208b) {
                    if (!hashMap.containsKey(rVar)) {
                        hashMap.put(rVar, new HashSet());
                    }
                    ((Set) hashMap.get(rVar)).add(bVar2);
                }
            }
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
            Object key = entry2.getKey();
            HashMap hashMap2 = this.f1218c;
            if (!hashMap2.containsKey(key)) {
                ?? obj = new Object();
                obj.f1237b = null;
                obj.f1236a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.f1236a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap2.put((r) entry2.getKey(), obj);
            } else {
                o oVar = (o) hashMap2.get(entry2.getKey());
                for (f1.b bVar3 : (Set) entry2.getValue()) {
                    arrayList.add(new E.g(2, oVar, bVar3));
                }
            }
        }
        return arrayList;
    }
}
