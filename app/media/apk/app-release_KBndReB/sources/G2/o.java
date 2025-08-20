package G2;

import B2.s0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final s0 f667a;

    static {
        String str;
        int i3 = w.f674a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = Arrays.asList(new C2.a()).iterator();
            kotlin.jvm.internal.i.e(it, "<this>");
            List J3 = z2.d.J(new z2.a(new z2.e(it, 1)));
            Iterator it2 = J3.iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    int b3 = ((C2.a) obj).b();
                    do {
                        Object next = it2.next();
                        int b4 = ((C2.a) next).b();
                        if (b3 < b4) {
                            obj = next;
                            b3 = b4;
                        }
                    } while (it2.hasNext());
                }
            }
            C2.a aVar = (C2.a) obj;
            if (aVar != null) {
                try {
                    s0 a3 = aVar.a(J3);
                    if (a3 != null) {
                        f667a = a3;
                        return;
                    }
                } catch (Throwable th) {
                    aVar.c();
                    throw th;
                }
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
