package a1;

import n1.G0;
import n1.H0;
import p0.AbstractC0708h;
/* renamed from: a1.k  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0233k implements InterfaceC0238p {

    /* renamed from: a  reason: collision with root package name */
    public final H0 f2704a;

    public C0233k(H0 h02) {
        boolean z3;
        if (!Z0.o.h(h02) && !Z0.o.g(h02)) {
            z3 = false;
        } else {
            z3 = true;
        }
        AbstractC0708h.B("NumericIncrementTransformOperation expects a NumberValue operand", z3, new Object[0]);
        this.f2704a = h02;
    }

    @Override // a1.InterfaceC0238p
    public final H0 a(H0 h02, J0.q qVar) {
        long M;
        H0 c3 = c(h02);
        if (Z0.o.h(c3)) {
            H0 h03 = this.f2704a;
            if (Z0.o.h(h03)) {
                long M3 = c3.M();
                if (Z0.o.g(h03)) {
                    M = (long) h03.K();
                } else if (Z0.o.h(h03)) {
                    M = h03.M();
                } else {
                    AbstractC0708h.r("Expected 'operand' to be of Number type, but was " + h03.getClass().getCanonicalName(), new Object[0]);
                    throw null;
                }
                long j3 = M3 + M;
                if (((M ^ j3) & (M3 ^ j3)) < 0) {
                    if (j3 >= 0) {
                        j3 = Long.MIN_VALUE;
                    } else {
                        j3 = Long.MAX_VALUE;
                    }
                }
                G0 S = H0.S();
                S.h(j3);
                return (H0) S.b();
            }
        }
        if (Z0.o.h(c3)) {
            double d = d() + c3.M();
            G0 S2 = H0.S();
            S2.g(d);
            return (H0) S2.b();
        }
        AbstractC0708h.B("Expected NumberValue to be of type DoubleValue, but was ", Z0.o.g(c3), h02.getClass().getCanonicalName());
        double d3 = d() + c3.K();
        G0 S3 = H0.S();
        S3.g(d3);
        return (H0) S3.b();
    }

    @Override // a1.InterfaceC0238p
    public final H0 c(H0 h02) {
        if (!Z0.o.h(h02) && !Z0.o.g(h02)) {
            G0 S = H0.S();
            S.h(0L);
            return (H0) S.b();
        }
        return h02;
    }

    public final double d() {
        H0 h02 = this.f2704a;
        if (Z0.o.g(h02)) {
            return h02.K();
        }
        if (Z0.o.h(h02)) {
            return h02.M();
        }
        AbstractC0708h.r("Expected 'operand' to be of Number type, but was " + h02.getClass().getCanonicalName(), new Object[0]);
        throw null;
    }

    @Override // a1.InterfaceC0238p
    public final H0 b(H0 h02, H0 h03) {
        return h03;
    }
}
