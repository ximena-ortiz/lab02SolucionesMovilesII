package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class w0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2197a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2198b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w0.class != obj.getClass()) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (Objects.equals(this.f2197a, w0Var.f2197a) && Objects.equals(this.f2198b, w0Var.f2198b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2197a, this.f2198b);
    }
}
