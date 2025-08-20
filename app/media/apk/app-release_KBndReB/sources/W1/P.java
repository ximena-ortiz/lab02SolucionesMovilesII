package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class P {

    /* renamed from: a  reason: collision with root package name */
    public g0 f1957a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1958b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || P.class != obj.getClass()) {
            return false;
        }
        P p3 = (P) obj;
        if (this.f1957a.equals(p3.f1957a) && this.f1958b.equals(p3.f1958b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1957a, this.f1958b);
    }
}
