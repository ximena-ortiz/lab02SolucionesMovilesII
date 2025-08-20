package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.l  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0669l extends com.google.protobuf.G {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final C0669l DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    public static final int WRITES_FIELD_NUMBER = 2;
    private String database_ = "";
    private com.google.protobuf.N writes_ = C0492r0.d;
    private AbstractC0482m transaction_ = AbstractC0482m.f4525b;

    static {
        C0669l c0669l = new C0669l();
        DEFAULT_INSTANCE = c0669l;
        com.google.protobuf.G.t(C0669l.class, c0669l);
    }

    public static void v(C0669l c0669l, String str) {
        c0669l.getClass();
        str.getClass();
        c0669l.database_ = str;
    }

    public static void w(C0669l c0669l, K0 k02) {
        c0669l.getClass();
        com.google.protobuf.N n3 = c0669l.writes_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0669l.writes_ = com.google.protobuf.G.p(n3);
        }
        c0669l.writes_.add(k02);
    }

    public static C0669l x() {
        return DEFAULT_INSTANCE;
    }

    public static C0667k y() {
        return (C0667k) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\n", new Object[]{"database_", "writes_", K0.class, "transaction_"});
            case 3:
                return new C0669l();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0669l.class) {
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
