package n1;

import com.google.protobuf.AbstractC0458a;
import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.List;
/* renamed from: n1.o  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0675o extends com.google.protobuf.G {
    public static final int BEFORE_FIELD_NUMBER = 2;
    private static final C0675o DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private boolean before_;
    private com.google.protobuf.N values_ = C0492r0.d;

    static {
        C0675o c0675o = new C0675o();
        DEFAULT_INSTANCE = c0675o;
        com.google.protobuf.G.t(C0675o.class, c0675o);
    }

    public static void v(C0675o c0675o, Iterable iterable) {
        com.google.protobuf.N n3 = c0675o.values_;
        if (!((AbstractC0460b) n3).f4484a) {
            c0675o.values_ = com.google.protobuf.G.p(n3);
        }
        AbstractC0458a.b((List) iterable, c0675o.values_);
    }

    public static void w(C0675o c0675o, boolean z3) {
        c0675o.before_ = z3;
    }

    public static C0675o y() {
        return DEFAULT_INSTANCE;
    }

    public static C0673n z() {
        return (C0673n) DEFAULT_INSTANCE.i();
    }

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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"values_", H0.class, "before_"});
            case 3:
                return new C0675o();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0675o.class) {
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

    public final boolean x() {
        return this.before_;
    }
}
