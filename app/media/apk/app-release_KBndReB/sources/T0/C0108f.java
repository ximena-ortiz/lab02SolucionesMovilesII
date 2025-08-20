package T0;

import java.util.Map;
import java.util.Objects;
import n1.H0;
/* renamed from: T0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0108f {

    /* renamed from: a  reason: collision with root package name */
    public final C0107e f1651a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f1652b;

    public C0108f(C0107e c0107e, Map map) {
        c0107e.getClass();
        this.f1651a = c0107e;
        this.f1652b = map;
    }

    public final long a() {
        Long l3 = null;
        AbstractC0106d abstractC0106d = new AbstractC0106d(null, "count");
        Number number = (Number) c(abstractC0106d);
        if (number != null) {
            l3 = Long.valueOf(number.longValue());
        }
        if (l3 != null) {
            return l3.longValue();
        }
        throw new IllegalArgumentException(W0.z.h(new StringBuilder("RunAggregationQueryResponse alias "), abstractC0106d.f1643c, " is null"));
    }

    public final Object b(AbstractC0106d abstractC0106d) {
        Map map = this.f1652b;
        String str = abstractC0106d.f1643c;
        if (map.containsKey(str)) {
            Y y3 = this.f1651a.f1647a;
            return new B.d(26, y3.f1632b, EnumC0117o.d).k((H0) map.get(str));
        }
        throw new IllegalArgumentException("'" + abstractC0106d.f1642b + "(" + abstractC0106d.a() + ")' was not requested in the aggregation query.");
    }

    public final Object c(AbstractC0106d abstractC0106d) {
        Object b3 = b(abstractC0106d);
        if (b3 == null) {
            return null;
        }
        if (Number.class.isInstance(b3)) {
            return Number.class.cast(b3);
        }
        throw new RuntimeException("AggregateField '" + abstractC0106d.f1643c + "' is not a " + Number.class.getName());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0108f)) {
            return false;
        }
        C0108f c0108f = (C0108f) obj;
        if (this.f1651a.equals(c0108f.f1651a) && this.f1652b.equals(c0108f.f1652b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1651a, this.f1652b);
    }
}
