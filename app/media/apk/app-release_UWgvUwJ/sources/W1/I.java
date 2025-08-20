package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a  reason: collision with root package name */
    public Double f1947a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && I.class == obj.getClass()) {
            return Objects.equals(this.f1947a, ((I) obj).f1947a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1947a);
    }
}
