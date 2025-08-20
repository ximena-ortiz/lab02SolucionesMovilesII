package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class u0 extends com.google.protobuf.G {
    private static final u0 DEFAULT_INSTANCE;
    public static final int END_AT_FIELD_NUMBER = 8;
    public static final int FROM_FIELD_NUMBER = 2;
    public static final int LIMIT_FIELD_NUMBER = 5;
    public static final int OFFSET_FIELD_NUMBER = 6;
    public static final int ORDER_BY_FIELD_NUMBER = 4;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int SELECT_FIELD_NUMBER = 1;
    public static final int START_AT_FIELD_NUMBER = 7;
    public static final int WHERE_FIELD_NUMBER = 3;
    private int bitField0_;
    private C0675o endAt_;
    private com.google.protobuf.N from_;
    private com.google.protobuf.I limit_;
    private int offset_;
    private com.google.protobuf.N orderBy_;
    private q0 select_;
    private C0675o startAt_;
    private C0674n0 where_;

    static {
        u0 u0Var = new u0();
        DEFAULT_INSTANCE = u0Var;
        com.google.protobuf.G.t(u0.class, u0Var);
    }

    public u0() {
        C0492r0 c0492r0 = C0492r0.d;
        this.from_ = c0492r0;
        this.orderBy_ = c0492r0;
    }

    public static void A(u0 u0Var, com.google.protobuf.I i3) {
        u0Var.getClass();
        u0Var.limit_ = i3;
        u0Var.bitField0_ |= 16;
    }

    public static u0 B() {
        return DEFAULT_INSTANCE;
    }

    public static Z O() {
        return (Z) DEFAULT_INSTANCE.i();
    }

    public static void v(u0 u0Var, C0650b0 c0650b0) {
        u0Var.getClass();
        com.google.protobuf.N n3 = u0Var.from_;
        if (!((AbstractC0460b) n3).f4484a) {
            u0Var.from_ = com.google.protobuf.G.p(n3);
        }
        u0Var.from_.add(c0650b0);
    }

    public static void w(u0 u0Var, C0674n0 c0674n0) {
        u0Var.getClass();
        c0674n0.getClass();
        u0Var.where_ = c0674n0;
        u0Var.bitField0_ |= 2;
    }

    public static void x(u0 u0Var, C0678p0 c0678p0) {
        u0Var.getClass();
        com.google.protobuf.N n3 = u0Var.orderBy_;
        if (!((AbstractC0460b) n3).f4484a) {
            u0Var.orderBy_ = com.google.protobuf.G.p(n3);
        }
        u0Var.orderBy_.add(c0678p0);
    }

    public static void y(u0 u0Var, C0675o c0675o) {
        u0Var.getClass();
        u0Var.startAt_ = c0675o;
        u0Var.bitField0_ |= 4;
    }

    public static void z(u0 u0Var, C0675o c0675o) {
        u0Var.getClass();
        u0Var.endAt_ = c0675o;
        u0Var.bitField0_ |= 8;
    }

    public final C0675o C() {
        C0675o c0675o = this.endAt_;
        if (c0675o == null) {
            return C0675o.y();
        }
        return c0675o;
    }

    public final C0650b0 D() {
        return (C0650b0) this.from_.get(0);
    }

    public final int E() {
        return this.from_.size();
    }

    public final com.google.protobuf.I F() {
        com.google.protobuf.I i3 = this.limit_;
        if (i3 == null) {
            return com.google.protobuf.I.w();
        }
        return i3;
    }

    public final C0678p0 G(int i3) {
        return (C0678p0) this.orderBy_.get(i3);
    }

    public final int H() {
        return this.orderBy_.size();
    }

    public final C0675o I() {
        C0675o c0675o = this.startAt_;
        if (c0675o == null) {
            return C0675o.y();
        }
        return c0675o;
    }

    public final C0674n0 J() {
        C0674n0 c0674n0 = this.where_;
        if (c0674n0 == null) {
            return C0674n0.z();
        }
        return c0674n0;
    }

    public final boolean K() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean L() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean N() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004\u001b\u0005ဉ\u0004\u0006\u0004\u0007ဉ\u0002\bဉ\u0003", new Object[]{"bitField0_", "select_", "from_", C0650b0.class, "where_", "orderBy_", C0678p0.class, "limit_", "offset_", "startAt_", "endAt_"});
            case 3:
                return new u0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (u0.class) {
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
