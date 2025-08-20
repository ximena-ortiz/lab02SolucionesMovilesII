package com.google.firebase.ktx;

import B2.A;
import K0.c;
import K0.d;
import O0.a;
import O0.b;
import O0.j;
import O0.r;
import com.google.firebase.components.ComponentRegistrar;
import i1.C0580a;
import java.util.List;
import java.util.concurrent.Executor;
import k2.AbstractC0605h;
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<b> getComponents() {
        a a3 = b.a(new r(K0.a.class, A.class));
        a3.l(new j(new r(K0.a.class, Executor.class), 1, 0));
        a3.f1206f = C0580a.f4946b;
        b m3 = a3.m();
        a a4 = b.a(new r(c.class, A.class));
        a4.l(new j(new r(c.class, Executor.class), 1, 0));
        a4.f1206f = C0580a.f4947c;
        b m4 = a4.m();
        a a5 = b.a(new r(K0.b.class, A.class));
        a5.l(new j(new r(K0.b.class, Executor.class), 1, 0));
        a5.f1206f = C0580a.d;
        b m5 = a5.m();
        a a6 = b.a(new r(d.class, A.class));
        a6.l(new j(new r(d.class, Executor.class), 1, 0));
        a6.f1206f = C0580a.f4948g;
        return AbstractC0605h.R(m3, m4, m5, a6.m());
    }
}
