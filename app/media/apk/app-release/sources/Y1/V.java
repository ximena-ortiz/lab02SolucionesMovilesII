package Y1;

import b2.C0352h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import x0.AbstractC0832d;
/* loaded from: classes.dex */
public final class V {

    /* renamed from: c  reason: collision with root package name */
    public static final Logger f2432c = Logger.getLogger(V.class.getName());
    public static V d;

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashSet f2433a = new LinkedHashSet();

    /* renamed from: b  reason: collision with root package name */
    public List f2434b = Collections.emptyList();

    public static List b() {
        Logger logger = f2432c;
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(C0352h.class);
        } catch (ClassNotFoundException e3) {
            logger.log(Level.FINE, "Unable to find OkHttpChannelProvider", (Throwable) e3);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.NettyChannelProvider"));
        } catch (ClassNotFoundException e4) {
            logger.log(Level.FINE, "Unable to find NettyChannelProvider", (Throwable) e4);
        }
        try {
            arrayList.add(Class.forName("io.grpc.netty.UdsNettyChannelProvider"));
        } catch (ClassNotFoundException e5) {
            logger.log(Level.FINE, "Unable to find UdsNettyChannelProvider", (Throwable) e5);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final synchronized void a(T t2) {
        AbstractC0832d.d("isAvailable() returned false", t2.b());
        this.f2433a.add(t2);
    }

    public final T c() {
        List list;
        synchronized (this) {
            list = this.f2434b;
        }
        if (list.isEmpty()) {
            return null;
        }
        return (T) list.get(0);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Comparator] */
    public final synchronized void d() {
        ArrayList arrayList = new ArrayList(this.f2433a);
        Collections.sort(arrayList, Collections.reverseOrder(new Object()));
        this.f2434b = Collections.unmodifiableList(arrayList);
    }
}
