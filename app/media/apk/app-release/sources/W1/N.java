package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class N {

    /* renamed from: a  reason: collision with root package name */
    public g0 f1954a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && N.class == obj.getClass()) {
            return this.f1954a.equals(((N) obj).f1954a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1954a);
    }
}
