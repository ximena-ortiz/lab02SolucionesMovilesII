package l1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import y.V;
/* renamed from: l1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0619e extends G {
    public static final int ARRAY_CONFIG_FIELD_NUMBER = 3;
    private static final C0619e DEFAULT_INSTANCE;
    public static final int FIELD_PATH_FIELD_NUMBER = 1;
    public static final int ORDER_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER;
    private Object valueMode_;
    private int valueModeCase_ = 0;
    private String fieldPath_ = "";

    static {
        C0619e c0619e = new C0619e();
        DEFAULT_INSTANCE = c0619e;
        G.t(C0619e.class, c0619e);
    }

    public static C0617c B() {
        return (C0617c) DEFAULT_INSTANCE.i();
    }

    public static void v(C0619e c0619e, String str) {
        c0619e.getClass();
        str.getClass();
        c0619e.fieldPath_ = str;
    }

    public static void w(C0619e c0619e, EnumC0618d enumC0618d) {
        c0619e.getClass();
        c0619e.valueMode_ = Integer.valueOf(enumC0618d.a());
        c0619e.valueModeCase_ = 2;
    }

    public static void x(C0619e c0619e) {
        EnumC0616b enumC0616b = EnumC0616b.CONTAINS;
        c0619e.getClass();
        c0619e.valueMode_ = Integer.valueOf(enumC0616b.a());
        c0619e.valueModeCase_ = 3;
    }

    public final int A() {
        int i3 = this.valueModeCase_;
        if (i3 == 0) {
            return 3;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                return 2;
            }
            return 0;
        }
        return 1;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002?\u0000\u0003?\u0000", new Object[]{"valueMode_", "valueModeCase_", "fieldPath_"});
            case 3:
                return new C0619e();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0619e.class) {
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

    public final String y() {
        return this.fieldPath_;
    }

    public final EnumC0618d z() {
        int i3 = this.valueModeCase_;
        EnumC0618d enumC0618d = EnumC0618d.ORDER_UNSPECIFIED;
        if (i3 == 2) {
            int intValue = ((Integer) this.valueMode_).intValue();
            if (intValue != 0) {
                if (intValue != 1) {
                    if (intValue != 2) {
                        enumC0618d = null;
                    } else {
                        enumC0618d = EnumC0618d.DESCENDING;
                    }
                } else {
                    enumC0618d = EnumC0618d.ASCENDING;
                }
            }
            if (enumC0618d == null) {
                return EnumC0618d.UNRECOGNIZED;
            }
            return enumC0618d;
        }
        return enumC0618d;
    }
}
