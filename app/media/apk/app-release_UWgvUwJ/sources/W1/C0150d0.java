package W1;

import java.util.Map;
import java.util.Objects;
/* renamed from: W1.d0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0150d0 {

    /* renamed from: a  reason: collision with root package name */
    public Map f2008a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0150d0.class == obj.getClass()) {
            return this.f2008a.equals(((C0150d0) obj).f2008a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2008a);
    }
}
