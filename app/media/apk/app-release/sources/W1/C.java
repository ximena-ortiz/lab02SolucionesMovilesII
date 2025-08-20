package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class C {

    /* renamed from: a  reason: collision with root package name */
    public Object f1920a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C.class == obj.getClass()) {
            return this.f1920a.equals(((C) obj).f1920a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1920a);
    }
}
