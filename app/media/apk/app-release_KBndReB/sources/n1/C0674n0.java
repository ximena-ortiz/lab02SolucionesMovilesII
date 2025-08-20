package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.n0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0674n0 extends com.google.protobuf.G {
    public static final int COMPOSITE_FILTER_FIELD_NUMBER = 1;
    private static final C0674n0 DEFAULT_INSTANCE;
    public static final int FIELD_FILTER_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int UNARY_FILTER_FIELD_NUMBER = 3;
    private int filterTypeCase_ = 0;
    private Object filterType_;

    static {
        C0674n0 c0674n0 = new C0674n0();
        DEFAULT_INSTANCE = c0674n0;
        com.google.protobuf.G.t(C0674n0.class, c0674n0);
    }

    public static C0670l0 D() {
        return (C0670l0) DEFAULT_INSTANCE.i();
    }

    public static void v(C0674n0 c0674n0, C0664i0 c0664i0) {
        c0674n0.getClass();
        c0674n0.filterType_ = c0664i0;
        c0674n0.filterTypeCase_ = 2;
    }

    public static void w(C0674n0 c0674n0, t0 t0Var) {
        c0674n0.getClass();
        c0674n0.filterType_ = t0Var;
        c0674n0.filterTypeCase_ = 3;
    }

    public static void x(C0674n0 c0674n0, C0656e0 c0656e0) {
        c0674n0.getClass();
        c0674n0.filterType_ = c0656e0;
        c0674n0.filterTypeCase_ = 1;
    }

    public static C0674n0 z() {
        return DEFAULT_INSTANCE;
    }

    public final C0664i0 A() {
        if (this.filterTypeCase_ == 2) {
            return (C0664i0) this.filterType_;
        }
        return C0664i0.y();
    }

    public final EnumC0672m0 B() {
        int i3 = this.filterTypeCase_;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        return null;
                    }
                    return EnumC0672m0.f5510c;
                }
                return EnumC0672m0.f5509b;
            }
            return EnumC0672m0.f5508a;
        }
        return EnumC0672m0.d;
    }

    public final t0 C() {
        if (this.filterTypeCase_ == 3) {
            return (t0) this.filterType_;
        }
        return t0.x();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"filterType_", "filterTypeCase_", C0656e0.class, C0664i0.class, t0.class});
            case 3:
                return new C0674n0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0674n0.class) {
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

    public final C0656e0 y() {
        if (this.filterTypeCase_ == 1) {
            return (C0656e0) this.filterType_;
        }
        return C0656e0.x();
    }
}
