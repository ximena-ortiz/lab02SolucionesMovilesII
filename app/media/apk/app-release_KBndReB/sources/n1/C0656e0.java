package n1;

import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.ArrayList;
/* renamed from: n1.e0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0656e0 extends com.google.protobuf.G {
    private static final C0656e0 DEFAULT_INSTANCE;
    public static final int FILTERS_FIELD_NUMBER = 2;
    public static final int OP_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER;
    private com.google.protobuf.N filters_ = C0492r0.d;
    private int op_;

    static {
        C0656e0 c0656e0 = new C0656e0();
        DEFAULT_INSTANCE = c0656e0;
        com.google.protobuf.G.t(C0656e0.class, c0656e0);
    }

    public static C0652c0 A() {
        return (C0652c0) DEFAULT_INSTANCE.i();
    }

    public static void v(C0656e0 c0656e0, EnumC0654d0 enumC0654d0) {
        c0656e0.getClass();
        c0656e0.op_ = enumC0654d0.a();
    }

    public static void w(C0656e0 c0656e0, ArrayList arrayList) {
        com.google.protobuf.N n3 = c0656e0.filters_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0656e0.filters_ = com.google.protobuf.G.p(n3);
        }
        AbstractC0458a.b(arrayList, c0656e0.filters_);
    }

    public static C0656e0 x() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\f\u0002\u001b", new Object[]{"op_", "filters_", C0674n0.class});
            case 3:
                return new C0656e0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0656e0.class) {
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

    public final com.google.protobuf.N y() {
        return this.filters_;
    }

    public final EnumC0654d0 z() {
        EnumC0654d0 enumC0654d0;
        int i3 = this.op_;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    enumC0654d0 = null;
                } else {
                    enumC0654d0 = EnumC0654d0.OR;
                }
            } else {
                enumC0654d0 = EnumC0654d0.AND;
            }
        } else {
            enumC0654d0 = EnumC0654d0.OPERATOR_UNSPECIFIED;
        }
        if (enumC0654d0 == null) {
            return EnumC0654d0.UNRECOGNIZED;
        }
        return enumC0654d0;
    }
}
