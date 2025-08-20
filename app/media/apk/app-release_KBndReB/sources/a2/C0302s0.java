package a2;

import Y1.AbstractC0203h;
import Y1.C0199d;
/* renamed from: a2.s0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0302s0 extends AbstractC0255c0 {

    /* renamed from: a  reason: collision with root package name */
    public final InterfaceC0241C f3266a;

    /* renamed from: b  reason: collision with root package name */
    public final L1.m f3267b;

    public C0302s0(InterfaceC0241C interfaceC0241C, L1.m mVar) {
        this.f3266a = interfaceC0241C;
        this.f3267b = mVar;
    }

    @Override // a2.InterfaceC0319y
    public final InterfaceC0310v d(Y1.d0 d0Var, Y1.b0 b0Var, C0199d c0199d, AbstractC0203h[] abstractC0203hArr) {
        return new C0299r0(this, this.f3266a.d(d0Var, b0Var, c0199d, abstractC0203hArr));
    }

    @Override // a2.AbstractC0255c0
    public final InterfaceC0241C g() {
        return this.f3266a;
    }
}
