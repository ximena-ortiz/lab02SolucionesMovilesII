package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public g0 f2041a;

    /* renamed from: b  reason: collision with root package name */
    public g0 f2042b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (this.f2041a.equals(h0Var.f2041a) && this.f2042b.equals(h0Var.f2042b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2041a, this.f2042b);
    }
}
