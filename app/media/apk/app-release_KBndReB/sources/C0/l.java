package C0;
/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final int f229a;

    /* renamed from: b  reason: collision with root package name */
    public final long f230b;

    public l(int i3, long j3) {
        this.f229a = i3;
        this.f230b = j3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.f229a == lVar.f229a && this.f230b == lVar.f230b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f230b;
        return ((int) (j3 ^ (j3 >>> 32))) ^ ((this.f229a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f229a + ", eventTimestamp=" + this.f230b + "}";
    }
}
