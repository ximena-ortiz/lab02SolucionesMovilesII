package x2;
/* loaded from: classes.dex */
public final class f extends d {
    public static final f d = new d(1, 0, 1);

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (!isEmpty() || !((f) obj).isEmpty()) {
                f fVar = (f) obj;
                if (this.f5955a == fVar.f5955a) {
                    if (this.f5956b == fVar.f5956b) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final boolean f(int i3) {
        if (this.f5955a <= i3 && i3 <= this.f5956b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f5955a * 31) + this.f5956b;
    }

    public final boolean isEmpty() {
        if (this.f5955a > this.f5956b) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return this.f5955a + ".." + this.f5956b;
    }
}
