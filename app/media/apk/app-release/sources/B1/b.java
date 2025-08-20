package b1;

import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import n1.r;
import y.V;
/* loaded from: classes.dex */
public final class b extends G {
    private static final b DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 2;
    public static final int HAS_COMMITTED_MUTATIONS_FIELD_NUMBER = 4;
    public static final int NO_DOCUMENT_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int UNKNOWN_DOCUMENT_FIELD_NUMBER = 3;
    private int documentTypeCase_ = 0;
    private Object documentType_;
    private boolean hasCommittedMutations_;

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        G.t(b.class, bVar);
    }

    public static C0344a E() {
        return (C0344a) DEFAULT_INSTANCE.i();
    }

    public static b F(byte[] bArr) {
        return (b) G.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(b bVar, boolean z3) {
        bVar.hasCommittedMutations_ = z3;
    }

    public static void w(b bVar, d dVar) {
        bVar.getClass();
        bVar.documentType_ = dVar;
        bVar.documentTypeCase_ = 1;
    }

    public static void x(b bVar, r rVar) {
        bVar.getClass();
        bVar.documentType_ = rVar;
        bVar.documentTypeCase_ = 2;
    }

    public static void y(b bVar, i iVar) {
        bVar.getClass();
        bVar.documentType_ = iVar;
        bVar.documentTypeCase_ = 3;
    }

    public final int A() {
        int i3 = this.documentTypeCase_;
        if (i3 != 0) {
            if (i3 == 1) {
                return 1;
            }
            if (i3 == 2) {
                return 2;
            }
            if (i3 == 3) {
                return 3;
            }
            return 0;
        }
        return 4;
    }

    public final boolean B() {
        return this.hasCommittedMutations_;
    }

    public final d C() {
        if (this.documentTypeCase_ == 1) {
            return (d) this.documentType_;
        }
        return d.x();
    }

    public final i D() {
        if (this.documentTypeCase_ == 3) {
            return (i) this.documentType_;
        }
        return i.x();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004\u0007", new Object[]{"documentType_", "documentTypeCase_", d.class, r.class, i.class, "hasCommittedMutations_"});
            case 3:
                return new b();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (b.class) {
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

    public final r z() {
        if (this.documentTypeCase_ == 2) {
            return (r) this.documentType_;
        }
        return r.y();
    }
}
