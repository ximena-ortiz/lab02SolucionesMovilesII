package W0;
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    public final v f1904a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.h f1905b;

    public w(v vVar, Z0.h hVar) {
        this.f1904a = vVar;
        this.f1905b = hVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (!this.f1904a.equals(wVar.f1904a) || !this.f1905b.equals(wVar.f1905b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1905b.f2648a.hashCode() + ((this.f1904a.hashCode() + 2077) * 31);
    }
}
