package a2;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class X0 extends AbstractC0258d0 {

    /* renamed from: f  reason: collision with root package name */
    public static final ReferenceQueue f3035f = new ReferenceQueue();

    /* renamed from: g  reason: collision with root package name */
    public static final ConcurrentHashMap f3036g = new ConcurrentHashMap();

    /* renamed from: h  reason: collision with root package name */
    public static final Logger f3037h = Logger.getLogger(X0.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public final W0 f3038e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(U0 u02) {
        super(u02);
        ReferenceQueue referenceQueue = f3035f;
        ConcurrentHashMap concurrentHashMap = f3036g;
        this.f3038e = new W0(this, u02, referenceQueue, concurrentHashMap);
    }

    @Override // Y1.Q
    public final Y1.Q w() {
        W0 w02 = this.f3038e;
        if (!w02.f3011e.getAndSet(true)) {
            w02.clear();
        }
        U0 u02 = this.d;
        u02.F();
        return u02;
    }

    @Override // Y1.Q
    public final Y1.Q x() {
        W0 w02 = this.f3038e;
        if (!w02.f3011e.getAndSet(true)) {
            w02.clear();
        }
        U0 u02 = this.d;
        u02.x();
        return u02;
    }
}
