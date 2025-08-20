package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a  reason: collision with root package name */
    public Double f1948a;

    /* renamed from: b  reason: collision with root package name */
    public g0 f1949b;

    /* renamed from: c  reason: collision with root package name */
    public Double f1950c;
    public Double d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || J.class != obj.getClass()) {
            return false;
        }
        J j3 = (J) obj;
        if (this.f1948a.equals(j3.f1948a) && this.f1949b.equals(j3.f1949b) && this.f1950c.equals(j3.f1950c) && this.d.equals(j3.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1948a, this.f1949b, this.f1950c, this.d);
    }
}
