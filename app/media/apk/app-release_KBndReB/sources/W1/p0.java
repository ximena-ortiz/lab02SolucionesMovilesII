package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public Long f2143a;

    /* renamed from: b  reason: collision with root package name */
    public Long f2144b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f2143a.equals(p0Var.f2143a) && this.f2144b.equals(p0Var.f2144b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2143a, this.f2144b);
    }
}
