package n1;

import com.google.protobuf.C0467e0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class F extends com.google.protobuf.G {
    public static final int ADD_TARGET_FIELD_NUMBER = 2;
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final F DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 4;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int REMOVE_TARGET_FIELD_NUMBER = 3;
    private Object targetChange_;
    private int targetChangeCase_ = 0;
    private C0467e0 labels_ = C0467e0.f4494b;
    private String database_ = "";

    static {
        F f3 = new F();
        DEFAULT_INSTANCE = f3;
        com.google.protobuf.G.t(F.class, f3);
    }

    public static D A() {
        return (D) DEFAULT_INSTANCE.i();
    }

    public static C0467e0 v(F f3) {
        C0467e0 c0467e0 = f3.labels_;
        if (!c0467e0.f4495a) {
            f3.labels_ = c0467e0.c();
        }
        return f3.labels_;
    }

    public static void w(F f3, String str) {
        f3.getClass();
        str.getClass();
        f3.database_ = str;
    }

    public static void x(F f3, A0 a02) {
        f3.getClass();
        f3.targetChange_ = a02;
        f3.targetChangeCase_ = 2;
    }

    public static void y(F f3, int i3) {
        f3.targetChangeCase_ = 3;
        f3.targetChange_ = Integer.valueOf(i3);
    }

    public static F z() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002<\u0000\u00037\u0000\u00042", new Object[]{"targetChange_", "targetChangeCase_", "database_", A0.class, "labels_", E.f5476a});
            case 3:
                return new F();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (F.class) {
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
