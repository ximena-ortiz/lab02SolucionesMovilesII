package T0;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f1660a;

    public i0(double[] dArr) {
        this.f1660a = (double[]) dArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i0.class == obj.getClass()) {
            return Arrays.equals(this.f1660a, ((i0) obj).f1660a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1660a);
    }
}
