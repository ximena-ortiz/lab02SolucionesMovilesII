package W1;

import java.util.Objects;
/* loaded from: classes.dex */
public final class v0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2190a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f2191b;

    /* renamed from: c  reason: collision with root package name */
    public Double f2192c;
    public Long d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f2193e;

    /* renamed from: f  reason: collision with root package name */
    public Long f2194f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v0.class != obj.getClass()) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (this.f2190a.equals(v0Var.f2190a) && this.f2191b.equals(v0Var.f2191b) && this.f2192c.equals(v0Var.f2192c) && this.d.equals(v0Var.d) && this.f2193e.equals(v0Var.f2193e) && this.f2194f.equals(v0Var.f2194f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2190a, this.f2191b, this.f2192c, this.d, this.f2193e, this.f2194f);
    }
}
