package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0661h extends com.google.protobuf.G {
    private static final C0661h DEFAULT_INSTANCE;
    public static final int FOUND_FIELD_NUMBER = 1;
    public static final int MISSING_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private com.google.protobuf.F0 readTime_;
    private Object result_;
    private int resultCase_ = 0;
    private AbstractC0482m transaction_ = AbstractC0482m.f4525b;

    static {
        C0661h c0661h = new C0661h();
        DEFAULT_INSTANCE = c0661h;
        com.google.protobuf.G.t(C0661h.class, c0661h);
    }

    public static C0661h v() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\n\u0004ဉ\u0000", new Object[]{"result_", "resultCase_", "bitField0_", r.class, "transaction_", "readTime_"});
            case 3:
                return new C0661h();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0661h.class) {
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
        if (this.resultCase_ == 1) {
            return (r) this.result_;
        }
        return r.y();
    }

    public final String x() {
        if (this.resultCase_ == 2) {
            return (String) this.result_;
        }
        return "";
    }

    public final com.google.protobuf.F0 y() {
        com.google.protobuf.F0 f02 = this.readTime_;
        if (f02 == null) {
            return com.google.protobuf.F0.x();
        }
        return f02;
    }

    public final int z() {
        int i3 = this.resultCase_;
        if (i3 != 0) {
            if (i3 == 1) {
                return 1;
            }
            if (i3 == 2) {
                return 2;
            }
            return 0;
        }
        return 3;
    }
}
