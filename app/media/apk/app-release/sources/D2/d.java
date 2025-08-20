package D2;

import B2.InterfaceC0020k;
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final j f409a = new j(-1, null, null, 0);

    /* renamed from: b  reason: collision with root package name */
    public static final int f410b = G2.a.k("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c  reason: collision with root package name */
    public static final int f411c = G2.a.k("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);
    public static final E0.d d = new E0.d("BUFFERED", 1);

    /* renamed from: e  reason: collision with root package name */
    public static final E0.d f412e = new E0.d("SHOULD_BUFFER", 1);

    /* renamed from: f  reason: collision with root package name */
    public static final E0.d f413f = new E0.d("S_RESUMING_BY_RCV", 1);

    /* renamed from: g  reason: collision with root package name */
    public static final E0.d f414g = new E0.d("RESUMING_BY_EB", 1);

    /* renamed from: h  reason: collision with root package name */
    public static final E0.d f415h = new E0.d("POISONED", 1);

    /* renamed from: i  reason: collision with root package name */
    public static final E0.d f416i = new E0.d("DONE_RCV", 1);

    /* renamed from: j  reason: collision with root package name */
    public static final E0.d f417j = new E0.d("INTERRUPTED_SEND", 1);

    /* renamed from: k  reason: collision with root package name */
    public static final E0.d f418k = new E0.d("INTERRUPTED_RCV", 1);

    /* renamed from: l  reason: collision with root package name */
    public static final E0.d f419l = new E0.d("CHANNEL_CLOSED", 1);

    /* renamed from: m  reason: collision with root package name */
    public static final E0.d f420m = new E0.d("SUSPEND", 1);

    /* renamed from: n  reason: collision with root package name */
    public static final E0.d f421n = new E0.d("SUSPEND_NO_WAITER", 1);

    /* renamed from: o  reason: collision with root package name */
    public static final E0.d f422o = new E0.d("FAILED", 1);

    /* renamed from: p  reason: collision with root package name */
    public static final E0.d f423p = new E0.d("NO_RECEIVE_RESULT", 1);

    /* renamed from: q  reason: collision with root package name */
    public static final E0.d f424q = new E0.d("CLOSE_HANDLER_CLOSED", 1);

    /* renamed from: r  reason: collision with root package name */
    public static final E0.d f425r = new E0.d("CLOSE_HANDLER_INVOKED", 1);

    /* renamed from: s  reason: collision with root package name */
    public static final E0.d f426s = new E0.d("NO_CLOSE_CAUSE", 1);

    public static final boolean a(InterfaceC0020k interfaceC0020k, Object obj, u2.l lVar) {
        E0.d b3 = interfaceC0020k.b(obj, lVar);
        if (b3 != null) {
            interfaceC0020k.e(b3);
            return true;
        }
        return false;
    }
}
