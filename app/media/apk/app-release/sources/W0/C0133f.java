package W0;
/* renamed from: W0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0133f {

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0132e f1851a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.k f1852b;

    public C0133f(EnumC0132e enumC0132e, Z0.k kVar) {
        this.f1851a = enumC0132e;
        this.f1852b = kVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0133f)) {
            return false;
        }
        C0133f c0133f = (C0133f) obj;
        if (!this.f1851a.equals(c0133f.f1851a) || !this.f1852b.equals(c0133f.f1852b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Z0.k kVar = this.f1852b;
        int hashCode = kVar.f2653a.f2648a.hashCode();
        return kVar.f2656e.hashCode() + ((hashCode + ((this.f1851a.hashCode() + 1891) * 31)) * 31);
    }

    public final String toString() {
        return "DocumentViewChange(" + this.f1852b + "," + this.f1851a + ")";
    }
}
