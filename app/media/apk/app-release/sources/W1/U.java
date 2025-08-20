package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class U {

    /* renamed from: a  reason: collision with root package name */
    public Double f1964a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && U.class == obj.getClass()) {
            return this.f1964a.equals(((U) obj).f1964a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1964a);
    }
}
