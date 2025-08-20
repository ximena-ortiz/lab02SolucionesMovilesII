package W1;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class t0 {

    /* renamed from: a  reason: collision with root package name */
    public Long f2176a;

    /* renamed from: b  reason: collision with root package name */
    public Long f2177b;

    /* renamed from: c  reason: collision with root package name */
    public byte[] f2178c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t0.class != obj.getClass()) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (this.f2176a.equals(t0Var.f2176a) && this.f2177b.equals(t0Var.f2177b) && Arrays.equals(this.f2178c, t0Var.f2178c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f2178c) + (Objects.hash(this.f2176a, this.f2177b) * 31);
    }
}
