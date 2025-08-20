package b1;

import com.google.protobuf.AbstractC0460b;
import com.google.protobuf.AbstractC0482m;
import com.google.protobuf.C0492r0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.C0503x;
import com.google.protobuf.E;
import com.google.protobuf.F;
import com.google.protobuf.F0;
import com.google.protobuf.G;
import com.google.protobuf.InterfaceC0487o0;
import com.google.protobuf.N;
import n1.K0;
import y.V;
/* loaded from: classes.dex */
public final class k extends G {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final k DEFAULT_INSTANCE;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private N baseWrites_;
    private int batchId_;
    private int bitField0_;
    private F0 localWriteTime_;
    private N writes_;

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        G.t(k.class, kVar);
    }

    public k() {
        C0492r0 c0492r0 = C0492r0.d;
        this.writes_ = c0492r0;
        this.baseWrites_ = c0492r0;
    }

    public static j F() {
        return (j) DEFAULT_INSTANCE.i();
    }

    public static k G(AbstractC0482m abstractC0482m) {
        k kVar = DEFAULT_INSTANCE;
        C0503x a3 = C0503x.a();
        F2.a q3 = abstractC0482m.q();
        G s2 = G.s(kVar, q3, a3);
        q3.b(0);
        G.f(s2);
        G.f(s2);
        return (k) s2;
    }

    public static k H(byte[] bArr) {
        return (k) G.r(DEFAULT_INSTANCE, bArr);
    }

    public static void v(k kVar, int i3) {
        kVar.batchId_ = i3;
    }

    public static void w(k kVar, K0 k02) {
        kVar.getClass();
        N n3 = kVar.baseWrites_;
        if (!((AbstractC0460b) n3).f4484a) {
            kVar.baseWrites_ = G.p(n3);
        }
        kVar.baseWrites_.add(k02);
    }

    public static void x(k kVar, K0 k02) {
        kVar.getClass();
        N n3 = kVar.writes_;
        if (!((AbstractC0460b) n3).f4484a) {
            kVar.writes_ = G.p(n3);
        }
        kVar.writes_.add(k02);
    }

    public static void y(k kVar, F0 f02) {
        kVar.getClass();
        kVar.localWriteTime_ = f02;
        kVar.bitField0_ |= 1;
    }

    public final int A() {
        return this.baseWrites_.size();
    }

    public final int B() {
        return this.batchId_;
    }

    public final F0 C() {
        F0 f02 = this.localWriteTime_;
        if (f02 == null) {
            return F0.x();
        }
        return f02;
    }

    public final K0 D(int i3) {
        return (K0) this.writes_.get(i3);
    }

    public final int E() {
        return this.writes_.size();
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", K0.class, "localWriteTime_", "baseWrites_", K0.class});
            case 3:
                return new k();
            case 4:
                return new E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (k.class) {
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

    public final K0 z(int i3) {
        return (K0) this.baseWrites_.get(i3);
    }
}
