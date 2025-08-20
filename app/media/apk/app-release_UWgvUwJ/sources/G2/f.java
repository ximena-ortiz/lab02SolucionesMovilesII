package G2;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public static final Collection f645a;

    static {
        try {
            Iterator it = Arrays.asList(new C2.b()).iterator();
            kotlin.jvm.internal.i.e(it, "<this>");
            f645a = z2.d.J(new z2.a(new z2.e(it, 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
