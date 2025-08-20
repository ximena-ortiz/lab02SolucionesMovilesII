package O0;
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final r f1225a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f1226b;

    public i(r rVar, boolean z3) {
        this.f1225a = rVar;
        this.f1226b = z3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!iVar.f1225a.equals(this.f1225a) || iVar.f1226b != this.f1226b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f1225a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f1226b).hashCode();
    }
}
