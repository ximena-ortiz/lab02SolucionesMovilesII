package W1;

import java.util.Objects;
/* renamed from: W1.a0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0144a0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f1985a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1986b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0144a0.class != obj.getClass()) {
            return false;
        }
        C0144a0 c0144a0 = (C0144a0) obj;
        if (this.f1985a.equals(c0144a0.f1985a) && this.f1986b.equals(c0144a0.f1986b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1985a, this.f1986b);
    }
}
