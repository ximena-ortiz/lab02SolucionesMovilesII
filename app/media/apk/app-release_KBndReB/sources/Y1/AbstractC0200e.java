package Y1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ScheduledExecutorService;
/* renamed from: Y1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0200e {

    /* renamed from: a  reason: collision with root package name */
    public static final C0196a f2471a = new C0196a("io.grpc.Grpc.TRANSPORT_ATTR_REMOTE_ADDR");

    /* renamed from: b  reason: collision with root package name */
    public static final C0196a f2472b = new C0196a("io.grpc.Grpc.TRANSPORT_ATTR_LOCAL_ADDR");

    /* renamed from: c  reason: collision with root package name */
    public static final C0196a f2473c = new C0196a("io.grpc.Grpc.TRANSPORT_ATTR_SSL_SESSION");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.ArrayList] */
    public static List k(Class cls, List list, ClassLoader classLoader, k0 k0Var) {
        ?? r6;
        try {
            Class.forName("android.app.Application", false, classLoader);
            r6 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Class cls2 = (Class) it.next();
                Object obj = null;
                try {
                    obj = cls2.asSubclass(cls).getConstructor(null).newInstance(null);
                } catch (ClassCastException unused) {
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(String.format("Provider %s could not be instantiated %s", cls2.getName(), th), th);
                }
                if (obj != null) {
                    r6.add(obj);
                }
            }
        } catch (Exception unused2) {
            ServiceLoader load = ServiceLoader.load(cls, classLoader);
            if (!load.iterator().hasNext()) {
                r6 = ServiceLoader.load(cls);
            } else {
                r6 = load;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : r6) {
            if (k0Var.f(obj2)) {
                arrayList.add(obj2);
            }
        }
        Collections.sort(arrayList, Collections.reverseOrder(new W0.B(k0Var)));
        return Collections.unmodifiableList(arrayList);
    }

    public abstract AbstractC0218x g(I i3);

    public abstract AbstractC0200e h();

    public abstract ScheduledExecutorService i();

    public abstract s0 j();

    public abstract void l(int i3, String str);

    public abstract void m(int i3, String str, Object... objArr);

    public abstract AbstractC0201f n(d0 d0Var, C0199d c0199d);

    public abstract void o(m0 m0Var);

    public abstract void p(g0 g0Var);

    public abstract void q();

    public abstract void r(EnumC0207l enumC0207l, L l3);
}
