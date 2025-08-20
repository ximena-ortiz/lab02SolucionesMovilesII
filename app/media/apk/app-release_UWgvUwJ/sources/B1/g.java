package b1;

import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0494s0;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.F0;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import n1.x0;
import n1.z0;
import y.V;
/* loaded from: classes.dex */
public final class g extends G {
    private static final g DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private F0 lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private F0 snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private AbstractC0482m resumeToken_ = AbstractC0482m.f4525b;

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        G.t(g.class, gVar);
    }

    public static void A(g gVar, F0 f02) {
        gVar.getClass();
        gVar.snapshotVersion_ = f02;
        gVar.bitField0_ |= 1;
    }

    public static void B(g gVar, AbstractC0482m abstractC0482m) {
        gVar.getClass();
        abstractC0482m.getClass();
        gVar.resumeToken_ = abstractC0482m;
    }

    public static void C(g gVar, long j3) {
        gVar.lastListenSequenceNumber_ = j3;
    }

    public static e L() {
        return (e) DEFAULT_INSTANCE.i();
    }

    public static g M(byte[] bArr) {
        return (g) G.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(g gVar, z0 z0Var) {
        gVar.getClass();
        gVar.targetType_ = z0Var;
        gVar.targetTypeCase_ = 5;
    }

    public static void w(g gVar, x0 x0Var) {
        gVar.getClass();
        gVar.targetType_ = x0Var;
        gVar.targetTypeCase_ = 6;
    }

    public static void x(g gVar, F0 f02) {
        gVar.getClass();
        gVar.lastLimboFreeSnapshotVersion_ = f02;
        gVar.bitField0_ |= 2;
    }

    public static void y(g gVar) {
        gVar.lastLimboFreeSnapshotVersion_ = null;
        gVar.bitField0_ &= -3;
    }

    public static void z(g gVar, int i3) {
        gVar.targetId_ = i3;
    }

    public final x0 D() {
        if (this.targetTypeCase_ == 6) {
            return (x0) this.targetType_;
        }
        return x0.w();
    }

    public final F0 E() {
        F0 f02 = this.lastLimboFreeSnapshotVersion_;
        if (f02 == null) {
            return F0.x();
        }
        return f02;
    }

    public final long F() {
        return this.lastListenSequenceNumber_;
    }

    public final z0 G() {
        if (this.targetTypeCase_ == 5) {
            return (z0) this.targetType_;
        }
        return z0.x();
    }

    public final AbstractC0482m H() {
        return this.resumeToken_;
    }

    public final F0 I() {
        F0 f02 = this.snapshotVersion_;
        if (f02 == null) {
            return F0.x();
        }
        return f02;
    }

    public final int J() {
        return this.targetId_;
    }

    public final f K() {
        int i3 = this.targetTypeCase_;
        if (i3 != 0) {
            if (i3 != 5) {
                if (i3 != 6) {
                    return null;
                }
                return f.f3451b;
            }
            return f.f3450a;
        }
        return f.f3452c;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", z0.class, x0.class, "lastLimboFreeSnapshotVersion_"});
            case 3:
                return new g();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (g.class) {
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
}
