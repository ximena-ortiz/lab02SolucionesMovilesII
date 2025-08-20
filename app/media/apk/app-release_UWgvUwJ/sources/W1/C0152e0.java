package W1;

import java.util.Objects;
/* renamed from: W1.e0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0152e0 {

    /* renamed from: a  reason: collision with root package name */
    public String f2010a;

    /* renamed from: b  reason: collision with root package name */
    public String f2011b;

    /* renamed from: c  reason: collision with root package name */
    public C0144a0 f2012c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0152e0.class != obj.getClass()) {
            return false;
        }
        C0152e0 c0152e0 = (C0152e0) obj;
        if (Objects.equals(this.f2010a, c0152e0.f2010a) && Objects.equals(this.f2011b, c0152e0.f2011b) && this.f2012c.equals(c0152e0.f2012c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f2010a, this.f2011b, this.f2012c);
    }
}
