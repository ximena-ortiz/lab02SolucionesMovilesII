package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class T {

    /* renamed from: a  reason: collision with root package name */
    public Double f1962a;

    /* renamed from: b  reason: collision with root package name */
    public C0144a0 f1963b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || T.class != obj.getClass()) {
            return false;
        }
        T t2 = (T) obj;
        if (this.f1962a.equals(t2.f1962a) && Objects.equals(this.f1963b, t2.f1963b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1962a, this.f1963b);
    }
}
