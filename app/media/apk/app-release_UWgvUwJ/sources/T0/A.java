package T0;

import W0.EnumC0137j;
import java.util.Objects;
/* loaded from: classes.dex */
public final class A extends B {

    /* renamed from: a  reason: collision with root package name */
    public final C0120s f1577a;

    /* renamed from: b  reason: collision with root package name */
    public final EnumC0137j f1578b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1579c;

    public A(C0120s c0120s, EnumC0137j enumC0137j, Object obj) {
        this.f1577a = c0120s;
        this.f1578b = enumC0137j;
        this.f1579c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a3 = (A) obj;
        if (this.f1578b == a3.f1578b && Objects.equals(this.f1577a, a3.f1577a) && Objects.equals(this.f1579c, a3.f1579c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4;
        int i5 = 0;
        C0120s c0120s = this.f1577a;
        if (c0120s != null) {
            i3 = c0120s.f1681a.hashCode();
        } else {
            i3 = 0;
        }
        int i6 = i3 * 31;
        EnumC0137j enumC0137j = this.f1578b;
        if (enumC0137j != null) {
            i4 = enumC0137j.hashCode();
        } else {
            i4 = 0;
        }
        int i7 = (i6 + i4) * 31;
        Object obj = this.f1579c;
        if (obj != null) {
            i5 = obj.hashCode();
        }
        return i7 + i5;
    }
}
