package N;

import android.content.Context;
import java.math.BigInteger;
import java.util.concurrent.locks.ReentrantLock;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ g f1083a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final j2.g f1084b;

    /* renamed from: c  reason: collision with root package name */
    public static final a f1085c;

    /* JADX WARN: Type inference failed for: r0v0, types: [N.g, java.lang.Object] */
    static {
        kotlin.jvm.internal.o.a(h.class).b();
        f1084b = AbstractC0822g.o(f.f1082a);
        f1085c = a.f1065a;
    }

    public static b a(Context context) {
        kotlin.jvm.internal.i.e(context, "context");
        O.a aVar = (O.a) f1084b.a();
        if (aVar == null) {
            Q.l lVar = Q.l.f1302c;
            if (Q.l.f1302c == null) {
                ReentrantLock reentrantLock = Q.l.d;
                reentrantLock.lock();
                try {
                    if (Q.l.f1302c == null) {
                        Q.j jVar = null;
                        try {
                            K.j c3 = Q.h.c();
                            if (c3 != null) {
                                K.j other = K.j.f799f;
                                kotlin.jvm.internal.i.e(other, "other");
                                Object a3 = c3.f803e.a();
                                kotlin.jvm.internal.i.d(a3, "<get-bigInteger>(...)");
                                Object a4 = other.f803e.a();
                                kotlin.jvm.internal.i.d(a4, "<get-bigInteger>(...)");
                                if (((BigInteger) a3).compareTo((BigInteger) a4) >= 0) {
                                    Q.j jVar2 = new Q.j(context);
                                    if (jVar2.i()) {
                                        jVar = jVar2;
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        Q.l.f1302c = new Q.l(jVar);
                    }
                } finally {
                    reentrantLock.unlock();
                }
            }
            aVar = Q.l.f1302c;
            kotlin.jvm.internal.i.b(aVar);
        }
        int i3 = o.f1097b;
        b bVar = new b(aVar);
        f1085c.getClass();
        return bVar;
    }
}
