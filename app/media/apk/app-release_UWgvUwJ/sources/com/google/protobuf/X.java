package com.google.protobuf;

import java.util.List;
/* loaded from: classes.dex */
public final class X extends Y {
    @Override // com.google.protobuf.Y
    public final void a(Object obj, long j3) {
        AbstractC0460b abstractC0460b = (AbstractC0460b) ((N) Q0.f4440c.k(obj, j3));
        if (abstractC0460b.f4484a) {
            abstractC0460b.f4484a = false;
        }
    }

    @Override // com.google.protobuf.Y
    public final void b(Object obj, long j3, Object obj2) {
        P0 p02 = Q0.f4440c;
        N n3 = (N) p02.k(obj, j3);
        N n4 = (N) p02.k(obj2, j3);
        int size = n3.size();
        int size2 = n4.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC0460b) n3).f4484a) {
                n3 = n3.c(size2 + size);
            }
            n3.addAll(n4);
        }
        if (size > 0) {
            n4 = n3;
        }
        Q0.s(obj, j3, n4);
    }

    @Override // com.google.protobuf.Y
    public final List c(Object obj, long j3) {
        int i3;
        N n3 = (N) Q0.f4440c.k(obj, j3);
        if (!((AbstractC0460b) n3).f4484a) {
            int size = n3.size();
            if (size == 0) {
                i3 = 10;
            } else {
                i3 = size * 2;
            }
            N c3 = n3.c(i3);
            Q0.s(obj, j3, c3);
            return c3;
        }
        return n3;
    }
}
