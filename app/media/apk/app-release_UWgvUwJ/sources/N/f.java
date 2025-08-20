package N;

import androidx.window.extensions.layout.WindowLayoutComponent;
/* loaded from: classes.dex */
public final class f extends kotlin.jvm.internal.j implements u2.a {

    /* renamed from: a  reason: collision with root package name */
    public static final f f1082a = new kotlin.jvm.internal.j(0);

    @Override // u2.a
    public final Object invoke() {
        e eVar;
        WindowLayoutComponent a3;
        Object obj;
        try {
            ClassLoader loader = h.class.getClassLoader();
            if (loader != null) {
                eVar = new e(loader, new D1.i(loader, 4));
            } else {
                eVar = null;
            }
            if (eVar == null || (a3 = eVar.a()) == null) {
                return null;
            }
            kotlin.jvm.internal.i.d(loader, "loader");
            D1.i iVar = new D1.i(loader, 4);
            int a4 = K.e.a();
            if (a4 >= 2) {
                obj = new P.d(a3);
            } else if (a4 == 1) {
                obj = new P.c(a3, iVar);
            } else {
                obj = new Object();
            }
            return obj;
        } catch (Throwable unused) {
            g gVar = g.f1083a;
            return null;
        }
    }
}
