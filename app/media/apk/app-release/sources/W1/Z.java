package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class Z {

    /* renamed from: a  reason: collision with root package name */
    public String f1981a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Z.class == obj.getClass()) {
            return this.f1981a.equals(((Z) obj).f1981a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1981a);
    }
}
