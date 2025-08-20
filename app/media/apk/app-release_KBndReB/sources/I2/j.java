package I2;

import C1.D;
import G2.w;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f732a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f733b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f734c;
    public static final int d;

    /* renamed from: e  reason: collision with root package name */
    public static final long f735e;

    /* renamed from: f  reason: collision with root package name */
    public static final f f736f;

    /* renamed from: g  reason: collision with root package name */
    public static final D f737g;

    /* renamed from: h  reason: collision with root package name */
    public static final D f738h;

    static {
        String str;
        int i3 = w.f674a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f732a = str;
        f733b = G2.a.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i4 = w.f674a;
        if (i4 < 2) {
            i4 = 2;
        }
        f734c = G2.a.k("kotlinx.coroutines.scheduler.core.pool.size", i4, 1, 0, 8);
        d = G2.a.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f735e = TimeUnit.SECONDS.toNanos(G2.a.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f736f = f.f727a;
        f737g = new D(0);
        f738h = new D(1);
    }
}
