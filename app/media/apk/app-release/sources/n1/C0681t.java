package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.t  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0681t extends com.google.protobuf.G {
    private static final C0681t DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    private int bitField0_;
    private com.google.protobuf.F0 readTime_;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private String document_ = "";
    private com.google.protobuf.M removedTargetIds_ = com.google.protobuf.K.d;

    static {
        C0681t c0681t = new C0681t();
        DEFAULT_INSTANCE = c0681t;
        com.google.protobuf.G.t(C0681t.class, c0681t);
    }

    public static C0681t v() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0001\u0000\u0001Ȉ\u0004ဉ\u0000\u0006'", new Object[]{"bitField0_", "document_", "readTime_", "removedTargetIds_"});
            case 3:
                return new C0681t();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0681t.class) {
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

    public final String w() {
        return this.document_;
    }

    public final com.google.protobuf.F0 x() {
        com.google.protobuf.F0 f02 = this.readTime_;
        if (f02 == null) {
            return com.google.protobuf.F0.x();
        }
        return f02;
    }

    public final com.google.protobuf.M y() {
        return this.removedTargetIds_;
    }
}
