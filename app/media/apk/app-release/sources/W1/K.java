package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class K {

    /* renamed from: a  reason: collision with root package name */
    public h0 f1951a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && K.class == obj.getClass()) {
            return Objects.equals(this.f1951a, ((K) obj).f1951a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1951a);
    }
}
