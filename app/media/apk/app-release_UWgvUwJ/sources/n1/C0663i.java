package n1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.i  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0663i extends com.google.protobuf.G {
    public static final int BITMAP_FIELD_NUMBER = 1;
    private static final C0663i DEFAULT_INSTANCE;
    public static final int PADDING_FIELD_NUMBER = 2;
    private static volatile InterfaceC0487o0 PARSER;
    private AbstractC0482m bitmap_ = AbstractC0482m.f4525b;
    private int padding_;

    static {
        C0663i c0663i = new C0663i();
        DEFAULT_INSTANCE = c0663i;
        com.google.protobuf.G.t(C0663i.class, c0663i);
    }

    public static C0663i w() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\n\u0002\u0004", new Object[]{"bitmap_", "padding_"});
            case 3:
                return new C0663i();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0663i.class) {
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

    public final AbstractC0482m v() {
        return this.bitmap_;
    }

    public final int x() {
        return this.padding_;
    }
}
