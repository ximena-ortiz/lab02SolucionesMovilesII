package n1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
/* renamed from: n1.b0  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0650b0 extends com.google.protobuf.G {
    public static final int ALL_DESCENDANTS_FIELD_NUMBER = 3;
    public static final int COLLECTION_ID_FIELD_NUMBER = 2;
    private static final C0650b0 DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER;
    private boolean allDescendants_;
    private String collectionId_ = "";

    static {
        C0650b0 c0650b0 = new C0650b0();
        DEFAULT_INSTANCE = c0650b0;
        com.google.protobuf.G.t(C0650b0.class, c0650b0);
    }

    public static void v(C0650b0 c0650b0, String str) {
        c0650b0.getClass();
        str.getClass();
        c0650b0.collectionId_ = str;
    }

    public static void w(C0650b0 c0650b0) {
        c0650b0.allDescendants_ = true;
    }

    public static C0648a0 z() {
        return (C0648a0) DEFAULT_INSTANCE.i();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002Ȉ\u0003\u0007", new Object[]{"collectionId_", "allDescendants_"});
            case 3:
                return new C0650b0();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0650b0.class) {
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
        return this.allDescendants_;
    }

    public final String y() {
        return this.collectionId_;
    }
}
