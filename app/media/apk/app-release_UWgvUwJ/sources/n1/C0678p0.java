package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.p0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0678p0 extends com.google.protobuf.G {
    private static final C0678p0 DEFAULT_INSTANCE;
    public static final int DIRECTION_FIELD_NUMBER = 2;
    public static final int FIELD_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER;
    private int bitField0_;
    private int direction_;
    private C0668k0 field_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.G, n1.p0] */
    static {
        ?? g3 = new com.google.protobuf.G();
        DEFAULT_INSTANCE = g3;
        com.google.protobuf.G.t(C0678p0.class, g3);
    }

    public static void v(C0678p0 c0678p0, C0668k0 c0668k0) {
        c0678p0.getClass();
        c0678p0.field_ = c0668k0;
        c0678p0.bitField0_ |= 1;
    }

    public static void w(C0678p0 c0678p0, EnumC0658f0 enumC0658f0) {
        c0678p0.getClass();
        c0678p0.direction_ = enumC0658f0.a();
    }

    public static C0676o0 z() {
        return (C0676o0) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f", new Object[]{"bitField0_", "field_", "direction_"});
            case 3:
                return new com.google.protobuf.G();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0678p0.class) {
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

    public final EnumC0658f0 x() {
        EnumC0658f0 enumC0658f0;
        int i3 = this.direction_;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    enumC0658f0 = null;
                } else {
                    enumC0658f0 = EnumC0658f0.DESCENDING;
                }
            } else {
                enumC0658f0 = EnumC0658f0.ASCENDING;
            }
        } else {
            enumC0658f0 = EnumC0658f0.DIRECTION_UNSPECIFIED;
        }
        if (enumC0658f0 == null) {
            return EnumC0658f0.UNRECOGNIZED;
        }
        return enumC0658f0;
    }

    public final C0668k0 y() {
        C0668k0 c0668k0 = this.field_;
        if (c0668k0 == null) {
            return C0668k0.w();
        }
        return c0668k0;
    }
}
