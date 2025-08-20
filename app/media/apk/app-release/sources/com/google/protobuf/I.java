package com.google.protobuf;
/* loaded from: classes.dex */
public final class I extends G {
    private static final I DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private int value_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.I, com.google.protobuf.G] */
    static {
        ?? g3 = new G();
        DEFAULT_INSTANCE = g3;
        G.t(I.class, g3);
    }

    public static void v(I i3, int i4) {
        i3.value_ = i4;
    }

    public static I w() {
        return DEFAULT_INSTANCE;
    }

    public static H y() {
        return (H) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0004", new Object[]{"value_"});
            case 3:
                return new G();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (I.class) {
                        try {
                            interfaceC0487o0 = PARSER;
                            if (interfaceC0487o0 == null) {
                                interfaceC0487o0 = new F(DEFAULT_INSTANCE);
                                PARSER = interfaceC0487o0;
                            }
                        } finally {
                        }
                    }
                }
                return interfaceC0487o0;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final int x() {
        return this.value_;
    }
}
