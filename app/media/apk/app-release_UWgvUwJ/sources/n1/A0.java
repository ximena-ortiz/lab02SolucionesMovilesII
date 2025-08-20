package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class A0 extends com.google.protobuf.G {
    private static final A0 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private com.google.protobuf.I expectedCount_;
    private boolean once_;
    private Object resumeType_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private int resumeTypeCase_ = 0;

    static {
        A0 a02 = new A0();
        DEFAULT_INSTANCE = a02;
        com.google.protobuf.G.t(A0.class, a02);
    }

    public static void A(A0 a02, com.google.protobuf.I i3) {
        a02.getClass();
        a02.expectedCount_ = i3;
        a02.bitField0_ |= 1;
    }

    public static v0 B() {
        return (v0) DEFAULT_INSTANCE.i();
    }

    public static void v(A0 a02, z0 z0Var) {
        a02.getClass();
        a02.targetType_ = z0Var;
        a02.targetTypeCase_ = 2;
    }

    public static void w(A0 a02, x0 x0Var) {
        a02.getClass();
        a02.targetType_ = x0Var;
        a02.targetTypeCase_ = 3;
    }

    public static void x(A0 a02, AbstractC0482m abstractC0482m) {
        a02.getClass();
        abstractC0482m.getClass();
        a02.resumeTypeCase_ = 4;
        a02.resumeType_ = abstractC0482m;
    }

    public static void y(A0 a02, com.google.protobuf.F0 f02) {
        a02.getClass();
        a02.resumeType_ = f02;
        a02.resumeTypeCase_ = 11;
    }

    public static void z(A0 a02, int i3) {
        a02.targetId_ = i3;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0007\u0002\u0001\u0002\f\u0007\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", z0.class, x0.class, "targetId_", "once_", com.google.protobuf.F0.class, "expectedCount_"});
            case 3:
                return new A0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (A0.class) {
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
