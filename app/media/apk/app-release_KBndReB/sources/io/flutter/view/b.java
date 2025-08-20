package io.flutter.view;

import C1.u;
import android.view.accessibility.AccessibilityManager;
import io.flutter.embedding.engine.FlutterJNI;
/* loaded from: classes.dex */
public final class b implements AccessibilityManager.AccessibilityStateChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j f5131a;

    public b(j jVar) {
        this.f5131a = jVar;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z3) {
        j jVar = this.f5131a;
        if (jVar.u) {
            return;
        }
        boolean z4 = false;
        A1.b bVar = jVar.f5212b;
        if (z3) {
            a aVar = jVar.f5230v;
            bVar.f7c = aVar;
            ((FlutterJNI) bVar.f6b).setAccessibilityDelegate(aVar);
            ((FlutterJNI) bVar.f6b).setSemanticsEnabled(true);
        } else {
            jVar.i(false);
            bVar.f7c = null;
            ((FlutterJNI) bVar.f6b).setAccessibilityDelegate(null);
            ((FlutterJNI) bVar.f6b).setSemanticsEnabled(false);
        }
        d0.j jVar2 = jVar.f5228s;
        if (jVar2 != null) {
            boolean isTouchExplorationEnabled = jVar.f5213c.isTouchExplorationEnabled();
            u uVar = (u) jVar2.f4627b;
            if (!uVar.f311h.f353b.f4988a.getIsSoftwareRenderingEnabled()) {
                if (!z3 && !isTouchExplorationEnabled) {
                    z4 = true;
                }
                uVar.setWillNotDraw(z4);
                return;
            }
            uVar.setWillNotDraw(false);
        }
    }
}
