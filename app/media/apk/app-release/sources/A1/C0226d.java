package a1;
/* renamed from: a1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0226d {

    /* renamed from: a  reason: collision with root package name */
    public final int f2690a;

    /* renamed from: b  reason: collision with root package name */
    public final AbstractC0230h f2691b;

    public C0226d(int i3, AbstractC0230h abstractC0230h) {
        this.f2690a = i3;
        this.f2691b = abstractC0230h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0226d)) {
            return false;
        }
        C0226d c0226d = (C0226d) obj;
        if (this.f2690a == c0226d.f2690a && this.f2691b.equals(c0226d.f2691b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2690a ^ 1000003) * 1000003) ^ this.f2691b.hashCode();
    }

    public final String toString() {
        return "Overlay{largestBatchId=" + this.f2690a + ", mutation=" + this.f2691b + "}";
    }
}
