package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class X {

    /* renamed from: a  reason: collision with root package name */
    public Boolean f1970a;

    /* renamed from: b  reason: collision with root package name */
    public Long f1971b;

    /* renamed from: c  reason: collision with root package name */
    public Long f1972c;
    public Boolean d;

    /* renamed from: e  reason: collision with root package name */
    public Long f1973e;

    /* renamed from: f  reason: collision with root package name */
    public Double f1974f;

    /* renamed from: g  reason: collision with root package name */
    public g0 f1975g;

    /* renamed from: h  reason: collision with root package name */
    public Double f1976h;

    /* renamed from: i  reason: collision with root package name */
    public String f1977i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || X.class != obj.getClass()) {
            return false;
        }
        X x3 = (X) obj;
        if (this.f1970a.equals(x3.f1970a) && this.f1971b.equals(x3.f1971b) && this.f1972c.equals(x3.f1972c) && this.d.equals(x3.d) && this.f1973e.equals(x3.f1973e) && this.f1974f.equals(x3.f1974f) && this.f1975g.equals(x3.f1975g) && this.f1976h.equals(x3.f1976h) && this.f1977i.equals(x3.f1977i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1970a, this.f1971b, this.f1972c, this.d, this.f1973e, this.f1974f, this.f1975g, this.f1976h, this.f1977i);
    }
}
