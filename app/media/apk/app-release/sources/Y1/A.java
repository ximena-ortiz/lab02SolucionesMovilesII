package Y1;

import a2.C0314w0;
import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class A {

    /* renamed from: a  reason: collision with root package name */
    public final String f2399a;

    /* renamed from: b  reason: collision with root package name */
    public final EnumC0220z f2400b;

    /* renamed from: c  reason: collision with root package name */
    public final long f2401c;
    public final C0314w0 d;

    public A(String str, EnumC0220z enumC0220z, long j3, C0314w0 c0314w0) {
        this.f2399a = str;
        this.f2400b = enumC0220z;
        this.f2401c = j3;
        this.d = c0314w0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof A)) {
            return false;
        }
        A a3 = (A) obj;
        if (!AbstractC0822g.e(this.f2399a, a3.f2399a) || !AbstractC0822g.e(this.f2400b, a3.f2400b) || this.f2401c != a3.f2401c || !AbstractC0822g.e(null, null) || !AbstractC0822g.e(this.d, a3.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2399a, this.f2400b, Long.valueOf(this.f2401c), null, this.d});
    }

    public final String toString() {
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2399a, "description");
        X2.a(this.f2400b, "severity");
        X2.b("timestampNanos", this.f2401c);
        X2.a(null, "channelRef");
        X2.a(this.d, "subchannelRef");
        return X2.toString();
    }
}
