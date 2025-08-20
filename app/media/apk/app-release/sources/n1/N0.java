package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0467e0;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class N0 extends com.google.protobuf.G {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final N0 DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 5;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 2;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 4;
    public static final int WRITES_FIELD_NUMBER = 3;
    private C0467e0 labels_ = C0467e0.f4494b;
    private String database_ = "";
    private String streamId_ = "";
    private com.google.protobuf.N writes_ = C0492r0.d;
    private AbstractC0482m streamToken_ = AbstractC0482m.f4525b;

    static {
        N0 n02 = new N0();
        DEFAULT_INSTANCE = n02;
        com.google.protobuf.G.t(N0.class, n02);
    }

    public static void v(N0 n02, String str) {
        n02.getClass();
        str.getClass();
        n02.database_ = str;
    }

    public static void w(N0 n02, AbstractC0482m abstractC0482m) {
        n02.getClass();
        abstractC0482m.getClass();
        n02.streamToken_ = abstractC0482m;
    }

    public static void x(N0 n02, K0 k02) {
        n02.getClass();
        com.google.protobuf.N n3 = n02.writes_;
        if (!((AbstractC0460b) n3).f4484a) {
            n02.writes_ = com.google.protobuf.G.p(n3);
        }
        n02.writes_.add(k02);
    }

    public static N0 y() {
        return DEFAULT_INSTANCE;
    }

    public static L0 z() {
        return (L0) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\n\u00052", new Object[]{"database_", "streamId_", "writes_", K0.class, "streamToken_", "labels_", M0.f5483a});
            case 3:
                return new N0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (N0.class) {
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
