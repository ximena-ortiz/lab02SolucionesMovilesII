package l1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import com.google.protobuf.N;
import y.V;
/* renamed from: l1.g  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0621g extends G {
    private static final C0621g DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int QUERY_SCOPE_FIELD_NUMBER = 2;
    public static final int STATE_FIELD_NUMBER = 4;
    private int queryScope_;
    private int state_;
    private String name_ = "";
    private N fields_ = C0492r0.d;

    static {
        C0621g c0621g = new C0621g();
        DEFAULT_INSTANCE = c0621g;
        G.t(C0621g.class, c0621g);
    }

    public static void v(C0621g c0621g) {
        EnumC0620f enumC0620f = EnumC0620f.COLLECTION_GROUP;
        c0621g.getClass();
        c0621g.queryScope_ = enumC0620f.a();
    }

    public static void w(C0621g c0621g, C0619e c0619e) {
        c0621g.getClass();
        N n3 = c0621g.fields_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0621g.fields_ = G.p(n3);
        }
        c0621g.fields_.add(c0619e);
    }

    public static C0615a y() {
        return (C0615a) DEFAULT_INSTANCE.i();
    }

    public static C0621g z(byte[] bArr) {
        return (C0621g) G.r(DEFAULT_INSTANCE, bArr);
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\f\u0003\u001b\u0004\f", new Object[]{"name_", "queryScope_", "fields_", C0619e.class, "state_"});
            case 3:
                return new C0621g();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0621g.class) {
                        try {
                            interfaceC0487o0 = PARSER;
                            if (interfaceC0487o0 == null) {
                                interfaceC0487o0 = new F(DEFAULT_INSTANCE);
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

    public final N x() {
        return this.fields_;
    }
}
