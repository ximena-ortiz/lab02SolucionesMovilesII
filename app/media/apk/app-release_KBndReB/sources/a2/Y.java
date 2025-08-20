package a2;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.Collections;
/* loaded from: classes.dex */
public final class Y extends Y1.h0 {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f3039a;

    static {
        boolean z3 = false;
        try {
            Class.forName("android.app.Application", false, Y.class.getClassLoader());
            z3 = true;
        } catch (Exception unused) {
        }
        f3039a = z3;
    }

    @Override // Y1.h0
    public Collection a() {
        return Collections.singleton(InetSocketAddress.class);
    }

    @Override // Y1.h0
    public boolean b() {
        return true;
    }

    @Override // Y1.h0
    public int c() {
        return 5;
    }
}
