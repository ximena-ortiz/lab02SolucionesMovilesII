package n1;

import com.google.protobuf.C0467e0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes.dex */
public final class r extends com.google.protobuf.G {
    public static final int CREATE_TIME_FIELD_NUMBER = 3;
    private static final r DEFAULT_INSTANCE;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile InterfaceC0487o0 PARSER = null;
    public static final int UPDATE_TIME_FIELD_NUMBER = 4;
    private int bitField0_;
    private com.google.protobuf.F0 createTime_;
    private C0467e0 fields_ = C0467e0.f4494b;
    private String name_ = "";
    private com.google.protobuf.F0 updateTime_;

    static {
        r rVar = new r();
        DEFAULT_INSTANCE = rVar;
        com.google.protobuf.G.t(r.class, rVar);
    }

    public static C0677p C() {
        return (C0677p) DEFAULT_INSTANCE.i();
    }

    public static void v(r rVar, String str) {
        rVar.getClass();
        str.getClass();
        rVar.name_ = str;
    }

    public static C0467e0 w(r rVar) {
        C0467e0 c0467e0 = rVar.fields_;
        if (!c0467e0.f4495a) {
            rVar.fields_ = c0467e0.c();
        }
        return rVar.fields_;
    }

    public static void x(r rVar, com.google.protobuf.F0 f02) {
        rVar.getClass();
        rVar.updateTime_ = f02;
        rVar.bitField0_ |= 2;
    }

    public static r y() {
        return DEFAULT_INSTANCE;
    }

    public final String A() {
        return this.name_;
    }

    public final com.google.protobuf.F0 B() {
        com.google.protobuf.F0 f02 = this.updateTime_;
        if (f02 == null) {
            return com.google.protobuf.F0.x();
        }
        return f02;
    }

    @Override // com.google.protobuf.G
    public final Object j(int i3) {
        switch (y.V.g(i3)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u00022\u0003ဉ\u0000\u0004ဉ\u0001", new Object[]{"bitField0_", "name_", "fields_", AbstractC0679q.f5512a, "createTime_", "updateTime_"});
            case 3:
                return new r();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (r.class) {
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

    public final Map z() {
        return Collections.unmodifiableMap(this.fields_);
    }
}
