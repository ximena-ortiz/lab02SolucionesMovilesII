package a1;
/* renamed from: a1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0229g {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.j f2694a;

    /* renamed from: b  reason: collision with root package name */
    public final InterfaceC0238p f2695b;

    public C0229g(Z0.j jVar, InterfaceC0238p interfaceC0238p) {
        this.f2694a = jVar;
        this.f2695b = interfaceC0238p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0229g.class != obj.getClass()) {
            return false;
        }
        C0229g c0229g = (C0229g) obj;
        if (!this.f2694a.equals(c0229g.f2694a)) {
            return false;
        }
        return this.f2695b.equals(c0229g.f2695b);
    }

    public final int hashCode() {
        return this.f2695b.hashCode() + (this.f2694a.hashCode() * 31);
    }
}
