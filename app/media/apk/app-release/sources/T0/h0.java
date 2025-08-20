package T0;
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f1656a;

    public h0(int i3) {
        this.f1656a = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0.class == obj.getClass() && this.f1656a == ((h0) obj).f1656a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1656a;
    }

    public final String toString() {
        return "TransactionOptions{maxAttempts=" + this.f1656a + '}';
    }
}
