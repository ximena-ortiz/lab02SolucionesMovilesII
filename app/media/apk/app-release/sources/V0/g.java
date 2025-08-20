package V0;

import Z0.n;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Z0.h f1750a;

    /* renamed from: b  reason: collision with root package name */
    public final n f1751b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f1752c;
    public final ArrayList d;

    public g(Z0.h hVar, n nVar, boolean z3, ArrayList arrayList) {
        this.f1750a = hVar;
        this.f1751b = nVar;
        this.f1752c = z3;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f1752c != gVar.f1752c || !this.f1750a.equals(gVar.f1750a) || !this.f1751b.equals(gVar.f1751b)) {
            return false;
        }
        return this.d.equals(gVar.d);
    }

    public final int hashCode() {
        int hashCode = this.f1751b.f2662a.hashCode();
        return this.d.hashCode() + ((((hashCode + (this.f1750a.f2648a.hashCode() * 31)) * 31) + (this.f1752c ? 1 : 0)) * 31);
    }
}
