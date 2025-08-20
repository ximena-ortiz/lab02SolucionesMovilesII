package n1;

import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class Y extends com.google.protobuf.G {
    public static final int AGGREGATIONS_FIELD_NUMBER = 3;
    private static final Y DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 1;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private com.google.protobuf.N aggregations_ = C0492r0.d;

    static {
        Y y3 = new Y();
        DEFAULT_INSTANCE = y3;
        com.google.protobuf.G.t(Y.class, y3);
    }

    public static void v(Y y3, u0 u0Var) {
        y3.getClass();
        u0Var.getClass();
        y3.queryType_ = u0Var;
        y3.queryTypeCase_ = 1;
    }

    public static void w(Y y3, ArrayList arrayList) {
        com.google.protobuf.N n3 = y3.aggregations_;
        if (!((AbstractC0460b) n3).f4484a) {
            y3.aggregations_ = com.google.protobuf.G.p(n3);
        }
        AbstractC0458a.b(arrayList, y3.aggregations_);
    }

    public static X x() {
        return (X) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0000\u0001<\u0000\u0003\u001b", new Object[]{"queryType_", "queryTypeCase_", u0.class, "aggregations_", W.class});
            case 3:
                return new Y();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (Y.class) {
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
