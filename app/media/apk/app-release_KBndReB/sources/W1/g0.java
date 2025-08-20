package W1;

import java.util.ArrayList;
import java.util.Objects;
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f2037a;

    /* renamed from: b  reason: collision with root package name */
    public Double f2038b;

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.f2037a);
        arrayList.add(this.f2038b);
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g0.class != obj.getClass()) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (this.f2037a.equals(g0Var.f2037a) && this.f2038b.equals(g0Var.f2038b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2037a, this.f2038b);
    }
}
