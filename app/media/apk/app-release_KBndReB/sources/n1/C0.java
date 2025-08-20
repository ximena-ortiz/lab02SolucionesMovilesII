package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import y1.C0894a;
/* loaded from: classes.dex */
public final class C0 extends com.google.protobuf.G {
    public static final int CAUSE_FIELD_NUMBER = 3;
    private static final C0 DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_CHANGE_TYPE_FIELD_NUMBER = 1;
    public static final int TARGET_IDS_FIELD_NUMBER = 2;
    private int bitField0_;
    private C0894a cause_;
    private com.google.protobuf.F0 readTime_;
    private int targetChangeType_;
    private int targetIdsMemoizedSerializedSize = -1;
    private com.google.protobuf.M targetIds_ = com.google.protobuf.K.d;
    private AbstractC0482m resumeToken_ = AbstractC0482m.f4525b;

    static {
        C0 c02 = new C0();
        DEFAULT_INSTANCE = c02;
        com.google.protobuf.G.t(C0.class, c02);
    }

    public static C0 w() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.targetIds_.size();
    }

    public final com.google.protobuf.M B() {
        return this.targetIds_;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0001\u0000\u0001\f\u0002'\u0003ဉ\u0000\u0004\n\u0006ဉ\u0001", new Object[]{"bitField0_", "targetChangeType_", "targetIds_", "cause_", "resumeToken_", "readTime_"});
            case 3:
                return new C0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0.class) {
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

    public final C0894a v() {
        C0894a c0894a = this.cause_;
        if (c0894a == null) {
            return C0894a.w();
        }
        return c0894a;
    }

    public final com.google.protobuf.F0 x() {
        com.google.protobuf.F0 f02 = this.readTime_;
        if (f02 == null) {
            return com.google.protobuf.F0.x();
        }
        return f02;
    }

    public final AbstractC0482m y() {
        return this.resumeToken_;
    }

    public final B0 z() {
        B0 b02;
        int i3 = this.targetChangeType_;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            b02 = null;
                        } else {
                            b02 = B0.RESET;
                        }
                    } else {
                        b02 = B0.CURRENT;
                    }
                } else {
                    b02 = B0.REMOVE;
                }
            } else {
                b02 = B0.ADD;
            }
        } else {
            b02 = B0.NO_CHANGE;
        }
        if (b02 == null) {
            return B0.UNRECOGNIZED;
        }
        return b02;
    }
}
