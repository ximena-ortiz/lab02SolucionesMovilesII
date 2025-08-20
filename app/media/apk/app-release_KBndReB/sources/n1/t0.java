package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class t0 extends com.google.protobuf.G {
    private static final t0 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER;
    private int op_;
    private int operandTypeCase_ = 0;
    private Object operandType_;

    static {
        t0 t0Var = new t0();
        DEFAULT_INSTANCE = t0Var;
        com.google.protobuf.G.t(t0.class, t0Var);
    }

    public static r0 A() {
        return (r0) DEFAULT_INSTANCE.i();
    }

    public static void v(t0 t0Var, s0 s0Var) {
        t0Var.getClass();
        t0Var.op_ = s0Var.a();
    }

    public static void w(t0 t0Var, C0668k0 c0668k0) {
        t0Var.getClass();
        t0Var.operandType_ = c0668k0;
        t0Var.operandTypeCase_ = 2;
    }

    public static t0 x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002<\u0000", new Object[]{"operandType_", "operandTypeCase_", "op_", C0668k0.class});
            case 3:
                return new t0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (t0.class) {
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

    public final C0668k0 y() {
        if (this.operandTypeCase_ == 2) {
            return (C0668k0) this.operandType_;
        }
        return C0668k0.w();
    }

    public final s0 z() {
        s0 s0Var;
        int i3 = this.op_;
        if (i3 != 0) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            s0Var = null;
                        } else {
                            s0Var = s0.IS_NOT_NULL;
                        }
                    } else {
                        s0Var = s0.IS_NOT_NAN;
                    }
                } else {
                    s0Var = s0.IS_NULL;
                }
            } else {
                s0Var = s0.IS_NAN;
            }
        } else {
            s0Var = s0.OPERATOR_UNSPECIFIED;
        }
        if (s0Var == null) {
            return s0.UNRECOGNIZED;
        }
        return s0Var;
    }
}
