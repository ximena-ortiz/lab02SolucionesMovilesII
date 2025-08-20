package kotlin.jvm.internal;

import W0.z;
import j2.InterfaceC0594a;
import y.V;
/* loaded from: classes.dex */
public abstract class q {
    public static void a(int i3, Object obj) {
        if (obj != null && !b(i3, obj)) {
            ClassCastException classCastException = new ClassCastException(z.g(obj.getClass().getName(), " cannot be cast to ", V.d(i3, "kotlin.jvm.functions.Function")));
            i.f(classCastException, q.class.getName());
            throw classCastException;
        }
    }

    public static boolean b(int i3, Object obj) {
        int i4;
        if (!(obj instanceof InterfaceC0594a)) {
            return false;
        }
        if (obj instanceof f) {
            i4 = ((f) obj).getArity();
        } else if (obj instanceof u2.a) {
            i4 = 0;
        } else if (obj instanceof u2.l) {
            i4 = 1;
        } else if (obj instanceof u2.p) {
            i4 = 2;
        } else if (obj instanceof u2.q) {
            i4 = 3;
        } else {
            i4 = -1;
        }
        if (i4 != i3) {
            return false;
        }
        return true;
    }
}
