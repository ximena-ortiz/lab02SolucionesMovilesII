package n1;

import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.m  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0671m extends com.google.protobuf.G {
    public static final int COMMIT_TIME_FIELD_NUMBER = 2;
    private static final C0671m DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 1;
    private int bitField0_;
    private com.google.protobuf.F0 commitTime_;
    private com.google.protobuf.N writeResults_ = C0492r0.d;

    static {
        C0671m c0671m = new C0671m();
        DEFAULT_INSTANCE = c0671m;
        com.google.protobuf.G.t(C0671m.class, c0671m);
    }

    public static C0671m w() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "writeResults_", P0.class, "commitTime_"});
            case 3:
                return new C0671m();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0671m.class) {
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

    public final P0 x(int i3) {
        return (P0) this.writeResults_.get(i3);
    }

    public final int y() {
        return this.writeResults_.size();
    }
}
