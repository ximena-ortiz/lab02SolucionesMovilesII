package Y0;

import a1.AbstractC0230h;
import a1.C0226d;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
/* renamed from: Y0.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0192t implements InterfaceC0175b {

    /* renamed from: a  reason: collision with root package name */
    public final TreeMap f2378a = new TreeMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2379b = new HashMap();

    @Override // Y0.InterfaceC0175b
    public final void b(int i3, HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            AbstractC0230h abstractC0230h = (AbstractC0230h) entry.getValue();
            Object[] objArr = {entry.getKey()};
            if (abstractC0230h != null) {
                TreeMap treeMap = this.f2378a;
                Z0.h hVar = abstractC0230h.f2696a;
                C0226d c0226d = (C0226d) treeMap.get(hVar);
                HashMap hashMap2 = this.f2379b;
                if (c0226d != null) {
                    ((Set) hashMap2.get(Integer.valueOf(c0226d.f2690a))).remove(hVar);
                }
                treeMap.put(hVar, new C0226d(i3, abstractC0230h));
                if (hashMap2.get(Integer.valueOf(i3)) == null) {
                    hashMap2.put(Integer.valueOf(i3), new HashSet());
                }
                ((Set) hashMap2.get(Integer.valueOf(i3))).add(hVar);
            } else {
                throw new NullPointerException(String.format(Locale.US, "null value for key: %s", objArr));
            }
        }
    }

    @Override // Y0.InterfaceC0175b
    public final void h(int i3) {
        HashMap hashMap = this.f2379b;
        if (hashMap.containsKey(Integer.valueOf(i3))) {
            hashMap.remove(Integer.valueOf(i3));
            for (Z0.h hVar : (Set) hashMap.get(Integer.valueOf(i3))) {
                this.f2378a.remove(hVar);
            }
        }
    }

    @Override // Y0.InterfaceC0175b
    public final HashMap n(TreeSet treeSet) {
        HashMap hashMap = new HashMap();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Z0.h hVar = (Z0.h) it.next();
            C0226d c0226d = (C0226d) this.f2378a.get(hVar);
            if (c0226d != null) {
                hashMap.put(hVar, c0226d);
            }
        }
        return hashMap;
    }

    @Override // Y0.InterfaceC0175b
    public final HashMap q(int i3, int i4, String str) {
        int i5;
        TreeMap treeMap = new TreeMap();
        for (C0226d c0226d : this.f2378a.values()) {
            Z0.m mVar = c0226d.f2691b.f2696a.f2648a;
            if (mVar.g(mVar.f2642a.size() - 2).equals(str) && (i5 = c0226d.f2690a) > i3) {
                Map map = (Map) treeMap.get(Integer.valueOf(i5));
                if (map == null) {
                    map = new HashMap();
                    treeMap.put(Integer.valueOf(i5), map);
                }
                map.put(c0226d.f2691b.f2696a, c0226d);
            }
        }
        HashMap hashMap = new HashMap();
        for (Map map2 : treeMap.values()) {
            hashMap.putAll(map2);
            if (hashMap.size() >= i4) {
                break;
            }
        }
        return hashMap;
    }

    @Override // Y0.InterfaceC0175b
    public final C0226d v(Z0.h hVar) {
        return (C0226d) this.f2378a.get(hVar);
    }

    @Override // Y0.InterfaceC0175b
    public final HashMap x(Z0.m mVar, int i3) {
        HashMap hashMap = new HashMap();
        int size = mVar.f2642a.size() + 1;
        for (C0226d c0226d : this.f2378a.tailMap(new Z0.h((Z0.m) mVar.b(""))).values()) {
            Z0.h hVar = c0226d.f2691b.f2696a;
            if (!mVar.i(hVar.f2648a)) {
                break;
            } else if (hVar.f2648a.f2642a.size() == size && c0226d.f2690a > i3) {
                hashMap.put(c0226d.f2691b.f2696a, c0226d);
            }
        }
        return hashMap;
    }
}
