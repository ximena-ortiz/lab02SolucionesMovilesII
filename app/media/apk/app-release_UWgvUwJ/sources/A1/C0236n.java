package a1;

import com.google.protobuf.E0;
import com.google.protobuf.F0;
import n1.G0;
import n1.H;
import n1.H0;
import n1.J;
import w0.AbstractC0822g;
/* renamed from: a1.n  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0236n implements InterfaceC0238p {

    /* renamed from: a  reason: collision with root package name */
    public static final C0236n f2709a = new Object();

    @Override // a1.InterfaceC0238p
    public final H0 a(H0 h02, J0.q qVar) {
        G0 S = H0.S();
        S.k("server_timestamp");
        G0 S2 = H0.S();
        E0 A3 = F0.A();
        A3.f(qVar.f780a);
        A3.d();
        F0.w((F0) A3.f4420b, qVar.f781b);
        S2.l(A3);
        H B3 = J.B();
        B3.f("__type__", (H0) S.b());
        B3.f("__local_write_time__", (H0) S2.b());
        if (AbstractC0822g.n(h02)) {
            h02 = AbstractC0822g.i(h02);
        }
        if (h02 != null) {
            B3.f("__previous_value__", h02);
        }
        G0 S3 = H0.S();
        S3.i(B3);
        return (H0) S3.b();
    }

    @Override // a1.InterfaceC0238p
    public final H0 c(H0 h02) {
        return null;
    }

    @Override // a1.InterfaceC0238p
    public final H0 b(H0 h02, H0 h03) {
        return h03;
    }
}
