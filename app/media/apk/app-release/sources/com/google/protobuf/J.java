package com.google.protobuf;
/* loaded from: classes.dex */
public final class J extends G {
    private static final J DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long value_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.J, com.google.protobuf.G] */
    static {
        ?? g3 = new G();
        DEFAULT_INSTANCE = g3;
        G.t(J.class, g3);
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0002", new Object[]{"value_"});
            case 3:
                return new G();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (J.class) {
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
}
