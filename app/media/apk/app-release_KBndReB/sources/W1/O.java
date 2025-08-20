package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class O {

    /* renamed from: a  reason: collision with root package name */
    public h0 f1955a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1956b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O.class != obj.getClass()) {
            return false;
        }
        O o3 = (O) obj;
        if (this.f1955a.equals(o3.f1955a) && this.f1956b.equals(o3.f1956b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1955a, this.f1956b);
    }
}
