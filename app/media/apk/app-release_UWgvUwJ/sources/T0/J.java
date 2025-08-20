package T0;

import java.util.Objects;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a  reason: collision with root package name */
    public final String f1605a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1606b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1607c;
    public final long d = 104857600;

    /* renamed from: e  reason: collision with root package name */
    public final S f1608e;

    public J(I i3) {
        this.f1605a = i3.f1601a;
        this.f1606b = i3.f1602b;
        this.f1607c = i3.f1603c;
        this.f1608e = i3.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || J.class != obj.getClass()) {
            return false;
        }
        J j3 = (J) obj;
        if (this.f1606b != j3.f1606b || this.f1607c != j3.f1607c || this.d != j3.d || !this.f1605a.equals(j3.f1605a)) {
            return false;
        }
        return Objects.equals(this.f1608e, j3.f1608e);
    }

    public final int hashCode() {
        int i3;
        long j3 = this.d;
        int hashCode = ((((((this.f1605a.hashCode() * 31) + (this.f1606b ? 1 : 0)) * 31) + (this.f1607c ? 1 : 0)) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        S s2 = this.f1608e;
        if (s2 != null) {
            i3 = s2.hashCode();
        } else {
            i3 = 0;
        }
        return hashCode + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FirebaseFirestoreSettings{host=");
        sb.append(this.f1605a);
        sb.append(", sslEnabled=");
        sb.append(this.f1606b);
        sb.append(", persistenceEnabled=");
        sb.append(this.f1607c);
        sb.append(", cacheSizeBytes=");
        sb.append(this.d);
        sb.append(", cacheSettings=");
        S s2 = this.f1608e;
        sb.append(s2);
        if (sb.toString() == null) {
            return "null";
        }
        return s2.toString() + "}";
    }
}
