package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class L extends com.google.protobuf.G {
    private static final L DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 2;
    private int conditionTypeCase_ = 0;
    private Object conditionType_;

    static {
        L l3 = new L();
        DEFAULT_INSTANCE = l3;
        com.google.protobuf.G.t(L.class, l3);
    }

    public static K B() {
        return (K) DEFAULT_INSTANCE.i();
    }

    public static void v(L l3, boolean z3) {
        l3.conditionTypeCase_ = 1;
        l3.conditionType_ = Boolean.valueOf(z3);
    }

    public static void w(L l3, com.google.protobuf.F0 f02) {
        l3.getClass();
        l3.conditionType_ = f02;
        l3.conditionTypeCase_ = 2;
    }

    public static L y() {
        return DEFAULT_INSTANCE;
    }

    public final com.google.protobuf.F0 A() {
        if (this.conditionTypeCase_ == 2) {
            return (com.google.protobuf.F0) this.conditionType_;
        }
        return com.google.protobuf.F0.x();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001:\u0000\u0002<\u0000", new Object[]{"conditionType_", "conditionTypeCase_", com.google.protobuf.F0.class});
            case 3:
                return new L();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (L.class) {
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

    public final int x() {
        int i3 = this.conditionTypeCase_;
        if (i3 != 0) {
            if (i3 == 1) {
                return 1;
            }
            if (i3 == 2) {
                return 2;
            }
            return 0;
        }
        return 3;
    }

    public final boolean z() {
        if (this.conditionTypeCase_ == 1) {
            return ((Boolean) this.conditionType_).booleanValue();
        }
        return false;
    }
}
