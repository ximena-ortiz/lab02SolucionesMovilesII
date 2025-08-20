package W1;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f1943a;

    /* renamed from: b  reason: collision with root package name */
    public i0 f1944b;

    /* renamed from: c  reason: collision with root package name */
    public Double f1945c;
    public Double d;

    /* renamed from: e  reason: collision with root package name */
    public Double f1946e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || H.class != obj.getClass()) {
            return false;
        }
        H h3 = (H) obj;
        if (Arrays.equals(this.f1943a, h3.f1943a) && this.f1944b.equals(h3.f1944b) && this.f1945c.equals(h3.f1945c) && Objects.equals(this.d, h3.d) && Objects.equals(this.f1946e, h3.f1946e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1943a) + (Objects.hash(this.f1944b, this.f1945c, this.d, this.f1946e) * 31);
    }
}
