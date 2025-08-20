package W1;

import java.util.Objects;
/* renamed from: W1.b0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0146b0 {

    /* renamed from: a  reason: collision with root package name */
    public Double f1990a;

    /* renamed from: b  reason: collision with root package name */
    public Double f1991b;

    /* renamed from: c  reason: collision with root package name */
    public Double f1992c;
    public Double d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0146b0.class != obj.getClass()) {
            return false;
        }
        C0146b0 c0146b0 = (C0146b0) obj;
        if (this.f1990a.equals(c0146b0.f1990a) && this.f1991b.equals(c0146b0.f1991b) && this.f1992c.equals(c0146b0.f1992c) && this.d.equals(c0146b0.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1990a, this.f1991b, this.f1992c, this.d);
    }
}
