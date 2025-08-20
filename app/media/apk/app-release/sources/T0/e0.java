package T0;
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f1649a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1650b;

    public e0(boolean z3, boolean z4) {
        this.f1649a = z3;
        this.f1650b = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        if (this.f1649a == e0Var.f1649a && this.f1650b == e0Var.f1650b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f1649a ? 1 : 0) * 31) + (this.f1650b ? 1 : 0);
    }

    public final String toString() {
        return "SnapshotMetadata{hasPendingWrites=" + this.f1649a + ", isFromCache=" + this.f1650b + '}';
    }
}
