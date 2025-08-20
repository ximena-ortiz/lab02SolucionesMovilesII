package com.google.protobuf;
/* loaded from: classes.dex */
public final class D implements InterfaceC0473h0 {

    /* renamed from: b  reason: collision with root package name */
    public static final D f4416b = new D(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4417a;

    public /* synthetic */ D(int i3) {
        this.f4417a = i3;
    }

    @Override // com.google.protobuf.InterfaceC0473h0
    public final boolean a(Class cls) {
        switch (this.f4417a) {
            case 0:
                return G.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // com.google.protobuf.InterfaceC0473h0
    public final C0494s0 b(Class cls) {
        switch (this.f4417a) {
            case 0:
                if (G.class.isAssignableFrom(cls)) {
                    try {
                        return (C0494s0) G.k(cls.asSubclass(G.class)).j(3);
                    } catch (Exception e3) {
                        throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e3);
                    }
                }
                throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
