package Y1;

import java.util.concurrent.ConcurrentHashMap;
/* renamed from: Y1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0206k {

    /* renamed from: b  reason: collision with root package name */
    public static final C0206k f2496b = new C0206k(new C0204i(2), C0204i.f2486b);

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f2497a = new ConcurrentHashMap();

    public C0206k(InterfaceC0205j... interfaceC0205jArr) {
        for (InterfaceC0205j interfaceC0205j : interfaceC0205jArr) {
            this.f2497a.put(interfaceC0205j.e(), interfaceC0205j);
        }
    }
}
