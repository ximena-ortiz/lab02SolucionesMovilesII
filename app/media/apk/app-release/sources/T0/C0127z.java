package T0;

import java.util.List;
import java.util.Objects;
/* renamed from: T0.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0127z extends B {

    /* renamed from: a  reason: collision with root package name */
    public final List f1687a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1688b;

    public C0127z(int i3, List list) {
        this.f1687a = list;
        this.f1688b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0127z.class != obj.getClass()) {
            return false;
        }
        C0127z c0127z = (C0127z) obj;
        if (this.f1688b == c0127z.f1688b && Objects.equals(this.f1687a, c0127z.f1687a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i3;
        int i4 = 0;
        List list = this.f1687a;
        if (list != null) {
            i3 = list.hashCode();
        } else {
            i3 = 0;
        }
        int i5 = i3 * 31;
        int i6 = this.f1688b;
        if (i6 != 0) {
            i4 = y.V.g(i6);
        }
        return i5 + i4;
    }
}
