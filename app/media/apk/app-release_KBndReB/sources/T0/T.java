package T0;
/* loaded from: classes.dex */
public final class T implements S {

    /* renamed from: a  reason: collision with root package name */
    public U f1628a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && T.class == obj.getClass()) {
            return this.f1628a.equals(((T) obj).f1628a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1628a.hashCode();
    }

    public final String toString() {
        return "MemoryCacheSettings{gcSettings=" + this.f1628a + "}";
    }
}
