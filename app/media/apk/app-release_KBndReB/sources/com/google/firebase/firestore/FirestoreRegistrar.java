package com.google.firebase.firestore;

import J0.h;
import J0.i;
import J0.l;
import L0.a;
import N0.InterfaceC0069a;
import O0.c;
import O0.j;
import T0.K;
import android.content.Context;
import c1.C0391i;
import com.google.firebase.components.ComponentRegistrar;
import e1.InterfaceC0552f;
import j1.b;
import java.util.Arrays;
import java.util.List;
import n1.C;
/* loaded from: classes.dex */
public class FirestoreRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fst";

    public static /* synthetic */ K lambda$getComponents$0(c cVar) {
        return new K((Context) cVar.a(Context.class), (h) cVar.a(h.class), cVar.g(InterfaceC0069a.class), cVar.g(a.class), new C0391i(cVar.c(b.class), cVar.c(InterfaceC0552f.class), (l) cVar.a(l.class)));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<O0.b> getComponents() {
        O0.a aVar = new O0.a(K.class, new Class[0]);
        aVar.f1203b = LIBRARY_NAME;
        aVar.l(j.a(h.class));
        aVar.l(j.a(Context.class));
        aVar.l(new j(InterfaceC0552f.class, 0, 1));
        aVar.l(new j(b.class, 0, 1));
        aVar.l(new j(InterfaceC0069a.class, 0, 2));
        aVar.l(new j(a.class, 0, 2));
        aVar.l(new j(l.class, 0, 0));
        aVar.f1206f = new i(27);
        return Arrays.asList(aVar.m(), C.j(LIBRARY_NAME, "25.1.3"));
    }
}
