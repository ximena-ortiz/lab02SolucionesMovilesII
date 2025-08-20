package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class V {

    /* renamed from: a  reason: collision with root package name */
    public W f1965a;

    /* renamed from: b  reason: collision with root package name */
    public C f1966b;

    /* renamed from: c  reason: collision with root package name */
    public Double f1967c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || V.class != obj.getClass()) {
            return false;
        }
        V v3 = (V) obj;
        if (this.f1965a.equals(v3.f1965a) && Objects.equals(this.f1966b, v3.f1966b) && Objects.equals(this.f1967c, v3.f1967c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1965a, this.f1966b, this.f1967c);
    }
}
