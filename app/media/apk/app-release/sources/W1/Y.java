package W1;

import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public final class Y {

    /* renamed from: a  reason: collision with root package name */
    public String f1978a;

    /* renamed from: b  reason: collision with root package name */
    public g0 f1979b;

    /* renamed from: c  reason: collision with root package name */
    public h0 f1980c;
    public List d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Y.class != obj.getClass()) {
            return false;
        }
        Y y3 = (Y) obj;
        if (this.f1978a.equals(y3.f1978a) && this.f1979b.equals(y3.f1979b) && this.f1980c.equals(y3.f1980c) && this.d.equals(y3.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1978a, this.f1979b, this.f1980c, this.d);
    }
}
