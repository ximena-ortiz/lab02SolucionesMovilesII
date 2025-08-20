package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class E {

    /* renamed from: a  reason: collision with root package name */
    public String f1929a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1930b;

    /* renamed from: c  reason: collision with root package name */
    public C0144a0 f1931c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || E.class != obj.getClass()) {
            return false;
        }
        E e3 = (E) obj;
        if (this.f1929a.equals(e3.f1929a) && this.f1930b.equals(e3.f1930b) && Objects.equals(this.f1931c, e3.f1931c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1929a, this.f1930b, this.f1931c);
    }
}
