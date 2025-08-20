package n1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* loaded from: classes.dex */
public final class K0 extends com.google.protobuf.G {
    public static final int CURRENT_DOCUMENT_FIELD_NUMBER = 4;
    private static final K0 DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int TRANSFORM_FIELD_NUMBER = 6;
    public static final int UPDATE_FIELD_NUMBER = 1;
    public static final int UPDATE_MASK_FIELD_NUMBER = 3;
    public static final int UPDATE_TRANSFORMS_FIELD_NUMBER = 7;
    public static final int VERIFY_FIELD_NUMBER = 5;
    private int bitField0_;
    private L currentDocument_;
    private Object operation_;
    private C0683v updateMask_;
    private int operationCase_ = 0;
    private com.google.protobuf.N updateTransforms_ = C0492r0.d;

    static {
        K0 k02 = new K0();
        DEFAULT_INSTANCE = k02;
        com.google.protobuf.G.t(K0.class, k02);
    }

    public static void A(K0 k02, String str) {
        k02.getClass();
        str.getClass();
        k02.operationCase_ = 5;
        k02.operation_ = str;
    }

    public static I0 N() {
        return (I0) DEFAULT_INSTANCE.i();
    }

    public static I0 O(K0 k02) {
        com.google.protobuf.E i3 = DEFAULT_INSTANCE.i();
        if (!i3.f4419a.equals(k02)) {
            i3.d();
            com.google.protobuf.E.e(i3.f4420b, k02);
        }
        return (I0) i3;
    }

    public static K0 P(byte[] bArr) {
        return (K0) com.google.protobuf.G.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(K0 k02, C0683v c0683v) {
        k02.getClass();
        k02.updateMask_ = c0683v;
        k02.bitField0_ |= 1;
    }

    public static void w(K0 k02, C0687z c0687z) {
        k02.getClass();
        c0687z.getClass();
        com.google.protobuf.N n3 = k02.updateTransforms_;
        if (!((AbstractC0460b) n3).f4484a) {
            k02.updateTransforms_ = com.google.protobuf.G.p(n3);
        }
        k02.updateTransforms_.add(c0687z);
    }

    public static void x(K0 k02, r rVar) {
        k02.getClass();
        k02.operation_ = rVar;
        k02.operationCase_ = 1;
    }

    public static void y(K0 k02, L l3) {
        k02.getClass();
        k02.currentDocument_ = l3;
        k02.bitField0_ |= 2;
    }

    public static void z(K0 k02, String str) {
        k02.getClass();
        str.getClass();
        k02.operationCase_ = 2;
        k02.operation_ = str;
    }

    public final L B() {
        L l3 = this.currentDocument_;
        if (l3 == null) {
            return L.y();
        }
        return l3;
    }

    public final String C() {
        if (this.operationCase_ == 2) {
            return (String) this.operation_;
        }
        return "";
    }

    public final J0 D() {
        int i3 = this.operationCase_;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 5) {
                        if (i3 != 6) {
                            return null;
                        }
                        return J0.d;
                    }
                    return J0.f5480c;
                }
                return J0.f5479b;
            }
            return J0.f5478a;
        }
        return J0.f5481e;
    }

    public final C0646A E() {
        if (this.operationCase_ == 6) {
            return (C0646A) this.operation_;
        }
        return C0646A.v();
    }

    public final r F() {
        if (this.operationCase_ == 1) {
            return (r) this.operation_;
        }
        return r.y();
    }

    public final C0683v G() {
        C0683v c0683v = this.updateMask_;
        if (c0683v == null) {
            return C0683v.w();
        }
        return c0683v;
    }

    public final com.google.protobuf.N H() {
        return this.updateTransforms_;
    }

    public final String I() {
        if (this.operationCase_ == 5) {
            return (String) this.operation_;
        }
        return "";
    }

    public final boolean J() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean K() {
        if (this.operationCase_ == 6) {
            return true;
        }
        return false;
    }

    public final boolean L() {
        if (this.operationCase_ == 1) {
            return true;
        }
        return false;
    }

    public final boolean M() {
        if ((this.bitField0_ & 1) != 0) {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ȼ\u0000\u0006<\u0000\u0007\u001b", new Object[]{"operation_", "operationCase_", "bitField0_", r.class, "updateMask_", "currentDocument_", C0646A.class, "updateTransforms_", C0687z.class});
            case 3:
                return new K0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (K0.class) {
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
