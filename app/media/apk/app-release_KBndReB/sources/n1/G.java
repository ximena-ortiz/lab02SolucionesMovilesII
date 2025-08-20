package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class G extends com.google.protobuf.G {
    private static final G DEFAULT_INSTANCE;
    public static final int DOCUMENT_CHANGE_FIELD_NUMBER = 3;
    public static final int DOCUMENT_DELETE_FIELD_NUMBER = 4;
    public static final int DOCUMENT_REMOVE_FIELD_NUMBER = 6;
    public static final int FILTER_FIELD_NUMBER = 5;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int TARGET_CHANGE_FIELD_NUMBER = 2;
    private int responseTypeCase_ = 0;
    private Object responseType_;

    static {
        G g3 = new G();
        DEFAULT_INSTANCE = g3;
        com.google.protobuf.G.t(G.class, g3);
    }

    public static G v() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        int i3 = this.responseTypeCase_;
        if (i3 == 0) {
            return 6;
        }
        int i4 = 2;
        if (i3 != 2) {
            int i5 = 3;
            if (i3 != 3) {
                i4 = 4;
                if (i3 != 4) {
                    i5 = 5;
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return 0;
                        }
                    }
                }
                return i5;
            }
            return i4;
        }
        return 1;
    }

    public final C0 B() {
        if (this.responseTypeCase_ == 2) {
            return (C0) this.responseType_;
        }
        return C0.w();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0000\u0002\u0006\u0005\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000", new Object[]{"responseType_", "responseTypeCase_", C0.class, C0680s.class, C0681t.class, B.class, C0684w.class});
            case 3:
                return new G();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (G.class) {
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

    public final C0680s w() {
        if (this.responseTypeCase_ == 3) {
            return (C0680s) this.responseType_;
        }
        return C0680s.v();
    }

    public final C0681t x() {
        if (this.responseTypeCase_ == 4) {
            return (C0681t) this.responseType_;
        }
        return C0681t.v();
    }

    public final C0684w y() {
        if (this.responseTypeCase_ == 6) {
            return (C0684w) this.responseType_;
        }
        return C0684w.v();
    }

    public final B z() {
        if (this.responseTypeCase_ == 5) {
            return (B) this.responseType_;
        }
        return B.w();
    }
}
