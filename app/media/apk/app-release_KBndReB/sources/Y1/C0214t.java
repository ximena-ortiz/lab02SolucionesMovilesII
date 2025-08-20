package Y1;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import x0.AbstractC0832d;
/* renamed from: Y1.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0214t {
    public static final C0196a d = new C0196a("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE");

    /* renamed from: a  reason: collision with root package name */
    public final List f2568a;

    /* renamed from: b  reason: collision with root package name */
    public final C0197b f2569b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2570c;

    public C0214t(SocketAddress socketAddress) {
        C0197b c0197b = C0197b.f2441b;
        List singletonList = Collections.singletonList(socketAddress);
        AbstractC0832d.d("addrs is empty", !singletonList.isEmpty());
        List unmodifiableList = Collections.unmodifiableList(new ArrayList(singletonList));
        this.f2568a = unmodifiableList;
        AbstractC0832d.h(c0197b, "attrs");
        this.f2569b = c0197b;
        this.f2570c = unmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0214t)) {
            return false;
        }
        C0214t c0214t = (C0214t) obj;
        List list = this.f2568a;
        if (list.size() != c0214t.f2568a.size()) {
            return false;
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (!((SocketAddress) list.get(i3)).equals(c0214t.f2568a.get(i3))) {
                return false;
            }
        }
        if (this.f2569b.equals(c0214t.f2569b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2570c;
    }

    public final String toString() {
        return "[" + this.f2568a + "/" + this.f2569b + "]";
    }
}
