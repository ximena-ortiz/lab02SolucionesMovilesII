package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class F {

    /* renamed from: a  reason: collision with root package name */
    public String f1932a;

    /* renamed from: b  reason: collision with root package name */
    public i0 f1933b;

    /* renamed from: c  reason: collision with root package name */
    public Double f1934c;
    public Double d;

    /* renamed from: e  reason: collision with root package name */
    public Double f1935e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || F.class != obj.getClass()) {
            return false;
        }
        F f3 = (F) obj;
        if (this.f1932a.equals(f3.f1932a) && this.f1933b.equals(f3.f1933b) && this.f1934c.equals(f3.f1934c) && Objects.equals(this.d, f3.d) && Objects.equals(this.f1935e, f3.f1935e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1932a, this.f1933b, this.f1934c, this.d, this.f1935e);
    }
}
