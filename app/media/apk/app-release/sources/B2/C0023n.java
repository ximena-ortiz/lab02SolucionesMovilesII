package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.InterfaceC0625d;
/* renamed from: B2.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0023n extends AbstractC0015g0 {

    /* renamed from: e  reason: collision with root package name */
    public final C0021l f156e;

    public C0023n(C0021l c0021l) {
        this.f156e = c0021l;
    }

    @Override // u2.l
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        j((Throwable) obj);
        return j2.i.f5311a;
    }

    @Override // B2.i0
    public final void j(Throwable th) {
        r0 i3 = i();
        C0021l c0021l = this.f156e;
        Throwable q3 = c0021l.q(i3);
        if (c0021l.w()) {
            InterfaceC0625d interfaceC0625d = c0021l.d;
            kotlin.jvm.internal.i.c(interfaceC0625d, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            G2.h hVar = (G2.h) interfaceC0625d;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = G2.h.f647j;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                E0.d dVar = G2.a.d;
                if (kotlin.jvm.internal.i.a(obj, dVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, q3)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != dVar) {
                            break;
                        }
                    }
                    return;
                } else if (!(obj instanceof Throwable)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    return;
                }
            }
        }
        c0021l.n(q3);
        if (!c0021l.w()) {
            c0021l.o();
        }
    }
}
