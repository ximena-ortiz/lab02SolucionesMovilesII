package com.google.protobuf;
/* renamed from: com.google.protobuf.a0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0459a0 implements InterfaceC0473h0 {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0473h0[] f4483a;

    @Override // com.google.protobuf.InterfaceC0473h0
    public final boolean a(Class cls) {
        for (InterfaceC0473h0 interfaceC0473h0 : this.f4483a) {
            if (interfaceC0473h0.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.InterfaceC0473h0
    public final C0494s0 b(Class cls) {
        InterfaceC0473h0[] interfaceC0473h0Arr;
        for (InterfaceC0473h0 interfaceC0473h0 : this.f4483a) {
            if (interfaceC0473h0.a(cls)) {
                return interfaceC0473h0.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
