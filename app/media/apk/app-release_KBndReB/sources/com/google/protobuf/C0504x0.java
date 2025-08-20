package com.google.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
/* renamed from: com.google.protobuf.x0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0504x0 extends AbstractMap {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f4588i = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f4589a;
    public boolean d;

    /* renamed from: e  reason: collision with root package name */
    public volatile D0 f4592e;

    /* renamed from: b  reason: collision with root package name */
    public List f4590b = Collections.emptyList();

    /* renamed from: c  reason: collision with root package name */
    public Map f4591c = Collections.emptyMap();

    /* renamed from: f  reason: collision with root package name */
    public Map f4593f = Collections.emptyMap();

    public C0504x0(int i3) {
        this.f4589a = i3;
    }

    public final int a(Comparable comparable) {
        int i3;
        int size = this.f4590b.size();
        int i4 = size - 1;
        if (i4 >= 0) {
            int compareTo = comparable.compareTo(((B0) this.f4590b.get(i4)).f4410a);
            if (compareTo > 0) {
                i3 = size + 1;
                return -i3;
            } else if (compareTo == 0) {
                return i4;
            }
        }
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) / 2;
            int compareTo2 = comparable.compareTo(((B0) this.f4590b.get(i6)).f4410a);
            if (compareTo2 < 0) {
                i4 = i6 - 1;
            } else if (compareTo2 > 0) {
                i5 = i6 + 1;
            } else {
                return i6;
            }
        }
        i3 = i5 + 1;
        return -i3;
    }

    public final void b() {
        if (!this.d) {
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final Map.Entry c(int i3) {
        return (Map.Entry) this.f4590b.get(i3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (!this.f4590b.isEmpty()) {
            this.f4590b.clear();
        }
        if (!this.f4591c.isEmpty()) {
            this.f4591c.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        if (a(comparable) < 0 && !this.f4591c.containsKey(comparable)) {
            return false;
        }
        return true;
    }

    public final Iterable d() {
        if (this.f4591c.isEmpty()) {
            return A0.f4405b;
        }
        return this.f4591c.entrySet();
    }

    public final SortedMap e() {
        b();
        if (this.f4591c.isEmpty() && !(this.f4591c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f4591c = treeMap;
            this.f4593f = treeMap.descendingMap();
        }
        return (SortedMap) this.f4591c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f4592e == null) {
            this.f4592e = new D0(this);
        }
        return this.f4592e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0504x0)) {
            return super.equals(obj);
        }
        C0504x0 c0504x0 = (C0504x0) obj;
        int size = size();
        if (size != c0504x0.size()) {
            return false;
        }
        int size2 = this.f4590b.size();
        if (size2 != c0504x0.f4590b.size()) {
            return ((AbstractSet) entrySet()).equals(c0504x0.entrySet());
        }
        for (int i3 = 0; i3 < size2; i3++) {
            if (!c(i3).equals(c0504x0.c(i3))) {
                return false;
            }
        }
        if (size2 == size) {
            return true;
        }
        return this.f4591c.equals(c0504x0.f4591c);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f */
    public final Object put(Comparable comparable, Object obj) {
        b();
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((B0) this.f4590b.get(a3)).setValue(obj);
        }
        b();
        boolean isEmpty = this.f4590b.isEmpty();
        int i3 = this.f4589a;
        if (isEmpty && !(this.f4590b instanceof ArrayList)) {
            this.f4590b = new ArrayList(i3);
        }
        int i4 = -(a3 + 1);
        if (i4 >= i3) {
            return e().put(comparable, obj);
        }
        if (this.f4590b.size() == i3) {
            B0 b02 = (B0) this.f4590b.remove(i3 - 1);
            e().put(b02.f4410a, b02.f4411b);
        }
        this.f4590b.add(i4, new B0(this, comparable, obj));
        return null;
    }

    public final Object g(int i3) {
        b();
        Object obj = ((B0) this.f4590b.remove(i3)).f4411b;
        if (!this.f4591c.isEmpty()) {
            Iterator it = e().entrySet().iterator();
            List list = this.f4590b;
            Map.Entry entry = (Map.Entry) it.next();
            list.add(new B0(this, (Comparable) entry.getKey(), entry.getValue()));
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return ((B0) this.f4590b.get(a3)).f4411b;
        }
        return this.f4591c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int size = this.f4590b.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += ((B0) this.f4590b.get(i4)).hashCode();
        }
        if (this.f4591c.size() > 0) {
            return i3 + this.f4591c.hashCode();
        }
        return i3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        Comparable comparable = (Comparable) obj;
        int a3 = a(comparable);
        if (a3 >= 0) {
            return g(a3);
        }
        if (this.f4591c.isEmpty()) {
            return null;
        }
        return this.f4591c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f4591c.size() + this.f4590b.size();
    }
}
