package J0;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final long f746a;

    /* renamed from: b  reason: collision with root package name */
    public final long f747b;

    /* renamed from: c  reason: collision with root package name */
    public final long f748c;

    public a(long j3, long j4, long j5) {
        this.f746a = j3;
        this.f747b = j4;
        this.f748c = j5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f746a == aVar.f746a && this.f747b == aVar.f747b && this.f748c == aVar.f748c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f746a;
        long j4 = this.f747b;
        long j5 = this.f748c;
        return ((((((int) (j3 ^ (j3 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j4 ^ (j4 >>> 32)))) * 1000003) ^ ((int) ((j5 >>> 32) ^ j5));
    }

    public final String toString() {
        return "StartupTime{epochMillis=" + this.f746a + ", elapsedRealtime=" + this.f747b + ", uptimeMillis=" + this.f748c + "}";
    }
}
