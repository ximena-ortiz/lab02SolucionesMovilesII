package a1;

import com.google.protobuf.E;
import n1.C0651c;
import n1.C0653d;
import n1.G0;
import n1.H0;
/* renamed from: a1.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0223a extends AbstractC0225c {
    @Override // a1.AbstractC0225c
    public final H0 d(H0 h02) {
        C0651c B3;
        if (Z0.o.f(h02)) {
            C0653d G3 = h02.G();
            E e3 = (E) G3.j(5);
            if (!e3.f4419a.equals(G3)) {
                e3.d();
                E.e(e3.f4420b, G3);
            }
            B3 = (C0651c) e3;
        } else {
            B3 = C0653d.B();
        }
        for (H0 h03 : this.f2689a) {
            int i3 = 0;
            while (i3 < ((C0653d) B3.f4420b).A()) {
                if (Z0.o.e(((C0653d) B3.f4420b).z(i3), h03)) {
                    B3.d();
                    C0653d.x((C0653d) B3.f4420b, i3);
                } else {
                    i3++;
                }
            }
        }
        G0 S = H0.S();
        S.f(B3);
        return (H0) S.b();
    }
}
