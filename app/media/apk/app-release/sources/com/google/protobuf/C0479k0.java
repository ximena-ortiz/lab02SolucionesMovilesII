package com.google.protobuf;
/* renamed from: com.google.protobuf.k0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0479k0 implements InterfaceC0500v0 {

    /* renamed from: a  reason: collision with root package name */
    public final AbstractC0458a f4522a;

    /* renamed from: b  reason: collision with root package name */
    public final I0 f4523b;

    /* renamed from: c  reason: collision with root package name */
    public final C0505y f4524c;

    public C0479k0(I0 i02, C0505y c0505y, AbstractC0458a abstractC0458a) {
        this.f4523b = i02;
        c0505y.getClass();
        this.f4524c = c0505y;
        this.f4522a = abstractC0458a;
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final int a(G g3) {
        this.f4523b.getClass();
        H0 h02 = g3.unknownFields;
        int i3 = h02.d;
        if (i3 == -1) {
            int i4 = 0;
            for (int i5 = 0; i5 < h02.f4423a; i5++) {
                i4 += AbstractC0497u.Y(3, (AbstractC0482m) h02.f4425c[i5]) + AbstractC0497u.q0(2, h02.f4424b[i5] >>> 3) + (AbstractC0497u.p0(1) * 2);
            }
            h02.d = i4;
            return i4;
        }
        return i3;
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final boolean b(Object obj) {
        this.f4524c.getClass();
        W0.z.k(obj);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final boolean c(G g3, Object obj) {
        this.f4523b.getClass();
        if (!g3.unknownFields.equals(((G) obj).unknownFields)) {
            return false;
        }
        return true;
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void d(Object obj, C0461b0 c0461b0) {
        this.f4524c.getClass();
        W0.z.k(obj);
        throw null;
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void e(Object obj, Object obj2) {
        AbstractC0502w0.A(this.f4523b, obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void f(Object obj, byte[] bArr, int i3, int i4, C0468f c0468f) {
        G g3 = (G) obj;
        if (g3.unknownFields == H0.f4422f) {
            g3.unknownFields = H0.c();
        }
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void g(Object obj, C0490q c0490q, C0503x c0503x) {
        this.f4523b.getClass();
        I0.a(obj);
        this.f4524c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final G h() {
        AbstractC0458a abstractC0458a = this.f4522a;
        if (abstractC0458a instanceof G) {
            return ((G) abstractC0458a).q();
        }
        return ((E) ((G) abstractC0458a).j(5)).c();
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final int i(G g3) {
        this.f4523b.getClass();
        return g3.unknownFields.hashCode();
    }

    @Override // com.google.protobuf.InterfaceC0500v0
    public final void j(Object obj) {
        this.f4523b.getClass();
        I0.b(obj);
        this.f4524c.getClass();
        W0.z.k(obj);
        throw null;
    }
}
