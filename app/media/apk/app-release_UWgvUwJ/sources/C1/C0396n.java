package c1;

import Y1.C0204i;
import Y1.W;
import Y1.Y;
import Y1.b0;
import d1.C0514f;
import e1.C0549c;
import e1.C0554h;
import e1.InterfaceC0552f;
import java.util.BitSet;
import y.V;
/* renamed from: c1.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0396n {

    /* renamed from: g  reason: collision with root package name */
    public static final W f3743g;

    /* renamed from: h  reason: collision with root package name */
    public static final W f3744h;

    /* renamed from: i  reason: collision with root package name */
    public static final W f3745i;

    /* renamed from: j  reason: collision with root package name */
    public static volatile String f3746j;

    /* renamed from: a  reason: collision with root package name */
    public final C0514f f3747a;

    /* renamed from: b  reason: collision with root package name */
    public final U0.d f3748b;

    /* renamed from: c  reason: collision with root package name */
    public final U0.a f3749c;
    public final D1.d d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3750e;

    /* renamed from: f  reason: collision with root package name */
    public final C0391i f3751f;

    static {
        C0204i c0204i = b0.d;
        BitSet bitSet = Y.d;
        f3743g = new W("x-goog-api-client", c0204i);
        f3744h = new W("google-cloud-resource-prefix", c0204i);
        f3745i = new W("x-goog-request-params", c0204i);
        f3746j = "gl-java/";
    }

    public C0396n(C0514f c0514f, U0.d dVar, U0.a aVar, Z0.f fVar, C0391i c0391i, D1.d dVar2) {
        this.f3747a = c0514f;
        this.f3751f = c0391i;
        this.f3748b = dVar;
        this.f3749c = aVar;
        this.d = dVar2;
        this.f3750e = "projects/" + fVar.f2643a + "/databases/" + fVar.f2644b;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Y1.b0, java.lang.Object] */
    public final b0 a() {
        int i3;
        ?? obj = new Object();
        W w3 = f3743g;
        String str = f3746j;
        obj.f(w3, str + " fire/25.1.3 grpc/");
        obj.f(f3744h, this.f3750e);
        obj.f(f3745i, this.f3750e);
        C0391i c0391i = this.f3751f;
        if (c0391i != null && c0391i.f3728a.get() != null && c0391i.f3729b.get() != null) {
            C0549c c0549c = (C0549c) ((InterfaceC0552f) c0391i.f3728a.get());
            synchronized (c0549c) {
                long currentTimeMillis = System.currentTimeMillis();
                C0554h c0554h = (C0554h) c0549c.f4777a.get();
                if (c0554h.i(currentTimeMillis)) {
                    c0554h.g();
                    i3 = 3;
                } else {
                    i3 = 1;
                }
            }
            int g3 = V.g(i3);
            if (g3 != 0) {
                obj.f(C0391i.d, Integer.toString(g3));
            }
            obj.f(C0391i.f3726e, ((j1.b) c0391i.f3729b.get()).a());
            J0.l lVar = c0391i.f3730c;
            if (lVar != null) {
                String str2 = lVar.f773b;
                if (str2.length() != 0) {
                    obj.f(C0391i.f3727f, str2);
                }
            }
        }
        return obj;
    }
}
