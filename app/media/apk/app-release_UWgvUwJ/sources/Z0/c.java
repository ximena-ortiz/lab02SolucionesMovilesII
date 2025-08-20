package Z0;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public final long f2638a;

    /* renamed from: b  reason: collision with root package name */
    public final b f2639b;

    public c(long j3, b bVar) {
        this.f2638a = j3;
        if (bVar != null) {
            this.f2639b = bVar;
            return;
        }
        throw new NullPointerException("Null offset");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f2638a == cVar.f2638a && this.f2639b.equals(cVar.f2639b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f2638a;
        return ((((int) ((j3 >>> 32) ^ j3)) ^ 1000003) * 1000003) ^ this.f2639b.hashCode();
    }

    public final String toString() {
        return "IndexState{sequenceNumber=" + this.f2638a + ", offset=" + this.f2639b + "}";
    }
}
