package V0;

import Z0.n;
/* loaded from: classes.dex */
public final class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f1755a;

    /* renamed from: b  reason: collision with root package name */
    public final h f1756b;

    /* renamed from: c  reason: collision with root package name */
    public final n f1757c;

    public i(String str, h hVar, n nVar) {
        this.f1755a = str;
        this.f1756b = hVar;
        this.f1757c = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f1755a.equals(iVar.f1755a) || !this.f1756b.equals(iVar.f1756b)) {
            return false;
        }
        return this.f1757c.equals(iVar.f1757c);
    }

    public final int hashCode() {
        int hashCode = this.f1756b.hashCode();
        return this.f1757c.f2662a.hashCode() + ((hashCode + (this.f1755a.hashCode() * 31)) * 31);
    }
}
