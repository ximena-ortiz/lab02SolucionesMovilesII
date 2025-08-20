package m1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import n1.u0;
import y.V;
/* renamed from: m1.c  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0634c extends G {
    private static final C0634c DEFAULT_INSTANCE;
    public static final int LIMIT_TYPE_FIELD_NUMBER = 3;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private int limitType_;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private String parent_ = "";

    static {
        C0634c c0634c = new C0634c();
        DEFAULT_INSTANCE = c0634c;
        G.t(C0634c.class, c0634c);
    }

    public static C0632a B() {
        return (C0632a) DEFAULT_INSTANCE.i();
    }

    public static C0634c C(byte[] bArr) {
        return (C0634c) G.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(C0634c c0634c, String str) {
        c0634c.getClass();
        str.getClass();
        c0634c.parent_ = str;
    }

    public static void w(C0634c c0634c, u0 u0Var) {
        c0634c.getClass();
        u0Var.getClass();
        c0634c.queryType_ = u0Var;
        c0634c.queryTypeCase_ = 2;
    }

    public static void x(C0634c c0634c, EnumC0633b enumC0633b) {
        c0634c.getClass();
        c0634c.limitType_ = enumC0633b.a();
    }

    public final u0 A() {
        if (this.queryTypeCase_ == 2) {
            return (u0) this.queryType_;
        }
        return u0.B();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003\f", new Object[]{"queryType_", "queryTypeCase_", "parent_", u0.class, "limitType_"});
            case 3:
                return new C0634c();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0634c.class) {
                        try {
                            interfaceC0487o0 = PARSER;
                            if (interfaceC0487o0 == null) {
                                interfaceC0487o0 = new F(DEFAULT_INSTANCE);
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

    public final EnumC0633b y() {
        EnumC0633b enumC0633b;
        int i3 = this.limitType_;
        if (i3 != 0) {
            if (i3 != 1) {
                enumC0633b = null;
            } else {
                enumC0633b = EnumC0633b.LAST;
            }
        } else {
            enumC0633b = EnumC0633b.FIRST;
        }
        if (enumC0633b == null) {
            return EnumC0633b.UNRECOGNIZED;
        }
        return enumC0633b;
    }

    public final String z() {
        return this.parent_;
    }
}
