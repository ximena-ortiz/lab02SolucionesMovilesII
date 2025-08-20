package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a  reason: collision with root package name */
    public J f1953a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && M.class == obj.getClass()) {
            return this.f1953a.equals(((M) obj).f1953a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1953a);
    }
}
