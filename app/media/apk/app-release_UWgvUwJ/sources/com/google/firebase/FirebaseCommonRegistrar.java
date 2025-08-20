package com.google.firebase;

import J0.h;
import J0.i;
import K0.a;
import O0.j;
import O0.r;
import R1.d;
import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import e1.C0549c;
import e1.C0550d;
import e1.InterfaceC0551e;
import e1.InterfaceC0552f;
import j1.C0593a;
import j1.b;
import j2.C0595b;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import n1.C;
import p0.AbstractC0708h;
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, O0.e] */
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        Class[] clsArr;
        String str;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r.a(b.class));
        for (Class cls : new Class[0]) {
            AbstractC0708h.d(cls, "Null interface");
            hashSet.add(r.a(cls));
        }
        j jVar = new j(C0593a.class, 2, 0);
        if (!hashSet.contains(jVar.f1227a)) {
            hashSet2.add(jVar);
            arrayList.add(new O0.b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, new Object(), hashSet3));
            r rVar = new r(a.class, Executor.class);
            O0.a aVar = new O0.a(C0549c.class, new Class[]{InterfaceC0551e.class, InterfaceC0552f.class});
            aVar.l(j.a(Context.class));
            aVar.l(j.a(h.class));
            aVar.l(new j(C0550d.class, 2, 0));
            aVar.l(new j(b.class, 1, 1));
            aVar.l(new j(rVar, 1, 0));
            aVar.f1206f = new d(rVar, 15);
            arrayList.add(aVar.m());
            arrayList.add(C.j("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
            arrayList.add(C.j("fire-core", "21.0.0"));
            arrayList.add(C.j("device-name", a(Build.PRODUCT)));
            arrayList.add(C.j("device-model", a(Build.DEVICE)));
            arrayList.add(C.j("device-brand", a(Build.BRAND)));
            arrayList.add(C.r("android-target-sdk", new i(0)));
            arrayList.add(C.r("android-min-sdk", new i(1)));
            arrayList.add(C.r("android-platform", new i(2)));
            arrayList.add(C.r("android-installer", new i(3)));
            try {
                C0595b.f5301b.getClass();
                str = "1.9.24";
            } catch (NoClassDefFoundError unused) {
                str = null;
            }
            if (str != null) {
                arrayList.add(C.j("kotlin", str));
            }
            return arrayList;
        }
        throw new IllegalArgumentException("Components are not allowed to depend on interfaces they themselves provide.");
    }
}
