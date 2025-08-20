package t;

import android.view.View;
import android.view.WindowInsets;
/* loaded from: classes.dex */
public abstract class f {
    public static s a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        s a3 = s.a(null, rootWindowInsets);
        r rVar = a3.f5689a;
        rVar.k(a3);
        rVar.d(view.getRootView());
        return a3;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i3) {
        view.setScrollIndicators(i3);
    }

    public static void d(View view, int i3, int i4) {
        view.setScrollIndicators(i3, i4);
    }
}
