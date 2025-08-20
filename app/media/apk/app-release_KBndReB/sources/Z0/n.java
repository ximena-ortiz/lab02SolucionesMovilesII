package Z0;

import J0.q;
/* loaded from: classes.dex */
public final class n implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final n f2661b = new n(new q(0, 0));

    /* renamed from: a  reason: collision with root package name */
    public final q f2662a;

    public n(q qVar) {
        this.f2662a = qVar;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public final int compareTo(n nVar) {
        return this.f2662a.compareTo(nVar.f2662a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof n) && compareTo((n) obj) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2662a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SnapshotVersion(seconds=");
        q qVar = this.f2662a;
        sb.append(qVar.f780a);
        sb.append(", nanos=");
        sb.append(qVar.f781b);
        sb.append(")");
        return sb.toString();
    }
}
