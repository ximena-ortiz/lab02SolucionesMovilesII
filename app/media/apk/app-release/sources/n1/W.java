package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class W extends com.google.protobuf.G {
    public static final int ALIAS_FIELD_NUMBER = 7;
    public static final int AVG_FIELD_NUMBER = 3;
    public static final int COUNT_FIELD_NUMBER = 1;
    private static final W DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int SUM_FIELD_NUMBER = 2;
    private Object operator_;
    private int operatorCase_ = 0;
    private String alias_ = "";

    static {
        W w3 = new W();
        DEFAULT_INSTANCE = w3;
        com.google.protobuf.G.t(W.class, w3);
    }

    public static void v(W w3, T t2) {
        w3.getClass();
        t2.getClass();
        w3.operator_ = t2;
        w3.operatorCase_ = 1;
    }

    public static void w(W w3, V v3) {
        w3.getClass();
        w3.operator_ = v3;
        w3.operatorCase_ = 2;
    }

    public static void x(W w3, Q q3) {
        w3.getClass();
        w3.operator_ = q3;
        w3.operatorCase_ = 3;
    }

    public static void y(W w3, String str) {
        w3.getClass();
        str.getClass();
        w3.alias_ = str;
    }

    public static S z() {
        return (S) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0007\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0007Ȉ", new Object[]{"operator_", "operatorCase_", T.class, V.class, Q.class, "alias_"});
            case 3:
                return new W();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (W.class) {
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
}
