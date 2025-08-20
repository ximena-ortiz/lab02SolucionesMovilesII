package h2;

import Y1.C0214t;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.List;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final String[] f4848a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4849b;

    public j(C0214t c0214t) {
        AbstractC0832d.h(c0214t, "eag");
        List<SocketAddress> list = c0214t.f2568a;
        this.f4848a = new String[list.size()];
        int i3 = 0;
        for (SocketAddress socketAddress : list) {
            this.f4848a[i3] = socketAddress.toString();
            i3++;
        }
        Arrays.sort(this.f4848a);
        this.f4849b = Arrays.hashCode(this.f4848a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (jVar.f4849b == this.f4849b) {
            String[] strArr = jVar.f4848a;
            int length = strArr.length;
            String[] strArr2 = this.f4848a;
            if (length == strArr2.length) {
                return Arrays.equals(strArr, strArr2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4849b;
    }

    public final String toString() {
        return Arrays.toString(this.f4848a);
    }
}
