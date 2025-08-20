package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class S {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1961a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && S.class == obj.getClass()) {
            return this.f1961a.equals(((S) obj).f1961a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1961a);
    }
}
