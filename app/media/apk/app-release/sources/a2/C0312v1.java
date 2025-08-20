package a2;

import Y1.C0199d;
import java.util.Arrays;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* renamed from: a2.v1  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312v1 {

    /* renamed from: a  reason: collision with root package name */
    public final C0199d f3299a;

    /* renamed from: b  reason: collision with root package name */
    public final Y1.b0 f3300b;

    /* renamed from: c  reason: collision with root package name */
    public final Y1.d0 f3301c;

    public C0312v1(Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d) {
        AbstractC0832d.h(d0Var, "method");
        this.f3301c = d0Var;
        AbstractC0832d.h(b0Var, "headers");
        this.f3300b = b0Var;
        AbstractC0832d.h(c0199d, "callOptions");
        this.f3299a = c0199d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0312v1.class != obj.getClass()) {
            return false;
        }
        C0312v1 c0312v1 = (C0312v1) obj;
        if (AbstractC0822g.e(this.f3299a, c0312v1.f3299a) && AbstractC0822g.e(this.f3300b, c0312v1.f3300b) && AbstractC0822g.e(this.f3301c, c0312v1.f3301c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3299a, this.f3300b, this.f3301c});
    }

    public final String toString() {
        return "[method=" + this.f3301c + " headers=" + this.f3300b + " callOptions=" + this.f3299a + "]";
    }
}
