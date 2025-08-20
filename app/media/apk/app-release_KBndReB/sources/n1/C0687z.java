package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.z  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0687z extends com.google.protobuf.G {
    public static final int APPEND_MISSING_ELEMENTS_FIELD_NUMBER = 6;
    private static final C0687z DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int INCREMENT_FIELD_NUMBER = 3;
    public static final int MAXIMUM_FIELD_NUMBER = 4;
    public static final int MINIMUM_FIELD_NUMBER = 5;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int REMOVE_ALL_FROM_ARRAY_FIELD_NUMBER = 7;
    public static final int SET_TO_SERVER_VALUE_FIELD_NUMBER = 2;
    private Object transformType_;
    private int transformTypeCase_ = 0;
    private String fieldPath_ = "";

    static {
        C0687z c0687z = new C0687z();
        DEFAULT_INSTANCE = c0687z;
        com.google.protobuf.G.t(C0687z.class, c0687z);
    }

    public static C0685x G() {
        return (C0685x) DEFAULT_INSTANCE.i();
    }

    public static void v(C0687z c0687z, C0653d c0653d) {
        c0687z.getClass();
        c0687z.transformType_ = c0653d;
        c0687z.transformTypeCase_ = 6;
    }

    public static void w(C0687z c0687z, String str) {
        c0687z.getClass();
        str.getClass();
        c0687z.fieldPath_ = str;
    }

    public static void x(C0687z c0687z, C0653d c0653d) {
        c0687z.getClass();
        c0687z.transformType_ = c0653d;
        c0687z.transformTypeCase_ = 7;
    }

    public static void y(C0687z c0687z) {
        EnumC0686y enumC0686y = EnumC0686y.REQUEST_TIME;
        c0687z.getClass();
        c0687z.transformType_ = Integer.valueOf(enumC0686y.a());
        c0687z.transformTypeCase_ = 2;
    }

    public static void z(C0687z c0687z, H0 h02) {
        c0687z.getClass();
        h02.getClass();
        c0687z.transformType_ = h02;
        c0687z.transformTypeCase_ = 3;
    }

    public final C0653d A() {
        if (this.transformTypeCase_ == 6) {
            return (C0653d) this.transformType_;
        }
        return C0653d.y();
    }

    public final String B() {
        return this.fieldPath_;
    }

    public final H0 C() {
        if (this.transformTypeCase_ == 3) {
            return (H0) this.transformType_;
        }
        return H0.J();
    }

    public final C0653d D() {
        if (this.transformTypeCase_ == 7) {
            return (C0653d) this.transformType_;
        }
        return C0653d.y();
    }

    public final EnumC0686y E() {
        int i3 = this.transformTypeCase_;
        EnumC0686y enumC0686y = EnumC0686y.SERVER_VALUE_UNSPECIFIED;
        if (i3 == 2) {
            int intValue = ((Integer) this.transformType_).intValue();
            if (intValue != 0) {
                if (intValue != 1) {
                    enumC0686y = null;
                } else {
                    enumC0686y = EnumC0686y.REQUEST_TIME;
                }
            }
            if (enumC0686y == null) {
                return EnumC0686y.UNRECOGNIZED;
            }
            return enumC0686y;
        }
        return enumC0686y;
    }

    public final int F() {
        int i3 = this.transformTypeCase_;
        if (i3 != 0) {
            switch (i3) {
                case 2:
                    return 1;
                case 3:
                    return 2;
                case 4:
                    return 3;
                case 5:
                    return 4;
                case 6:
                    return 5;
                case 7:
                    return 6;
                default:
                    return 0;
            }
        }
        return 7;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000", new Object[]{"transformType_", "transformTypeCase_", "fieldPath_", H0.class, H0.class, H0.class, C0653d.class, C0653d.class});
            case 3:
                return new C0687z();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0687z.class) {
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
