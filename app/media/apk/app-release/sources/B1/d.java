package b1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.F0;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import y.V;
/* loaded from: classes.dex */
public final class d extends G {
    private static final d DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private F0 readTime_;

    static {
        d dVar = new d();
        DEFAULT_INSTANCE = dVar;
        G.t(d.class, dVar);
    }

    public static c A() {
        return (c) DEFAULT_INSTANCE.i();
    }

    public static void v(d dVar, String str) {
        dVar.getClass();
        str.getClass();
        dVar.name_ = str;
    }

    public static void w(d dVar, F0 f02) {
        dVar.getClass();
        dVar.readTime_ = f02;
        dVar.bitField0_ |= 1;
    }

    public static d x() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "readTime_"});
            case 3:
                return new d();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (d.class) {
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

    public final String y() {
        return this.name_;
    }

    public final F0 z() {
        F0 f02 = this.readTime_;
        if (f02 == null) {
            return F0.x();
        }
        return f02;
    }
}
