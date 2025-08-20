package K2;

import B2.C0021l;
import B2.H0;
import B2.InterfaceC0020k;
import G2.u;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l2.InterfaceC0630i;
import u2.l;
/* loaded from: classes.dex */
public final class c implements InterfaceC0020k, H0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0021l f807a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f808b;

    public c(d dVar, C0021l c0021l) {
        this.f808b = dVar;
        this.f807a = c0021l;
    }

    @Override // B2.InterfaceC0020k
    public final void a(Object obj, l lVar) {
        j2.i iVar = j2.i.f5311a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f809g;
        d dVar = this.f808b;
        atomicReferenceFieldUpdater.set(dVar, null);
        this.f807a.a(iVar, new b(0, dVar, this));
    }

    @Override // B2.InterfaceC0020k
    public final E0.d b(Object obj, l lVar) {
        d dVar = this.f808b;
        b bVar = new b(1, dVar, this);
        E0.d D3 = this.f807a.D((j2.i) obj, bVar);
        if (D3 != null) {
            d.f809g.set(dVar, null);
        }
        return D3;
    }

    @Override // B2.H0
    public final void c(u uVar, int i3) {
        this.f807a.c(uVar, i3);
    }

    @Override // B2.InterfaceC0020k
    public final void e(Object obj) {
        this.f807a.e(obj);
    }

    @Override // l2.InterfaceC0625d
    public final InterfaceC0630i getContext() {
        return this.f807a.f148e;
    }

    @Override // l2.InterfaceC0625d
    public final void resumeWith(Object obj) {
        this.f807a.resumeWith(obj);
    }
}
