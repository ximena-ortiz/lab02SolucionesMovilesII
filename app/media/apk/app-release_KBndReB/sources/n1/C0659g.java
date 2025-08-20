package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659g extends com.google.protobuf.G {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C0659g DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    public static final int MASK_FIELD_NUMBER = 3;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 5;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 7;
    public static final int TRANSACTION_FIELD_NUMBER = 4;
    private int bitField0_;
    private Object consistencySelector_;
    private C0683v mask_;
    private int consistencySelectorCase_ = 0;
    private String database_ = "";
    private com.google.protobuf.N documents_ = C0492r0.d;

    static {
        C0659g c0659g = new C0659g();
        DEFAULT_INSTANCE = c0659g;
        com.google.protobuf.G.t(C0659g.class, c0659g);
    }

    public static void v(C0659g c0659g, String str) {
        c0659g.getClass();
        str.getClass();
        c0659g.database_ = str;
    }

    public static void w(C0659g c0659g, String str) {
        c0659g.getClass();
        str.getClass();
        com.google.protobuf.N n3 = c0659g.documents_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0659g.documents_ = com.google.protobuf.G.p(n3);
        }
        c0659g.documents_.add(str);
    }

    public static C0659g x() {
        return DEFAULT_INSTANCE;
    }

    public static C0657f y() {
        return (C0657f) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003ဉ\u0000\u0004=\u0000\u0005<\u0000\u0007<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "database_", "documents_", "mask_", F0.class, com.google.protobuf.F0.class});
            case 3:
                return new C0659g();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0659g.class) {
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
