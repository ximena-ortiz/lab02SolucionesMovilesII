package j2;

import java.io.Serializable;
/* loaded from: classes.dex */
public final class d implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Object f5303a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f5304b;

    public d(Object obj, Object obj2) {
        this.f5303a = obj;
        this.f5304b = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (kotlin.jvm.internal.i.a(this.f5303a, dVar.f5303a) && kotlin.jvm.internal.i.a(this.f5304b, dVar.f5304b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i3 = 0;
        Object obj = this.f5303a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i4 = hashCode * 31;
        Object obj2 = this.f5304b;
        if (obj2 != null) {
            i3 = obj2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "(" + this.f5303a + ", " + this.f5304b + ')';
    }
}
