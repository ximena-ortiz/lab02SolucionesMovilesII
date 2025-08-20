package n1;

import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.List;
/* renamed from: n1.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0653d extends com.google.protobuf.G implements InterfaceC0655e {
    private static final C0653d DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private com.google.protobuf.N values_ = C0492r0.d;

    static {
        C0653d c0653d = new C0653d();
        DEFAULT_INSTANCE = c0653d;
        com.google.protobuf.G.t(C0653d.class, c0653d);
    }

    public static C0651c B() {
        return (C0651c) DEFAULT_INSTANCE.i();
    }

    public static void v(C0653d c0653d, H0 h02) {
        c0653d.getClass();
        h02.getClass();
        com.google.protobuf.N n3 = c0653d.values_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0653d.values_ = com.google.protobuf.G.p(n3);
        }
        c0653d.values_.add(h02);
    }

    public static void w(C0653d c0653d, List list) {
        com.google.protobuf.N n3 = c0653d.values_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0653d.values_ = com.google.protobuf.G.p(n3);
        }
        AbstractC0458a.b(list, c0653d.values_);
    }

    public static void x(C0653d c0653d, int i3) {
        com.google.protobuf.N n3 = c0653d.values_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0653d.values_ = com.google.protobuf.G.p(n3);
        }
        c0653d.values_.remove(i3);
    }

    public static C0653d y() {
        return DEFAULT_INSTANCE;
    }

    public final int A() {
        return this.values_.size();
    }

    @Override // n1.InterfaceC0655e
    public final List a() {
        return this.values_;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", H0.class});
            case 3:
                return new C0653d();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0653d.class) {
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

    public final H0 z(int i3) {
        return (H0) this.values_.get(i3);
    }
}
