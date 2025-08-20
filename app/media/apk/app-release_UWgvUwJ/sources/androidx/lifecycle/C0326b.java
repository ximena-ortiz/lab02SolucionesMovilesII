package androidx.lifecycle;

import java.lang.reflect.Method;
/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0326b {

    /* renamed from: a  reason: collision with root package name */
    public final int f3388a;

    /* renamed from: b  reason: collision with root package name */
    public final Method f3389b;

    public C0326b(int i3, Method method) {
        this.f3388a = i3;
        this.f3389b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0326b)) {
            return false;
        }
        C0326b c0326b = (C0326b) obj;
        if (this.f3388a == c0326b.f3388a && this.f3389b.getName().equals(c0326b.f3389b.getName())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3389b.getName().hashCode() + (this.f3388a * 31);
    }
}
