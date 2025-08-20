package z;

import android.util.Log;
import kotlin.jvm.internal.i;
import y.AbstractComponentCallbacksC0856t;
/* renamed from: z.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0898d {

    /* renamed from: a  reason: collision with root package name */
    public static final C0897c f6302a = C0897c.f6301a;

    public static C0897c a(AbstractComponentCallbacksC0856t abstractComponentCallbacksC0856t) {
        while (abstractComponentCallbacksC0856t != null) {
            if (abstractComponentCallbacksC0856t.r()) {
                abstractComponentCallbacksC0856t.o();
            }
            abstractComponentCallbacksC0856t = abstractComponentCallbacksC0856t.f6170v;
        }
        return f6302a;
    }

    public static void b(C0895a c0895a) {
        if (Log.isLoggable("FragmentManager", 3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(c0895a.f6297a.getClass().getName()), c0895a);
        }
    }

    public static final void c(AbstractComponentCallbacksC0856t fragment, String previousFragmentId) {
        i.e(fragment, "fragment");
        i.e(previousFragmentId, "previousFragmentId");
        b(new C0895a(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId));
        a(fragment).getClass();
    }
}
