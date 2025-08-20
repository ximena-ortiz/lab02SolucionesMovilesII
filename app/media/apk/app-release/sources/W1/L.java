package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class L {

    /* renamed from: a  reason: collision with root package name */
    public Object f1952a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && L.class == obj.getClass()) {
            return this.f1952a.equals(((L) obj).f1952a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1952a);
    }
}
