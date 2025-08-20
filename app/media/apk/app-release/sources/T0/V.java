package T0;
/* loaded from: classes.dex */
public final class V implements S {

    /* renamed from: a  reason: collision with root package name */
    public final long f1630a;

    public V(long j3) {
        this.f1630a = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && V.class == obj.getClass() && this.f1630a == ((V) obj).f1630a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j3 = this.f1630a;
        return (int) (j3 ^ (j3 >>> 32));
    }

    public final String toString() {
        return "PersistentCacheSettings{sizeBytes=" + this.f1630a + '}';
    }
}
