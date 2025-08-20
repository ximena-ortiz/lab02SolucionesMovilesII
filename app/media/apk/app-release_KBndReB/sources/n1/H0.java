package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.EnumC0485n0;
import com.google.protobuf.InterfaceC0487o0;
import z1.C0901b;
/* loaded from: classes.dex */
public final class H0 extends com.google.protobuf.G {
    public static final int ARRAY_VALUE_FIELD_NUMBER = 9;
    public static final int BOOLEAN_VALUE_FIELD_NUMBER = 1;
    public static final int BYTES_VALUE_FIELD_NUMBER = 18;
    private static final H0 DEFAULT_INSTANCE;
    public static final int DOUBLE_VALUE_FIELD_NUMBER = 3;
    public static final int GEO_POINT_VALUE_FIELD_NUMBER = 8;
    public static final int INTEGER_VALUE_FIELD_NUMBER = 2;
    public static final int MAP_VALUE_FIELD_NUMBER = 6;
    public static final int NULL_VALUE_FIELD_NUMBER = 11;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int REFERENCE_VALUE_FIELD_NUMBER = 5;
    public static final int STRING_VALUE_FIELD_NUMBER = 17;
    public static final int TIMESTAMP_VALUE_FIELD_NUMBER = 10;
    private int valueTypeCase_ = 0;
    private Object valueType_;

    static {
        H0 h02 = new H0();
        DEFAULT_INSTANCE = h02;
        com.google.protobuf.G.t(H0.class, h02);
    }

    public static void A(C0653d c0653d, H0 h02) {
        h02.getClass();
        c0653d.getClass();
        h02.valueType_ = c0653d;
        h02.valueTypeCase_ = 9;
    }

    public static void B(H0 h02, J j3) {
        h02.getClass();
        j3.getClass();
        h02.valueType_ = j3;
        h02.valueTypeCase_ = 6;
    }

    public static void C(H0 h02) {
        EnumC0485n0 enumC0485n0 = EnumC0485n0.NULL_VALUE;
        h02.getClass();
        h02.valueType_ = Integer.valueOf(enumC0485n0.a());
        h02.valueTypeCase_ = 11;
    }

    public static void D(H0 h02, boolean z3) {
        h02.valueTypeCase_ = 1;
        h02.valueType_ = Boolean.valueOf(z3);
    }

    public static void E(H0 h02, long j3) {
        h02.valueTypeCase_ = 2;
        h02.valueType_ = Long.valueOf(j3);
    }

    public static void F(H0 h02, double d) {
        h02.valueTypeCase_ = 3;
        h02.valueType_ = Double.valueOf(d);
    }

    public static H0 J() {
        return DEFAULT_INSTANCE;
    }

    public static G0 S() {
        return (G0) DEFAULT_INSTANCE.i();
    }

    public static void v(H0 h02, com.google.protobuf.F0 f02) {
        h02.getClass();
        h02.valueType_ = f02;
        h02.valueTypeCase_ = 10;
    }

    public static void w(String str, H0 h02) {
        h02.getClass();
        str.getClass();
        h02.valueTypeCase_ = 17;
        h02.valueType_ = str;
    }

    public static void x(H0 h02, AbstractC0482m abstractC0482m) {
        h02.getClass();
        abstractC0482m.getClass();
        h02.valueTypeCase_ = 18;
        h02.valueType_ = abstractC0482m;
    }

    public static void y(String str, H0 h02) {
        h02.getClass();
        str.getClass();
        h02.valueTypeCase_ = 5;
        h02.valueType_ = str;
    }

    public static void z(H0 h02, C0901b c0901b) {
        h02.getClass();
        h02.valueType_ = c0901b;
        h02.valueTypeCase_ = 8;
    }

    public final C0653d G() {
        if (this.valueTypeCase_ == 9) {
            return (C0653d) this.valueType_;
        }
        return C0653d.y();
    }

    public final boolean H() {
        if (this.valueTypeCase_ == 1) {
            return ((Boolean) this.valueType_).booleanValue();
        }
        return false;
    }

    public final AbstractC0482m I() {
        if (this.valueTypeCase_ == 18) {
            return (AbstractC0482m) this.valueType_;
        }
        return AbstractC0482m.f4525b;
    }

    public final double K() {
        if (this.valueTypeCase_ == 3) {
            return ((Double) this.valueType_).doubleValue();
        }
        return 0.0d;
    }

    public final C0901b L() {
        if (this.valueTypeCase_ == 8) {
            return (C0901b) this.valueType_;
        }
        return C0901b.x();
    }

    public final long M() {
        if (this.valueTypeCase_ == 2) {
            return ((Long) this.valueType_).longValue();
        }
        return 0L;
    }

    public final J N() {
        if (this.valueTypeCase_ == 6) {
            return (J) this.valueType_;
        }
        return J.w();
    }

    public final String O() {
        if (this.valueTypeCase_ == 5) {
            return (String) this.valueType_;
        }
        return "";
    }

    public final String P() {
        if (this.valueTypeCase_ == 17) {
            return (String) this.valueType_;
        }
        return "";
    }

    public final com.google.protobuf.F0 Q() {
        if (this.valueTypeCase_ == 10) {
            return (com.google.protobuf.F0) this.valueType_;
        }
        return com.google.protobuf.F0.x();
    }

    public final int R() {
        int i3 = this.valueTypeCase_;
        if (i3 != 0) {
            if (i3 == 1) {
                return 2;
            }
            int i4 = 3;
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        i4 = 6;
                        if (i3 != 6) {
                            if (i3 != 17) {
                                if (i3 != 18) {
                                    switch (i3) {
                                        case 8:
                                            return 9;
                                        case ARRAY_VALUE_FIELD_NUMBER /* 9 */:
                                            return 10;
                                        case TIMESTAMP_VALUE_FIELD_NUMBER /* 10 */:
                                            return 5;
                                        case 11:
                                            return 1;
                                        default:
                                            return 0;
                                    }
                                }
                                return 7;
                            }
                        } else {
                            return 11;
                        }
                    } else {
                        return 8;
                    }
                } else {
                    return 4;
                }
            }
            return i4;
        }
        return 12;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u000b\u0001\u0000\u0001\u0012\u000b\u0000\u0000\u0000\u0001:\u0000\u00025\u0000\u00033\u0000\u0005Ȼ\u0000\u0006<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b?\u0000\u0011Ȼ\u0000\u0012=\u0000", new Object[]{"valueType_", "valueTypeCase_", J.class, C0901b.class, C0653d.class, com.google.protobuf.F0.class});
            case 3:
                return new H0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (H0.class) {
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
