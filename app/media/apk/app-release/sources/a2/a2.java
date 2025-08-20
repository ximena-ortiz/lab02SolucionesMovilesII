package a2;

import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class a2 {

    /* renamed from: a  reason: collision with root package name */
    public final Y1.O f3069a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f3070b;

    public a2(Y1.O o3, Object obj) {
        this.f3069a = o3;
        this.f3070b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a2.class != obj.getClass()) {
            return false;
        }
        a2 a2Var = (a2) obj;
        if (AbstractC0822g.e(this.f3069a, a2Var.f3069a) && AbstractC0822g.e(this.f3070b, a2Var.f3070b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3069a, this.f3070b});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f3069a, "provider");
        X2.a(this.f3070b, "config");
        return X2.toString();
    }
}
