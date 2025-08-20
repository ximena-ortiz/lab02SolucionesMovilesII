package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.v  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0683v extends com.google.protobuf.G {
    private static final C0683v DEFAULT_INSTANCE;
    public static final int FIELD_PATHS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER;
    private com.google.protobuf.N fieldPaths_ = C0492r0.d;

    static {
        C0683v c0683v = new C0683v();
        DEFAULT_INSTANCE = c0683v;
        com.google.protobuf.G.t(C0683v.class, c0683v);
    }

    public static void v(C0683v c0683v, String str) {
        c0683v.getClass();
        str.getClass();
        com.google.protobuf.N n3 = c0683v.fieldPaths_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0683v.fieldPaths_ = com.google.protobuf.G.p(n3);
        }
        c0683v.fieldPaths_.add(str);
    }

    public static C0683v w() {
        return DEFAULT_INSTANCE;
    }

    public static C0682u z() {
        return (C0682u) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"fieldPaths_"});
            case 3:
                return new C0683v();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0683v.class) {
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

    public final String x(int i3) {
        return (String) this.fieldPaths_.get(i3);
    }

    public final int y() {
        return this.fieldPaths_.size();
    }
}
