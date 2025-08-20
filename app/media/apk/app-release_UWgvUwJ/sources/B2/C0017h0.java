package B2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
/* renamed from: B2.h0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0017h0 extends r0 {

    /* renamed from: c  reason: collision with root package name */
    public final boolean f137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0017h0(InterfaceC0011e0 interfaceC0011e0) {
        super(true);
        C0025p c0025p;
        C0025p c0025p2;
        boolean z3 = true;
        z(interfaceC0011e0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r0.f166b;
        InterfaceC0024o interfaceC0024o = (InterfaceC0024o) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0024o instanceof C0025p) {
            c0025p = (C0025p) interfaceC0024o;
        } else {
            c0025p = null;
        }
        if (c0025p != null) {
            r0 i3 = c0025p.i();
            while (!i3.t()) {
                InterfaceC0024o interfaceC0024o2 = (InterfaceC0024o) atomicReferenceFieldUpdater.get(i3);
                if (interfaceC0024o2 instanceof C0025p) {
                    c0025p2 = (C0025p) interfaceC0024o2;
                } else {
                    c0025p2 = null;
                }
                if (c0025p2 != null) {
                    i3 = c0025p2.i();
                }
            }
            this.f137c = z3;
        }
        z3 = false;
        this.f137c = z3;
    }

    @Override // B2.r0
    public final boolean t() {
        return this.f137c;
    }

    @Override // B2.r0
    public final boolean u() {
        return true;
    }
}
