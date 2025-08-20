package a2;

import Y1.C0214t;
import java.net.SocketAddress;
import java.util.List;
/* renamed from: a2.t0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0305t0 {

    /* renamed from: a  reason: collision with root package name */
    public Object f3273a = new C0305t0[256];

    /* renamed from: b  reason: collision with root package name */
    public int f3274b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f3275c = 0;

    public SocketAddress a() {
        if (c()) {
            return (SocketAddress) ((C0214t) ((List) this.f3273a).get(this.f3274b)).f2568a.get(this.f3275c);
        }
        throw new IllegalStateException("Index is past the end of the address group list");
    }

    public boolean b() {
        if (!c()) {
            return false;
        }
        int i3 = this.f3275c + 1;
        this.f3275c = i3;
        if (i3 < ((C0214t) ((List) this.f3273a).get(this.f3274b)).f2568a.size()) {
            return true;
        }
        int i4 = this.f3274b + 1;
        this.f3274b = i4;
        this.f3275c = 0;
        if (i4 >= ((List) this.f3273a).size()) {
            return false;
        }
        return true;
    }

    public boolean c() {
        if (this.f3274b < ((List) this.f3273a).size()) {
            return true;
        }
        return false;
    }

    public void d() {
        this.f3274b = 0;
        this.f3275c = 0;
    }

    public boolean e(SocketAddress socketAddress) {
        for (int i3 = 0; i3 < ((List) this.f3273a).size(); i3++) {
            int indexOf = ((C0214t) ((List) this.f3273a).get(i3)).f2568a.indexOf(socketAddress);
            if (indexOf != -1) {
                this.f3274b = i3;
                this.f3275c = indexOf;
                return true;
            }
        }
        return false;
    }
}
