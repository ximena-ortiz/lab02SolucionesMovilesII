package com.google.firebase.auth;

import C1.x;
import J0.h;
import K0.d;
import L0.a;
import M0.I;
import N0.InterfaceC0069a;
import O0.c;
import O0.j;
import O0.r;
import com.google.firebase.components.ComponentRegistrar;
import e1.C0550d;
import e1.InterfaceC0551e;
import f1.b;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import n1.C;
/* loaded from: classes.dex */
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static FirebaseAuth lambda$getComponents$0(r rVar, r rVar2, r rVar3, r rVar4, r rVar5, c cVar) {
        b c3 = cVar.c(a.class);
        b c4 = cVar.c(InterfaceC0551e.class);
        Executor executor = (Executor) cVar.f(rVar);
        return new FirebaseAuth((h) cVar.a(h.class), c3, c4, (Executor) cVar.f(rVar2), (Executor) cVar.f(rVar3), (ScheduledExecutorService) cVar.f(rVar4), (Executor) cVar.f(rVar5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<O0.b> getComponents() {
        r rVar = new r(K0.a.class, Executor.class);
        r rVar2 = new r(K0.b.class, Executor.class);
        r rVar3 = new r(K0.c.class, Executor.class);
        r rVar4 = new r(K0.c.class, ScheduledExecutorService.class);
        r rVar5 = new r(d.class, Executor.class);
        O0.a aVar = new O0.a(FirebaseAuth.class, new Class[]{InterfaceC0069a.class});
        aVar.l(j.a(h.class));
        aVar.l(new j(InterfaceC0551e.class, 1, 1));
        aVar.l(new j(rVar, 1, 0));
        aVar.l(new j(rVar2, 1, 0));
        aVar.l(new j(rVar3, 1, 0));
        aVar.l(new j(rVar4, 1, 0));
        aVar.l(new j(rVar5, 1, 0));
        aVar.l(new j(a.class, 0, 1));
        I i3 = new I(0);
        i3.f957b = rVar;
        i3.f958c = rVar2;
        i3.d = rVar3;
        i3.f959g = rVar4;
        i3.f960h = rVar5;
        aVar.f1206f = i3;
        O0.b m3 = aVar.m();
        Object obj = new Object();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r.a(C0550d.class));
        return Arrays.asList(m3, new O0.b(null, new HashSet(hashSet), new HashSet(hashSet2), 1, new x(obj, 3), hashSet3), C.j("fire-auth", "23.2.0"));
    }
}
