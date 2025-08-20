package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.s  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0680s extends com.google.protobuf.G {
    private static final C0680s DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    public static final int TARGET_IDS_FIELD_NUMBER = 5;
    private int bitField0_;
    private r document_;
    private com.google.protobuf.M removedTargetIds_;
    private com.google.protobuf.M targetIds_;
    private int targetIdsMemoizedSerializedSize = -1;
    private int removedTargetIdsMemoizedSerializedSize = -1;

    static {
        C0680s c0680s = new C0680s();
        DEFAULT_INSTANCE = c0680s;
        com.google.protobuf.G.t(C0680s.class, c0680s);
    }

    public C0680s() {
        com.google.protobuf.K k3 = com.google.protobuf.K.d;
        this.targetIds_ = k3;
        this.removedTargetIds_ = k3;
    }

    public static C0680s v() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0002\u0000\u0001ဉ\u0000\u0005'\u0006'", new Object[]{"bitField0_", "document_", "targetIds_", "removedTargetIds_"});
            case 3:
                return new C0680s();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0680s.class) {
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

    public final r w() {
        r rVar = this.document_;
        if (rVar == null) {
            return r.y();
        }
        return rVar;
    }

    public final com.google.protobuf.M x() {
        return this.removedTargetIds_;
    }

    public final com.google.protobuf.M y() {
        return this.targetIds_;
    }
}
