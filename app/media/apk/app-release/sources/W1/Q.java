package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a  reason: collision with root package name */
    public Double f1959a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1960b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Q.class != obj.getClass()) {
            return false;
        }
        Q q3 = (Q) obj;
        if (this.f1959a.equals(q3.f1959a) && this.f1960b.equals(q3.f1960b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1959a, this.f1960b);
    }
}
