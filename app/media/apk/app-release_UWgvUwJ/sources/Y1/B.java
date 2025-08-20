package Y1;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;
/* loaded from: classes.dex */
public final class B {
    public static final Logger d = Logger.getLogger(B.class.getName());

    /* renamed from: e  reason: collision with root package name */
    public static final B f2402e = new B();

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentSkipListMap f2403a;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentHashMap f2404b;

    /* renamed from: c  reason: collision with root package name */
    public final ConcurrentHashMap f2405c;

    public B() {
        new ConcurrentSkipListMap();
        this.f2403a = new ConcurrentSkipListMap();
        this.f2404b = new ConcurrentHashMap();
        this.f2405c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
