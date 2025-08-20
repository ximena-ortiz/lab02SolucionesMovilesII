package D2;
/* loaded from: classes.dex */
public final class g extends h {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f430a;

    public g(Throwable th) {
        this.f430a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (kotlin.jvm.internal.i.a(this.f430a, ((g) obj).f430a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f430a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // D2.h
    public final String toString() {
        return "Closed(" + this.f430a + ')';
    }
}
