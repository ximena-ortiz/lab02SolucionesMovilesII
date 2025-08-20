package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f2179a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2180b;

    /* renamed from: c  reason: collision with root package name */
    public Double f2181c;
    public Double d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u0.class != obj.getClass()) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (this.f2179a.equals(u0Var.f2179a) && this.f2180b.equals(u0Var.f2180b) && this.f2181c.equals(u0Var.f2181c) && this.d.equals(u0Var.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2179a, this.f2180b, this.f2181c, this.d);
    }
}
