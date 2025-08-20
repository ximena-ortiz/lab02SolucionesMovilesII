package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.k0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0668k0 extends com.google.protobuf.G {
    private static final C0668k0 DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER;
    private String fieldPath_ = "";

    static {
        C0668k0 c0668k0 = new C0668k0();
        DEFAULT_INSTANCE = c0668k0;
        com.google.protobuf.G.t(C0668k0.class, c0668k0);
    }

    public static void v(C0668k0 c0668k0, String str) {
        c0668k0.getClass();
        str.getClass();
        c0668k0.fieldPath_ = str;
    }

    public static C0668k0 w() {
        return DEFAULT_INSTANCE;
    }

    public static C0666j0 y() {
        return (C0666j0) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002Ȉ", new Object[]{"fieldPath_"});
            case 3:
                return new C0668k0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0668k0.class) {
                        try {
                            interfaceC0487o0 = PARSER;
                            if (interfaceC0487o0 == null) {
                                interfaceC0487o0 = new com.google.protobuf.F(DEFAULT_INSTANCE);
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

    public final String x() {
        return this.fieldPath_;
    }
}
