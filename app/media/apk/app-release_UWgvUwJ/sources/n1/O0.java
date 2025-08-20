package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class O0 extends com.google.protobuf.G {
    public static final int COMMIT_TIME_FIELD_NUMBER = 4;
    private static final O0 DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 2;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.F0 commitTime_;
    private String streamId_ = "";
    private AbstractC0482m streamToken_ = AbstractC0482m.f4525b;
    private com.google.protobuf.N writeResults_ = C0492r0.d;

    static {
        O0 o02 = new O0();
        DEFAULT_INSTANCE = o02;
        com.google.protobuf.G.t(O0.class, o02);
    }

    public static O0 w() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b\u0004ဉ\u0000", new Object[]{"bitField0_", "streamId_", "streamToken_", "writeResults_", P0.class, "commitTime_"});
            case 3:
                return new O0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (O0.class) {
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

    public final com.google.protobuf.F0 v() {
        com.google.protobuf.F0 f02 = this.commitTime_;
        if (f02 == null) {
            return com.google.protobuf.F0.x();
        }
        return f02;
    }

    public final AbstractC0482m x() {
        return this.streamToken_;
    }

    public final P0 y(int i3) {
        return (P0) this.writeResults_.get(i3);
    }

    public final int z() {
        return this.writeResults_.size();
    }
}
