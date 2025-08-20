package n1;

import com.google.protobuf.C0467e0;
import com.google.protobuf.C0494s0;
import com.google.protobuf.InterfaceC0487o0;
import java.util.Collections;
import java.util.Map;
/* renamed from: n1.b  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0649b extends com.google.protobuf.G {
    public static final int AGGREGATE_FIELDS_FIELD_NUMBER = 2;
    private static final C0649b DEFAULT_INSTANCE;
    private static volatile InterfaceC0487o0 PARSER;
    private C0467e0 aggregateFields_ = C0467e0.f4494b;

    static {
        C0649b c0649b = new C0649b();
        DEFAULT_INSTANCE = c0649b;
        com.google.protobuf.G.t(C0649b.class, c0649b);
    }

    public static C0649b w() {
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
                return new C0494s0(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"aggregateFields_", AbstractC0647a.f5484a});
            case 3:
                return new C0649b();
            case 4:
                return new com.google.protobuf.E(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC0487o0 interfaceC0487o0 = PARSER;
                if (interfaceC0487o0 == null) {
                    synchronized (C0649b.class) {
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

    public final Map v() {
        return Collections.unmodifiableMap(this.aggregateFields_);
    }
}
