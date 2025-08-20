package T0;
/* renamed from: T0.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0111i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1657a;

    /* renamed from: b  reason: collision with root package name */
    public final Z f1658b;

    /* renamed from: c  reason: collision with root package name */
    public final int f1659c;
    public final int d;

    public C0111i(Z z3, int i3, int i4, int i5) {
        this.f1657a = i3;
        this.f1658b = z3;
        this.f1659c = i4;
        this.d = i5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0111i)) {
            return false;
        }
        C0111i c0111i = (C0111i) obj;
        if (!y.V.c(this.f1657a, c0111i.f1657a) || !this.f1658b.equals(c0111i.f1658b) || this.f1659c != c0111i.f1659c || this.d != c0111i.d) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f1658b.hashCode() + (y.V.g(this.f1657a) * 31)) * 31) + this.f1659c) * 31) + this.d;
    }
}
