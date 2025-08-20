package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a  reason: collision with root package name */
    public String f1926a;

    /* renamed from: b  reason: collision with root package name */
    public String f1927b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || D.class != obj.getClass()) {
            return false;
        }
        D d = (D) obj;
        if (this.f1926a.equals(d.f1926a) && Objects.equals(this.f1927b, d.f1927b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1926a, this.f1927b);
    }
}
