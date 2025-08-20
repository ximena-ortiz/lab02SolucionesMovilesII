package j;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n0.AbstractC0644a;
/* loaded from: classes.dex */
public final class e extends AbstractC0644a {

    /* renamed from: c  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5256c;
    public final AtomicReferenceFieldUpdater d;

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5257e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5258f;

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5259g;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f5256c = atomicReferenceFieldUpdater;
        this.d = atomicReferenceFieldUpdater2;
        this.f5257e = atomicReferenceFieldUpdater3;
        this.f5258f = atomicReferenceFieldUpdater4;
        this.f5259g = atomicReferenceFieldUpdater5;
    }

    @Override // n0.AbstractC0644a
    public final void F(g gVar, g gVar2) {
        this.d.lazySet(gVar, gVar2);
    }

    @Override // n0.AbstractC0644a
    public final void G(g gVar, Thread thread) {
        this.f5256c.lazySet(gVar, thread);
    }

    @Override // n0.AbstractC0644a
    public final boolean f(h hVar, d dVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        d dVar2 = d.f5254b;
        do {
            atomicReferenceFieldUpdater = this.f5258f;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    @Override // n0.AbstractC0644a
    public final boolean g(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5259g;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    @Override // n0.AbstractC0644a
    public final boolean h(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5257e;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }
}
