package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.j  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0665j extends com.google.protobuf.G {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final C0665j DEFAULT_INSTANCE;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER;
    private int bitField0_;
    private C0663i bits_;
    private int hashCount_;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.protobuf.G, n1.j] */
    static {
        ?? g3 = new com.google.protobuf.G();
        DEFAULT_INSTANCE = g3;
        com.google.protobuf.G.t(C0665j.class, g3);
    }

    public static C0665j w() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
            case 3:
                return new com.google.protobuf.G();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0665j.class) {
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

    public final C0663i v() {
        C0663i c0663i = this.bits_;
        if (c0663i == null) {
            return C0663i.w();
        }
        return c0663i;
    }

    public final int x() {
        return this.hashCount_;
    }

    public final boolean y() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }
}
