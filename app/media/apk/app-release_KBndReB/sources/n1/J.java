package n1;

import com.google.protobuf.C0467e0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class J extends com.google.protobuf.G {
    private static final J DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER;
    private C0467e0 fields_ = C0467e0.f4494b;

    static {
        J j3 = new J();
        DEFAULT_INSTANCE = j3;
        com.google.protobuf.G.t(J.class, j3);
    }

    public static H B() {
        return (H) DEFAULT_INSTANCE.i();
    }

    public static C0467e0 v(J j3) {
        C0467e0 c0467e0 = j3.fields_;
        if (!c0467e0.f4495a) {
            j3.fields_ = c0467e0.c();
        }
        return j3.fields_;
    }

    public static J w() {
        return DEFAULT_INSTANCE;
    }

    public final H0 A(String str) {
        str.getClass();
        C0467e0 c0467e0 = this.fields_;
        if (c0467e0.containsKey(str)) {
            return (H0) c0467e0.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"fields_", I.f5477a});
            case 3:
                return new J();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (J.class) {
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

    public final int x() {
        return this.fields_.size();
    }

    public final Map y() {
        return Collections.unmodifiableMap(this.fields_);
    }

    public final H0 z(String str) {
        str.getClass();
        C0467e0 c0467e0 = this.fields_;
        if (c0467e0.containsKey(str)) {
            return (H0) c0467e0.get(str);
        }
        return null;
    }
}
