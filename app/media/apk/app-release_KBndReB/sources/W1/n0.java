package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a  reason: collision with root package name */
    public o0 f2131a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2132b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n0.class != obj.getClass()) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (this.f2131a.equals(n0Var.f2131a) && Objects.equals(this.f2132b, n0Var.f2132b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2131a, this.f2132b);
    }
}
