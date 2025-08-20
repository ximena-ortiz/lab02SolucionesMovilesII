package g1;

import W1.C0173z;
import com.google.android.gms.common.internal.F;
import java.util.Arrays;
/* renamed from: g1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0569b {

    /* renamed from: a  reason: collision with root package name */
    public String f4803a;

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0569b)) {
            return false;
        }
        return F.k(this.f4803a, ((C0569b) obj).f4803a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4803a});
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(this.f4803a, "token");
        return c0173z.toString();
    }
}
