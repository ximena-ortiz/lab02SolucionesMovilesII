package h2;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class l implements Map {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f4855a = new HashMap();

    public final double a() {
        HashMap hashMap = this.f4855a;
        if (hashMap.isEmpty()) {
            return 0.0d;
        }
        int i3 = 0;
        int i4 = 0;
        for (k kVar : hashMap.values()) {
            i4++;
            if (kVar.d()) {
                i3++;
            }
        }
        return (i3 / i4) * 100.0d;
    }

    @Override // java.util.Map
    public final void clear() {
        this.f4855a.clear();
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return this.f4855a.containsKey(obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return this.f4855a.containsValue(obj);
    }

    @Override // java.util.Map
    public final Set entrySet() {
        return this.f4855a.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj != this && !this.f4855a.equals(obj)) {
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        return this.f4855a.get(obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f4855a.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f4855a.isEmpty();
    }

    @Override // java.util.Map
    public final Set keySet() {
        return this.f4855a.keySet();
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.f4855a.put(obj, obj2);
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        this.f4855a.putAll(map);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        return this.f4855a.remove(obj);
    }

    @Override // java.util.Map
    public final int size() {
        return this.f4855a.size();
    }

    public final String toString() {
        return this.f4855a.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        return this.f4855a.values();
    }
}
