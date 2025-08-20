package W1;

import java.util.Arrays;
import java.util.Objects;
/* loaded from: classes.dex */
public final class G {

    /* renamed from: a  reason: collision with root package name */
    public byte[] f1941a;

    /* renamed from: b  reason: collision with root package name */
    public C0144a0 f1942b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || G.class != obj.getClass()) {
            return false;
        }
        G g3 = (G) obj;
        if (Arrays.equals(this.f1941a, g3.f1941a) && Objects.equals(this.f1942b, g3.f1942b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1941a) + (Objects.hash(this.f1942b) * 31);
    }
}
