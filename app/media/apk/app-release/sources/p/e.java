package P;

import N.k;
import N.l;
import N.o;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Point;
import android.graphics.Rect;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import t.j;
import t.s;
/* loaded from: classes.dex */
public abstract class e {
    public static N.c a(l lVar, FoldingFeature foldingFeature) {
        N.b bVar;
        N.b bVar2;
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type != 2) {
                return null;
            }
            bVar = N.b.f1071j;
        } else {
            bVar = N.b.f1070i;
        }
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state != 2) {
                return null;
            }
            bVar2 = N.b.f1069h;
        } else {
            bVar2 = N.b.f1068g;
        }
        Rect bounds = foldingFeature.getBounds();
        i.d(bounds, "oemFeature.bounds");
        K.b bVar3 = new K.b(bounds);
        Rect c3 = lVar.f1093a.c();
        if (bVar3.a() == 0 && bVar3.b() == 0) {
            return null;
        }
        if (bVar3.b() != c3.width() && bVar3.a() != c3.height()) {
            return null;
        }
        if (bVar3.b() < c3.width() && bVar3.a() < c3.height()) {
            return null;
        }
        if (bVar3.b() == c3.width() && bVar3.a() == c3.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        i.d(bounds2, "oemFeature.bounds");
        return new N.c(new K.b(bounds2), bVar, bVar2);
    }

    public static k b(l lVar, WindowLayoutInfo info) {
        N.c cVar;
        i.e(info, "info");
        List<FoldingFeature> displayFeatures = info.getDisplayFeatures();
        i.d(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature feature : displayFeatures) {
            if (feature instanceof FoldingFeature) {
                i.d(feature, "feature");
                cVar = a(lVar, feature);
            } else {
                cVar = null;
            }
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        return new k(arrayList);
    }

    public static k c(Context context, WindowLayoutInfo info) {
        t.l iVar;
        l lVar;
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        WindowMetrics currentWindowMetrics2;
        Rect bounds;
        i.e(info, "info");
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            int i4 = o.f1097b;
            if (i3 >= 30) {
                WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
                currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                windowInsets = currentWindowMetrics.getWindowInsets();
                s a3 = s.a(null, windowInsets);
                currentWindowMetrics2 = windowManager.getCurrentWindowMetrics();
                bounds = currentWindowMetrics2.getBounds();
                i.d(bounds, "wm.currentWindowMetrics.bounds");
                lVar = new l(bounds, a3);
            } else {
                Context context2 = context;
                while (context2 instanceof ContextWrapper) {
                    boolean z3 = context2 instanceof Activity;
                    if (!z3 && !(context2 instanceof InputMethodService)) {
                        ContextWrapper contextWrapper = (ContextWrapper) context2;
                        if (contextWrapper.getBaseContext() != null) {
                            context2 = contextWrapper.getBaseContext();
                            i.d(context2, "iterator.baseContext");
                        }
                    }
                    if (z3) {
                        lVar = o.a((Activity) context);
                    } else if (context2 instanceof InputMethodService) {
                        Object systemService = context.getSystemService("window");
                        i.c(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
                        i.d(defaultDisplay, "wm.defaultDisplay");
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        Rect rect = new Rect(0, 0, point.x, point.y);
                        int i5 = Build.VERSION.SDK_INT;
                        if (i5 >= 30) {
                            iVar = new t.k();
                        } else if (i5 >= 29) {
                            iVar = new j();
                        } else {
                            iVar = new t.i();
                        }
                        s b3 = iVar.b();
                        i.d(b3, "Builder().build()");
                        lVar = new l(rect, b3);
                    } else {
                        throw new IllegalArgumentException(context + " is not a UiContext");
                    }
                }
                throw new IllegalArgumentException("Context " + context + " is not a UiContext");
            }
            return b(lVar, info);
        } else if (i3 >= 29 && (context instanceof Activity)) {
            int i6 = o.f1097b;
            return b(o.a((Activity) context), info);
        } else {
            throw new UnsupportedOperationException("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
        }
    }
}
