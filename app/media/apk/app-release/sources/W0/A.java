package W0;

import y.V;
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public final int f1766a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.j f1767b;

    public A(int i3, Z0.j jVar) {
        this.f1766a = i3;
        this.f1767b = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        if (this.f1766a != a3.f1766a || !this.f1767b.equals(a3.f1767b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1767b.hashCode() + ((V.g(this.f1766a) + 899) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f1766a == 1) {
            str = "";
        } else {
            str = "-";
        }
        sb.append(str);
        sb.append(this.f1767b.c());
        return sb.toString();
    }
}
