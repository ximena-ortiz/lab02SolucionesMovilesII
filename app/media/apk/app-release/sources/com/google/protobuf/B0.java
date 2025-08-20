package com.google.protobuf;

import java.util.Map;
/* loaded from: classes.dex */
public final class B0 implements Map.Entry, Comparable {

    /* renamed from: a  reason: collision with root package name */
    public final Comparable f4410a;

    /* renamed from: b  reason: collision with root package name */
    public Object f4411b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0504x0 f4412c;

    public B0(C0504x0 c0504x0, Comparable comparable, Object obj) {
        this.f4412c = c0504x0;
        this.f4410a = comparable;
        this.f4411b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f4410a.compareTo(((B0) obj).f4410a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        boolean equals;
        boolean equals2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Comparable comparable = this.f4410a;
        if (comparable == null) {
            if (key == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = comparable.equals(key);
        }
        if (equals) {
            Object obj2 = this.f4411b;
            Object value = entry.getValue();
            if (obj2 == null) {
                if (value == null) {
                    equals2 = true;
                } else {
                    equals2 = false;
                }
            } else {
                equals2 = obj2.equals(value);
            }
            if (equals2) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4410a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4411b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        int hashCode;
        int i3 = 0;
        Comparable comparable = this.f4410a;
        if (comparable == null) {
            hashCode = 0;
        } else {
            hashCode = comparable.hashCode();
        }
        Object obj = this.f4411b;
        if (obj != null) {
            i3 = obj.hashCode();
        }
        return i3 ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f4412c.b();
        Object obj2 = this.f4411b;
        this.f4411b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f4410a + "=" + this.f4411b;
    }
}
