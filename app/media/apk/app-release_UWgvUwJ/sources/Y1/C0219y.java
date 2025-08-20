package Y1;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import p0.AbstractC0708h;
import w0.AbstractC0822g;
import x0.AbstractC0832d;
/* renamed from: Y1.y  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0219y extends SocketAddress {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f2576e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final InetSocketAddress f2577a;

    /* renamed from: b  reason: collision with root package name */
    public final InetSocketAddress f2578b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2579c;
    public final String d;

    public C0219y(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) {
        AbstractC0832d.h(inetSocketAddress, "proxyAddress");
        AbstractC0832d.h(inetSocketAddress2, "targetAddress");
        AbstractC0832d.k(inetSocketAddress, "The proxy address %s is not resolved", !inetSocketAddress.isUnresolved());
        this.f2577a = inetSocketAddress;
        this.f2578b = inetSocketAddress2;
        this.f2579c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0219y)) {
            return false;
        }
        C0219y c0219y = (C0219y) obj;
        if (!AbstractC0822g.e(this.f2577a, c0219y.f2577a) || !AbstractC0822g.e(this.f2578b, c0219y.f2578b) || !AbstractC0822g.e(this.f2579c, c0219y.f2579c) || !AbstractC0822g.e(this.d, c0219y.d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2577a, this.f2578b, this.f2579c, this.d});
    }

    public final String toString() {
        boolean z3;
        E0.f X2 = AbstractC0708h.X(this);
        X2.a(this.f2577a, "proxyAddr");
        X2.a(this.f2578b, "targetAddr");
        X2.a(this.f2579c, "username");
        if (this.d != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        X2.c("hasPassword", z3);
        return X2.toString();
    }
}
