package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.i0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0664i0 extends com.google.protobuf.G {
    private static final C0664i0 DEFAULT_INSTANCE;
    public static final int FIELD_FIELD_NUMBER = 1;
    public static final int OP_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C0668k0 field_;
    private int op_;
    private H0 value_;

    /* JADX WARN: Type inference failed for: r0v0, types: [n1.i0, com.google.protobuf.G] */
    static {
        ?? g3 = new com.google.protobuf.G();
        DEFAULT_INSTANCE = g3;
        com.google.protobuf.G.t(C0664i0.class, g3);
    }

    public static C0660g0 C() {
        return (C0660g0) DEFAULT_INSTANCE.i();
    }

    public static void v(C0664i0 c0664i0, C0668k0 c0668k0) {
        c0664i0.getClass();
        c0664i0.field_ = c0668k0;
        c0664i0.bitField0_ |= 1;
    }

    public static void w(C0664i0 c0664i0, EnumC0662h0 enumC0662h0) {
        c0664i0.getClass();
        c0664i0.op_ = enumC0662h0.a();
    }

    public static void x(C0664i0 c0664i0, H0 h02) {
        c0664i0.getClass();
        h02.getClass();
        c0664i0.value_ = h02;
        c0664i0.bitField0_ |= 2;
    }

    public static C0664i0 y() {
        return DEFAULT_INSTANCE;
    }

    public final EnumC0662h0 A() {
        EnumC0662h0 enumC0662h0;
        switch (this.op_) {
            case 0:
                enumC0662h0 = EnumC0662h0.OPERATOR_UNSPECIFIED;
                break;
            case 1:
                enumC0662h0 = EnumC0662h0.LESS_THAN;
                break;
            case 2:
                enumC0662h0 = EnumC0662h0.LESS_THAN_OR_EQUAL;
                break;
            case 3:
                enumC0662h0 = EnumC0662h0.GREATER_THAN;
                break;
            case 4:
                enumC0662h0 = EnumC0662h0.GREATER_THAN_OR_EQUAL;
                break;
            case 5:
                enumC0662h0 = EnumC0662h0.EQUAL;
                break;
            case 6:
                enumC0662h0 = EnumC0662h0.NOT_EQUAL;
                break;
            case 7:
                enumC0662h0 = EnumC0662h0.ARRAY_CONTAINS;
                break;
            case 8:
                enumC0662h0 = EnumC0662h0.IN;
                break;
            case H0.ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                enumC0662h0 = EnumC0662h0.ARRAY_CONTAINS_ANY;
                break;
            case H0.TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                enumC0662h0 = EnumC0662h0.NOT_IN;
                break;
            default:
                enumC0662h0 = null;
                break;
        }
        if (enumC0662h0 == null) {
            return EnumC0662h0.UNRECOGNIZED;
        }
        return enumC0662h0;
    }

    public final H0 B() {
        H0 h02 = this.value_;
        if (h02 == null) {
            return H0.J();
        }
        return h02;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001", new Object[]{"bitField0_", "field_", "op_", "value_"});
            case 3:
                return new com.google.protobuf.G();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0664i0.class) {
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

    public final C0668k0 z() {
        C0668k0 c0668k0 = this.field_;
        if (c0668k0 == null) {
            return C0668k0.w();
        }
        return c0668k0;
    }
}
